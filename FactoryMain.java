interface Shape{
    void draw();
}
class Rectangle implements Shape{
    public void draw(){
        System.out.println("Rectangle");
    }
}
class Circle implements Shape{
    public void draw(){
        System.out.println("Circle");
    }
}
class Triangle implements Shape{
    public void draw(){
        System.out.println("Triangle");
    }
}
class ShapeFactory{
    public static Shape getShape(String shapeName){
        switch(shapeName){
            case "Rectangle": return new Rectangle();
            case "Circle": return new Circle();
            case "Triangle": return new Triangle();
            default:
                return null;
        }
    }
}

public class FactoryMain {
    public static void main(String[] args) {
        Shape shape = ShapeFactory.getShape("Rectangle");
        shape.draw();
    }
}
