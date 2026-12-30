package factory.factoryMethod;

import factory.Shape;
import factory.ShapeType;

public class FactoryMethodDemo {
    public static void main(String[] args){
        System.out.println("====== Factory Method Design Pattern ======");

        //set the type we want
        ShapeType shapeType = ShapeType.CIRCLE;

        //get the shape
        Shape shape = getShapeInstance(shapeType);

        //perform operations
        shape.draw();
        shape.computeArea();
    }

    private static Shape getShapeInstance(ShapeType shapeType){
        Shape shape = null;

        if(shapeType == null){
            return null;
        }

        switch (shapeType){
            case CIRCLE:
                ShapeFactory circleFactory = new CircleCreator();
                shape = circleFactory.createShape();
                break;
            case RECTANGLE:
                ShapeFactory rectangleFactory = new RectangleCreator();
                shape = rectangleFactory.createShape();
                break;
            case SQUARE:
                ShapeFactory squareFactory = new SquareCreator();
                shape = squareFactory.createShape();
                break;
            default:
                throw new IllegalStateException("ShapeType doesn't exist");
        }

        return shape;
    }
}
