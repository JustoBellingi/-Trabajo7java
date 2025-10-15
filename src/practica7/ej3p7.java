/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica7;

/**
 *
 * @author Administrador
 */
abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularSueldo();
}

class EmpleadoPlanta extends Empleado {
    private double salarioPorMes;

    public EmpleadoPlanta(String nombre, double salarioPorMes) {
        super(nombre);
        this.salarioPorMes = salarioPorMes;
    }

    @Override
    public double calcularSueldo() {
        return salarioPorMes;
    }
}

class EmpleadoTemporal extends Empleado {
    private int diasTrabajados;
    private double pagoPorDia;

    public EmpleadoTemporal(String nombre, int diasTrabajados, double pagoPorDia) {
        super(nombre);
        this.diasTrabajados = diasTrabajados;
        this.pagoPorDia = pagoPorDia;
    }

    @Override
    public double calcularSueldo() {
        return diasTrabajados * pagoPorDia;
    }
}

public class ej3p7 {
    public static void main(String[] args) {
        Empleado[] empleados = {
            new EmpleadoPlanta("Gonzalo", 6821),
            new EmpleadoTemporal("Julieta", 10, 5000)
        };

        for (Empleado e : empleados) {
            System.out.println("Empleado: " + e.nombre + " tiene un sueldo de: " + e.calcularSueldo());

            if (e instanceof EmpleadoPlanta)
                System.out.println(" Es empleado de planta.");
            else if (e instanceof EmpleadoTemporal)
                System.out.println("Es empleado temporal.");
        }
    }
}
