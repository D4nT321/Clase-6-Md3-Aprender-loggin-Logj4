package com.devsenior;
import org.apache.logging.log4j.*; 

public class Empleado {

     private static final Logger logger = LogManager.getLogger(Empleado.class);

    // Atributos nombre, edad, salario 
    private String nombre;
    private int edad;
    private double salario;

   

    public Empleado(String nombre, int edad, double salario) {
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario; 

         if(edad < 18){
            logger.warn("El empleado " + nombre + " es menor de edad.");
        }
    }


    // Aumentar salario
    public void aumentarSalario(double cantidad) {
       
       if(cantidad < 0){
            logger.warn("El aumento de salario no puede ser negativo para el empleado " + cantidad);
            return;
        }

        this.salario += cantidad;
    }

    @Override
    public String toString() {  // To string sirve para imprimir el objeto es decir
    //  convertir el objeto en una cadena de texto
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", salario=" + salario +
                '}';
    }
  
    }
























