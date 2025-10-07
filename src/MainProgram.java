import java.util.ArrayList;
import java.util.List;


class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

abstract class Shape {
    protected Point centerPoint;
    private static int shapeCount = 0;

    public Shape(Point centerPoint) {
        this.centerPoint = centerPoint;
        shapeCount++;
    }

    public Point getCenterPoint() {
        return centerPoint;
    }

    public static int getShapeCount() {
        return shapeCount;
    }

    public abstract double area();
    public abstract double perimeter();
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(Point centerPoint, double width, double height) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return String.format("Hình chữ nhật: Tâm %s, Chiều rộng = %.2f, Chiều cao = %.2f, " +
                        "Diện tích = %.2f, Chu vi = %.2f",
                centerPoint, width, height, area(), perimeter());
    }
}

class Square extends Shape {
    private double side;

    public Square(Point centerPoint, double side) {
        super(centerPoint);
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return String.format("Hình vuông: Tâm %s, Cạnh = %.2f, " +
                        "Diện tích = %.2f, Chu vi = %.2f",
                centerPoint, side, area(), perimeter());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(Point centerPoint, double radius) {
        super(centerPoint);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("Hình tròn: Tâm %s, Bán kính = %.2f, " +
                        "Diện tích = %.2f, Chu vi = %.2f",
                centerPoint, radius, area(), perimeter());
    }
}

public class MainProgram {
    private List<Shape> shapes;

    public MainProgram() {
        shapes = new ArrayList<>();
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public void displayShapeCount() {
        System.out.println("SỐ LƯỢNG HÌNH ĐÃ KHỞI TẠO: " + Shape.getShapeCount());
    }

    public void displayAllShapes() {
        System.out.println("DANH SÁCH CHI TIẾT CÁC HÌNH ĐÃ KHỞI TẠO:");
        for (int i = 0; i < shapes.size(); i++) {
            System.out.println((i + 1) + ". " + shapes.get(i));
        }
    }

    public void displayCenterPoints() {
        System.out.println("DANH SÁCH TÂM ĐIỂM:");
        for (int i = 0; i < shapes.size(); i++) {
            Shape shape = shapes.get(i);
            String shapeType = shape.getClass().getSimpleName();
            System.out.println((i + 1) + ". " + shapeType + ": Tâm " +
                    shape.getCenterPoint());
        }
    }

    public void run() {
        addShape(new Rectangle(new Point(0, 0), 5, 3));
        addShape(new Rectangle(new Point(2, 3), 8, 4));
        addShape(new Square(new Point(1, 1), 4));
        addShape(new Square(new Point(-2, 5), 6));
        addShape(new Circle(new Point(3, -1), 5));
        addShape(new Circle(new Point(-4, -3), 3.5));
        addShape(new Circle(new Point(0, 0), 2));

        displayShapeCount();
        displayAllShapes();
        displayCenterPoints();
    }

    public static void main(String[] args) {
        MainProgram program = new MainProgram();
        program.run();
    }
}