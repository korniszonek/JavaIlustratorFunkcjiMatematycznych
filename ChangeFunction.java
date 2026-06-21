
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ChangeFunction extends JFrame{
    JTextField aVal = new JTextField();
    JLabel aOpis = new JLabel("x²+ ");
    JTextField bVal = new JTextField();
    JLabel bOpis = new JLabel("x+ ");
    JTextField cVal = new JTextField();
    JButton rysuj = new JButton("Rysuj");
    DrawingFunction df;
    int index;
    Runnable callback;
    public ChangeFunction(DrawingFunction df, int index, Runnable runnable){
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.df = df;
        this.index = index;
        this.callback = runnable;
        FunctionGraph fg = df.getWykresy().get(index);

        aVal.setText("" + fg.getA());
        bVal.setText("" + fg.getB());
        cVal.setText("" + fg.getC());
        setLayout(new java.awt.FlowLayout());
        add(aVal);
        add(aOpis);
        add(bVal);
        add(bOpis);
        add(cVal);
        add(rysuj);
        rysuj.addActionListener(changeFunctionSubmit(index));
        pack();
        setVisible(true);
    }
    
    private int parseOrZero(String text) {
        if (text == null || text.trim().isEmpty())
            return 0;
        return Integer.parseInt(text.trim());
    }

    private ActionListener changeFunctionSubmit(int index){
        return e->{
            try {
                int a = parseOrZero(aVal.getText());
                int b = parseOrZero(bVal.getText());
                int c = parseOrZero(cVal.getText());

                df.changeFunction(a,b,c,index);
                callback.run();
            } 
            catch (Exception ei) {
                aVal.setText("");
                bVal.setText("");
                cVal.setText("");

                JOptionPane.showMessageDialog(
                        null,
                        "Błąd, podano nieprawidłowe dane",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE);
            }
            dispose();
        };
    }
}