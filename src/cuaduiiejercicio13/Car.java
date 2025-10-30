/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuaduiiejercicio13;

/**
 *
 * @author xavis
 */
public class Car {
    //Declaración de campos
    private String modelo;
    private int anio;
    private int velocidad;
    private boolean encendido;
    //Constructor
    public Car(String modelo, int anio) {
        this.modelo = modelo;
        this.anio = anio;
        this.velocidad = 0;//0 porque empieza apagado
        this.encendido = false;//obiamente esta apagado
    }
    //Método para encender el auto
    public void encender(){
        if(!encendido){
            encendido = true;
            System.out.println("El auto se a encendido");
        }
        else{
            System.out.println("El auto ya se encuentra encendido");
        }
    }
    //Método para apagar el auto
    public void apagar(){
        if(!encendido){
            System.out.println("El auto ya se encuentra apagado");
        }
        else if(velocidad > 0){
            System.out.println("El auto no se puede apagar en movimiento");
        }
        else{
            encendido = false;
            System.out.println("El auto se a apgado");
        }
    }
     //Método para acelerar
    public void acelerar(int incremento){
        if(incremento <= 0)
        {
            System.out.println("El incremento debe ser mayor que 0");
        }
        else if(encendido == true)
        {
            velocidad += incremento;
            System.out.println("El auto a acelerado. La velocidad actual es: " + velocidad + "km/h");
        }
        else
        {
            System.out.println("El auto no puede acelerar estando apagado");
        }
    }
    
    //Método para frenar
    public void frenar(int decremento){
        if(decremento <= 0)
        {
            System.out.println("El decremento debe ser mayor que 0");
        }
        else if(encendido == true)
        {
            velocidad -= decremento;
        }
        else
        {
            System.out.println("El auto no puede frenar estando apagado");
        }
        
    }
    
    //Método para imprimir la información del auto
    public void imprimirEstado(){
        System.out.println(toString());
    }
    
    public String toString(){
        return "Modelo: " + modelo +
                "\nAño: " + anio +
                "\nVelocidad: " + velocidad + " km/h" +
                "\nEstado: " + (encendido ? "Encendido" : "Apagado");
    }
}