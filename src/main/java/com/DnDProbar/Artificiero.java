package com.DnDProbar;

public class Artificiero extends PersonajeBase {

    public Artificiero(String nombre, int edad, Raza raza, Antecedente antecedente) {
        super(nombre, edad, raza, Clase.ARTIFICIERO, antecedente);
    }

    @Override
    public void presentarHistoria() {
        System.out.println("\n--- HISTORIA DEL ARTIFICIERO ---");
        System.out.println(nombre + " es un maestro de la invención mágica, que une la ciencia con la hechicería.");
        System.out.println("Como " + formatearEnum(raza) + ", combina ingenio, alquimia y poder arcano para crear artefactos imposibles.");
        System.out.println("Su pasado como " + formatearEnum(antecedente).toLowerCase() + " lo llevó a descubrir secretos prohibidos de la tecnología mágica.");
        System.out.println("Historia del jugador: " + historia);
        System.out.println("¡" + nombre + " el " + formatearEnum(clase) + " activa sus artefactos brillantes!");
        System.out.println("¡Bienvenido, " + nombre + " el " + formatearEnum(clase) + " " + formatearEnum(raza) + "!");
        System.out.println("Tu aventura comienza entre chispas y humo arcano...");
    }
}
