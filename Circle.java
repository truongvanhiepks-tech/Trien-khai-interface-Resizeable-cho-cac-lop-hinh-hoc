public class Circle extends Shape implements Resizeable {
    private double  radius = 1.0;
    public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
    @Override
    public double getArea() {
    return Math.PI*this.radius*this.radius;
    }
    @Override
    public void resize(double parcent) {
        this.radius *= (1 + parcent/100);
    }
    @Override
    public String toString() {
        return "Một hình tròng có bán hính = "+ getRadius() + "là một lớp con của" + super.toString();
    }
}
