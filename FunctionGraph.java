
import java.awt.Color;


public class FunctionGraph {
    int a;
    int b;
    int c;
    int id;
    String rownanie;
    Color color;
    public FunctionGraph(int aVal,int bVal, int cVal, int idVal,Color colorVal){
         a = aVal;
         b = bVal;
         c = cVal;
         rownanie = " F(x) = "+a+"x² + "+b+"x + "+c;
         id = idVal;
         color = colorVal;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public int getC() {
        return c;
    }

    public String getRownanie() {
        return rownanie;
    }

    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }

    public void setC(int c) {
        this.c = c;
    }

    public void setRownanie(String rownanie) {
        this.rownanie = rownanie;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }


}
