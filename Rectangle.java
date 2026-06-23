public class Rectangle extends Shape implements Resizeable {
    private double  width = 1.0;
    private double height = 1.0;
    public Rectangle() {
    }
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }
    @Override
    public double getArea() {
        return this.height*this.width;
    }
    @Override
    public void resize(double percent) {
        this.width *= (1 + percent/100);
        this.height += (1 +percent/100);
    }
    @Override
    public String toString() {
        return "Một hình chữ nhật có chiều rộng "+ getWidth() +" và chiều cao " + getHeight()+" là một lớp con của "+ super.toString();
    }
}
