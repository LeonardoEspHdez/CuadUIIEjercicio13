/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuaduiiejercicio13;

/**
 *
 * @author Leonardo
 */
public class CuadUIIEjercicio13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Car car1 = new Car("Audi R8",2025);
        
        car1.encender();
        car1.acelerar(150);
        car1.frenar(30);
        car1.frenar(30);
        car1.imprimirEstado();
    }
    
}
