package cuaduiiejercicio13;

/**
 *
 * @author Leonardo
 */
public class Car {

    private String modelo;
    private int anio;
    private int velocidad;
    private boolean encendido;

    public Car(String modelo, int anio) {
        this.modelo = modelo;
        this.anio = anio;
        this.velocidad = 0;
        this.encendido = false;
    }

    public void encender() {
        if (encendido == false) {
            encendido = true;
            System.out.println("Se ha encendido el automovil");
        } else {
            System.out.println("El automovil ya está encendido");
        }
    }

    public void apagar() {
        if (encendido == true && velocidad == 0) {
            encendido = false;
            System.out.println("El automovil se ha apagado");
        } else if (encendido == false) {
            System.out.println("El automovil ya esta apagado");
        } else {
            System.out.println("El automovil no puede apagarse en movimiento");
        }
    }

    public void acelerar(int incremento) {
        if (incremento <= 0) {
            System.out.println("El incremento debe ser mayor que 0");
            return;
        }
        if (encendido == false) {
            System.out.println("El automovil esta apagado");
        } else {
            velocidad = velocidad + incremento;
            System.out.println("Acelerando... Velocidad actual: " + velocidad + " km/h");
        }
    }

    public void frenar(int decremento) {
        if (encendido == false) {
            System.out.println("El automovil esta apagado");
            return;
        }
        if (velocidad == 0) {
            System.out.println("El automovil ya esta detenido.");
            return;
        }
        if (decremento <= 0) {
            System.out.println("El decremento debe ser mayor que 0");
            return;
        }
        if (decremento >= velocidad) {
            velocidad = 0;
            System.out.println("Frenado por completo... Velocidad actual: " + velocidad + " km/h");
        } else {
            velocidad = velocidad - decremento;
            System.out.println("Frenando... Velocidad actual: " + velocidad + " km/h");
        }
    }
    
    public void imprimirEstado() {
        System.out.println(toString());
    }

    public String toString() {
        return "Modelo: " + modelo + "\nAño: " + anio + "\nVelocidad: " + velocidad + " km/h" + "\nEstado: " + (encendido ? "Encendido" : "Apagado");
    }
}
