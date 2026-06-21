import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class FunctionPane extends JPanel {
    int width;
    int height;
    DrawingFunction df;
    JButton info = new JButton("I");
    JLabel infoLabel = new JLabel("Legenda - I");

    JPanel panelZWykresami = new JPanel();
    JPanel funckja = new JPanel();
    JPanel wykresy = new JPanel();
    JScrollPane wykresyScrollPane = new JScrollPane();

    JTextField aVal = new JTextField("A");
    JLabel aOpis = new JLabel("x²+ ");
    JTextField bVal = new JTextField("B");
    JLabel bOpis = new JLabel("x+ ");
    JTextField cVal = new JTextField("C");
    JButton rysuj = new JButton("Rysuj");
    ArrayList<ButtonScroll> buttonList = new ArrayList<>();
    int idFunckji=0;

    public FunctionPane(int w, int h, DrawingFunction drawingFunction) {
        idFunckji=0;
        width = w;
        height = h / 10;
        df = drawingFunction;
        setSize(width, height);
        setLayout(new BorderLayout());
        funckja.setSize(width / 2, height);
        aVal.setColumns(3);
        bVal.setColumns(3);
        cVal.setColumns(3);
        aVal.setHorizontalAlignment(JTextField.CENTER);
        bVal.setHorizontalAlignment(JTextField.CENTER);
        cVal.setHorizontalAlignment(JTextField.CENTER);
        info.addActionListener(infoButtonListener());
        rysuj.addActionListener(rysujButtonListener());
        funckja.add(infoLabel);
        funckja.add(info);
        funckja.add(aVal);
        funckja.add(aOpis);
        funckja.add(bVal);
        funckja.add(bOpis);
        funckja.add(cVal);
        funckja.add(rysuj);
        
        wykresyScrollPane.setViewportView(panelZWykresami);
        wykresy.setLayout(new BorderLayout());
        wykresy.add(wykresyScrollPane, BorderLayout.CENTER);
        panelZWykresami.setLayout(new BoxLayout(panelZWykresami, BoxLayout.Y_AXIS));
        wykresyScrollPane.setPreferredSize(new Dimension(width / 2, height));
        add(funckja, BorderLayout.WEST);
        add(wykresy, BorderLayout.EAST);
    }

    private ActionListener infoButtonListener() {
        return e -> JOptionPane.showMessageDialog(null,
                "Aby dodać funkcję kwadratową wpisz A, B, C.\n"
                        + "Puste pola zostaną potraktowane jako 0.\n"
                        + "Następnie kliknij przycisk Rysuj.",
                "Legenda",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private int parseOrZero(String text) {
        if (text == null || text.trim().isEmpty())
            return 0;
        return Integer.parseInt(text.trim());
    }

    private ActionListener rysujButtonListener() {
        return e -> {
            try {
                JColorChooser chooser = new JColorChooser();
                Color color = chooser.showDialog(null,"Wybierz kolor funkcji",Color.BLACK);
                int a = parseOrZero(aVal.getText());
                int b = parseOrZero(bVal.getText());
                int c = parseOrZero(cVal.getText());
            
                df.addFunction(a, b, c,idFunckji,color);
                idFunckji++;
                refreshPanelZWykresami();

            } catch (Exception ex) {

                aVal.setText("");
                bVal.setText("");
                cVal.setText("");

                JOptionPane.showMessageDialog(
                        null,
                        "Błąd, podano nieprawidłowe dane",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE);
            }
        };
    }

    private void refreshPanelZWykresami() {
        panelZWykresami.removeAll();
        int index = 0;
        for (FunctionGraph functionGraph : df.getWykresy()) {
            JButton button = new JButton(functionGraph.getRownanie());
            buttonList.add(new ButtonScroll(button,index,idFunckji));
            panelZWykresami.add(button);
            button.addActionListener(manageFunction(functionGraph));
            index++;
        
        }
        panelZWykresami.setPreferredSize(panelZWykresami.getLayout().preferredLayoutSize(panelZWykresami));
        panelZWykresami.revalidate();
        panelZWykresami.repaint();
    }
    private ActionListener manageFunction(FunctionGraph functionGraph){
        return e->{
            try {
                String rownanie = functionGraph.getRownanie();
                String options[] = {"Zmień kolor", "Edytuj", "Usuń"};
                var selection =JOptionPane.showOptionDialog(null, "Wybierz co chcesz zrobić z funkcją "+rownanie, "Zarzadzaj Funkcja", JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);
                if(selection == 0){
                    JColorChooser chooser = new JColorChooser();
                    Color color = chooser.showDialog(null, "Wybierz nowy kolor funkcji", Color.BLACK);
                    df.changeColor(color, functionGraph.getId());
                }
                if(selection == 1){
                    ChangeFunction cf = new ChangeFunction(df, functionGraph.getId(), () -> refreshPanelZWykresami());
                    cf.setVisible(true);
                }
                if(selection == 2){
                    df.removeFunction(functionGraph.getId());
                    refreshPanelZWykresami();
                }
            } catch (Exception ei) {
                JOptionPane.showMessageDialog(
                        null,
                        "Błąd, nie można zmienić funkcji",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE);
            }

        };
    }

}