package com.devsenior;

import org.apache.logging.log4j.*;



public class Main {

     private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        logger.info("Iniciamos aplicacion");

        // Creamos un logger para empleados y gerentes
        Empleado emp1 = new Empleado("Juan", 30,  3000);
        Gerente ger1 = new Gerente("Ana", 40,  5000, "Ventas");

        logger.info("Informacion del empleado: " + emp1);
        logger.info("Informacion del gerente: " + ger1);


        // Aumentar salarios
        emp1.aumentarSalario(10);
        ger1.aumentarSalario(15);

        logger.info("Salario del empleado despues del aumento: " + emp1);
        logger.info("Salario del gerente despues del aumento: " + ger1);

        // mensaje logger de cierre
        logger.info("Finalizamos aplicacion");
        logger.trace("Este es un mensaje de traza");
        logger.debug("Este es un mensaje de depuracion");
        logger.warn("Este es un mensaje de advertencia");
        logger.error("Este es un mensaje de error");
        logger.fatal("Este es un mensaje fatal");

    }
}