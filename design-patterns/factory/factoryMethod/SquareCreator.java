package factory.factoryMethod;

import factory.Shape;
import factory.Square;
public class SquareCreator extends ShapeFactory{
    @Override
    public Shape createShape(){
        return new Square();
    }
}