package factory.simpleFactory;

import factory.Shape;
import factory.ShapeType;
import factory.Circle;
import factory.Rectangle;
import factory.Square;

public class ShapeFactory{
    public static Shape createShapeInstance(ShapeType shapeType){
        if (shapeType == null) return null;

        return switch(shapeType){
            case CIRCLE -> new Circle();
            case RECTANGLE -> new Rectangle();
            case SQUARE -> new Square();
            default -> throw new IllegalStateException("ShapeType doesn't exist!");
        };
    }
}