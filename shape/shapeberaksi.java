/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
public class shapeberaksi {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        
        Drawable d1 = (Drawable) circle;
        Drawable d2 = (Drawable) rectangle;
        
        System.out.println("Circle Area: " + circle.getArea());
        d1.draw();
        
        System.out.println("Rectangle Area: " + rectangle.getArea());
        d2.draw();
    }
}


