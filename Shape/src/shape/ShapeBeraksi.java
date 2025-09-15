/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author MSIMODERN
 */
public class ShapeBeraksi {
    public static void main(String[] args) {
        Shape circle = new Circle(7);
        Shape rectangle = new Rectangle(5, 10);

        Drawable dCircle = (Drawable) circle;
        Drawable dRectangle = (Drawable) rectangle;

        System.out.println("Luas Lingkaran: " + circle.getArea());
        dCircle.draw();

        System.out.println("Luas Persegi Panjang: " + rectangle.getArea());
        dRectangle.draw();
    }
}
