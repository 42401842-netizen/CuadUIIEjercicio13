/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuaduiiejercicio13;

/**
 *
 * @author xavis
 */
public class CuadUIIEjercicio13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear una el objeto de Car
        Car Auto = new Car("Toyota Corolla", 2020);

        // Probar funcionalidades
        Auto.imprimirEstado();
        Auto.acelerar(20); // No debe funcionar (auto apagado)
        Auto.encender();
        Auto.acelerar(50);
        Auto.frenar(20);
        Auto.apagar(); // No debe apagar (auto aún en movimiento)
        Auto.frenar(30);
        Auto.apagar(); // Ahora sí debe apagarse
        Auto.imprimirEstado();
    }
    
}
