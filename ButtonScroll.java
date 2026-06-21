
import javax.swing.JButton;

public class ButtonScroll {
    int index;
    JButton button;
    int indexOfFuction;

    public ButtonScroll(JButton button, int index, int indexOfFuction) {
        this.button = button;
        this.index = index;
        this.indexOfFuction = indexOfFuction;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public JButton getButton() {
        return button;
    }

    public void setButton(JButton button) {
        this.button = button;
    }

    public int getIndexOfFuction() {
        return indexOfFuction;
    }

    public void setIndexOfFuction(int indexOfFuction) {
        this.indexOfFuction = indexOfFuction;
    }

}
