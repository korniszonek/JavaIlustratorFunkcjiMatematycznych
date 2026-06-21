public class Configuration {
    public int width;
    public int height;
    public int maxRange;

    public Configuration(int width, int height, int maxRange) {
        width = this.width;
        height = this.height;
        maxRange = this.maxRange;
    }

    public Configuration() {
    };

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setMaxRange(int maxRange) {
        this.maxRange = maxRange;
    }
}
