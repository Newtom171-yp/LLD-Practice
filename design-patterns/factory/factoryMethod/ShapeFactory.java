package factory.factoryMethod;

import factory.Shape;

//Step 3 : Abstract Creator Class
public abstract class ShapeFactory {
    //Factory method - to be implemented by subclasses
    public abstract Shape createShape();
}
