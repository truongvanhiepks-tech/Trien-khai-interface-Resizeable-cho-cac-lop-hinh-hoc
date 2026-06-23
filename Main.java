public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5.0);
        shapes[1] = new Rectangle(4.0,6.0);
        shapes[2] = new Square(4.0);
        System.out.println("Kiểm tra đa hình và thay đổi kích thước hình học");
        for (Shape shape : shapes) {
            String className = shape.getClass().getSimpleName();
            double areaBefore = shape.getArea();
            double randomPercent = Math.random()*99+1;
            if(shape instanceof Resizeable) {
                Resizeable resizeableShape = (Resizeable) shape;
                resizeableShape.resize(randomPercent);
                double areaAfter = shape.getArea();
                System.out.println("Loại hình " +className);
                System.out.printf("  + Tỷ lệ tăng kích thước  "+ randomPercent);
                System.out.printf("  + Diện tích BAN ĐẦU = "+ areaBefore);
                System.out.printf("  + Diện tích SAU KHI TĂNG = "+ areaAfter);
                System.out.println("----------------------------------------------");
            }
        }
    }
}