public abstract class Shape {
    private String color = "green";
    private boolean filled = true;
    public Shape() {
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public boolean isFilled() {
        return filled;
    }
    public abstract double getArea();

    @Override
    public String toString() {
        return "Một hình dạng có màu " + getColor() + " và " + (isFilled()?"Đã được tô mầu":"Chưa được tô màu");
    }
}
