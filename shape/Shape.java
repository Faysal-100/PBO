/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
abstract class Shape {
    // abstract method: must be overridden by subclasses
    public abstract double getArea();
}

// Interface Drawable
interface Drawable {
    // abstract method: must be overridden by classes that implement this
    void draw();
}

// Subclass Circle
class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    // override getArea method from Shape
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // override draw method from Drawable
    @Override
    public void draw() {
        System.out.println("Drawing a circle with radius " + radius);
    }
}

// Subclass Rectangle
class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // override getArea method from Shape
    @Override
    public double getArea() {
        return width * height;
    }

    // override draw method from Drawable
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle with width " + width + " and height " + height);
    }
}