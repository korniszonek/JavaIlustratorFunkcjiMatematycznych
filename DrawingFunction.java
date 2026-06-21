import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import javax.swing.JComponent;

public class DrawingFunction extends JComponent {
    int width;
    int height;
    int maxRange;
    ArrayList<FunctionGraph> wykresy = new ArrayList<>();

    public void addFunction(int a, int b, int c, int idFunckji, Color color) {
        wykresy.add(new FunctionGraph(a, b, c, idFunckji, color));
        repaint();
    }

    public void removeFunction(int idFunckji) {
        for (int i = 0; i < wykresy.size(); i++) {
            if (wykresy.get(i).getId() == idFunckji) {
                wykresy.remove(i);
                break;
            }
        }
        repaint();
    }

    public void changeColor(Color color, int idFunckji) {
        for (int i = 0; i < wykresy.size(); i++) {
            if (wykresy.get(i).getId() == idFunckji) {
                FunctionGraph tmp = wykresy.get(i);
                wykresy.set(i, new FunctionGraph(tmp.getA(), tmp.getB(), tmp.getC(), tmp.getId(), color));
                break;
            }
        }
        repaint();
    }

    public void changeFunction(int a, int b, int c,int idFunckji) {
        for (int i = 0; i < wykresy.size(); i++) {
            if (wykresy.get(i).getId() == idFunckji) {
                FunctionGraph tmp = wykresy.get(i);
                FunctionGraph newGraph = new FunctionGraph(a, b, c, tmp.getId(), tmp.getColor());
                wykresy.set(i, newGraph);
                break;
            }
        }
        repaint();
    }

    public DrawingFunction(int widthVal, int heightVal, int maxRangeVal) {
        width = widthVal;
        height = heightVal;
        maxRange = maxRangeVal;
        setSize(width, height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.black);
        g2d.drawLine(0, height / 2, width, height / 2);
        g2d.drawLine(width / 2, 0, width / 2, height);
        /*
         * skala x i y - odległośc pomiendzy punktami - przeskalowanie dostępnej
         * roździelczości rodzica do maxRange (liczby do której będzie dochodził
         * wykres).
         */

        double scaleX = width / (double) (2 * maxRange);
        double scaleY = height / (double) (2 * maxRange);
        for (int i = -maxRange; i < maxRange; i++) {
            int px = (int) (width / 2 + i * scaleX); // podzielenie szerokosci na pół - jeśli wartość i < 0 odejmujemy
                                                     // od środka panelu
            int py = (int) (height / 2 - i * scaleY);
            g2d.drawLine(px, height / 2 - 5, px, height / 2 + 5);
            g2d.drawString(i + "", px - 5, height / 2 + 20);
            if (i != 0) {
                g2d.drawLine(width / 2 + 5, py, width / 2 - 5, py);
                g2d.drawString(i + "", width / 2 + 20, py);
            }
        }
        for (FunctionGraph functionGraph : wykresy) {
            int a = functionGraph.getA();
            int b = functionGraph.getB();
            int c = functionGraph.getC();
            g2d.setColor(functionGraph.getColor());

            for (double x = -maxRange; x < maxRange; x += 0.01) {

                double y = a * x * x + b * x + c;

                int px = (int) (width / 2 + x * scaleX);
                int py = (int) (height / 2 - y * scaleY);

                int px2 = (int) (width / 2 + (x + 0.01) * scaleX);
                int py2 = (int) (height / 2 - (a * (x + 0.01) * (x + 0.01) + b * (x + 0.01) + c) * scaleY);

                g2d.drawLine(px, py, px2, py2);
            }

        }

    }

    public ArrayList<FunctionGraph> getWykresy() {
        return wykresy;
    }

    public void setWykresy(ArrayList<FunctionGraph> wykresy) {
        this.wykresy = wykresy;
    }
}