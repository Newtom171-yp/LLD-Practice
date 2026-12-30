package factory.factoryMethod;

import factory.Shape;
import factory.Circle;
public class CircleCreator extends ShapeFactory {
    @Override
    public Shape createShape(){
        return new Circle();
    }
}
