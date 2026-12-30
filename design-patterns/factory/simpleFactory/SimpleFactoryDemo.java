package factory.simpleFactory;

import factory.Shape;
import factory.ShapeType;

//Step 3 : Simple Factory Demo (Bloated Design)
public class SimpleFactoryDemo {
    public static void main(String[] args) {
    System.out.println("====== Simple Factory Demo ======");


    //set the type we want
    ShapeType shapeType = ShapeType.SQUARE;
    //get the shape
    Shape shape = ShapeFactory.createShapeInstance(shapeType);
    shape.draw();
    shape.computeArea();
    }
}