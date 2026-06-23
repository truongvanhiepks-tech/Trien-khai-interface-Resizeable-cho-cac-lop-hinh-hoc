public class Square extends Rectangle{
    public Square() {
    }
    public Square(double side) {
            super(side,side);
    }
    public void setSide(double side) {
            setWidth(side);
            setHeight(side);
    }
    public double getSide() {
        return getWidth();
    }
    @Override
    public void resize(double percent) {
        super.resize(percent);
    }
    @Override
    public  String toString() {
        return "Một hình vuông có cạnh = "+ getSide()+" là một lớp con của "+super.toString();
    }
}
