package factory.factoryMethod;

import factory.Shape;
import factory.Rectangle;
public class RectangleCreator extends ShapeFactory{
    @Override
    public Shape createShape(){
        return new Rectangle();
    }
}
