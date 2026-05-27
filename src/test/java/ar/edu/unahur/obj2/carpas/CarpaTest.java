package ar.edu.unahur.obj2.carpas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.marcas.*;
import ar.edu.unahur.obj2.pais.Pais;
import ar.edu.unahur.obj2.persona.Persona;

public class CarpaTest {
    @Test
    void testPersonaAlemanaIngresaALaCarpa() {

        Marca rubia = new Rubia(5.0, "Alemania", 8.0);
        Carpa carpa = new Carpa(5, true, rubia);

        Persona persona = new Persona(80.0, true, 100, new Pais("Alemania"));

        carpa.ingresarPersona(persona);

        assertTrue(carpa.estaEnLaCarpa(persona));
    }

    @Test
    void testPersonaAlemanaIngresaALaCarpa_yNoEscuchaMusicaTradicional() {

        Marca rubia = new Rubia(5.0, "Alemania", 8.0);
        Carpa carpa = new Carpa(5, true, rubia);

        Persona persona = new Persona(80.0, false, 100, new Pais("Alemania"));

        assertThrows(RuntimeException.class, 
            () -> carpa.ingresarPersona(persona)
        );

    }

    @Test
    void testPersonaAlemanaIngresaALaCarpa_yLeSirvenJarra() {

        Marca rubia = new Rubia(5.0, "Alemania", 8.0);
        Carpa carpa = new Carpa(5, true, rubia);

        Persona persona = new Persona(80.0, true, 7, new Pais("Alemania"));

        carpa.ingresarPersona(persona);

        carpa.servirJarraAPersona(2.0, persona);

        assertEquals(1, carpa.cantidadEbriosEmpedernidos());
    }

    @Test
    void testPersonaAlemanaIngresaALaCarpa_leSirvenJarra_yEsPatriota() {

        Marca rubia = new Rubia(5.0, "Alemania", 8.0);
        Carpa carpa = new Carpa(5, true, rubia);

        Persona persona = new Persona(80.0, true, 7, new Pais("Alemania"));

        carpa.ingresarPersona(persona);

        carpa.servirJarraAPersona(2.0, persona);

        assertTrue(persona.esPatriota());
    }

    @Test
    void testPersonaAlemanaIngresaALaCarpa_leSirvenJarra_yNoEsPatriota() {

        Marca negra = new Negra(10.0, "Chequia");
        Carpa carpa = new Carpa(5, true, negra);

        Persona persona = new Persona(80.0, true, 7, new Pais("Alemania"));

        carpa.ingresarPersona(persona);

        carpa.servirJarraAPersona(2.0, persona);

        assertFalse(persona.esPatriota());
    }
}
