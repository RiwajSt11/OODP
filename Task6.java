package workshop5;

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Drawing Square");
    }
}

class Triangle implements Shape {
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

class ShapeDrawer {
    public void drawShape(Shape shape) {
        shape.draw();
    }
}

public class Task6 {
    public static void main(String[] args) {

        ShapeDrawer drawer = new ShapeDrawer();

        drawer.drawShape(new Circle());
        drawer.drawShape(new Square());
        drawer.drawShape(new Triangle());
        drawer.drawShape(new Rectangle());
    }
}
