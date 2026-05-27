package ar.edu.unahur.obj2.persona;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.marcas.Jarra;
import ar.edu.unahur.obj2.marcas.Marca;
import ar.edu.unahur.obj2.marcas.Negra;
import ar.edu.unahur.obj2.marcas.Rubia;
import ar.edu.unahur.obj2.pais.Pais;

public class PersonaTest {
    private Marca rubia;
    private Marca negra;
    private Jarra jarraRubia;
    private Jarra jarraNegra;
    private Persona persona;
    
    @Test
    public void testContenidoAlcohol() {
        rubia = new Rubia(5.0, "Alemania", 8.0);  // 8% graduación
        negra = new Negra(10.0, "Chequia");       // calcula graduación
        jarraRubia = new Jarra(0.5, rubia);
        jarraNegra = new Jarra(1.0, negra);
        
        System.out.println("Contenido alcohol jarraRubia: " + jarraRubia.getContenidoAlcohol());

        assertEquals(0.04, jarraRubia.getContenidoAlcohol());
    }
    
    @Test
    public void testTotalAlcoholIngerido() {
        rubia = new Rubia(5.0, "Alemania", 8.0);  // 8% graduación
        negra = new Negra(10.0, "Chequia");       // calcula graduación
        jarraRubia = new Jarra(0.5, rubia);
        jarraNegra = new Jarra(1.0, negra);

        System.out.println("Graduación alcohol Negra: " + negra.getGraduacion());
        System.out.println("Contenido alcohol jarraNegra: " + jarraNegra.getContenidoAlcohol());

        persona = new Persona(80.0, true, 100, new Pais("Alemania"));
        persona.agregarJarra(jarraRubia);
        persona.agregarJarra(jarraNegra);
        // Verificar suma

        System.out.println("Total Alcohol Ingerido: " + persona.totalAlcoholIngerido());
        assertEquals(0.1, persona.totalAlcoholIngerido());
    }
    
    @Test
    public void testEstaEbria() {
        rubia = new Rubia(5.0, "Alemania", 8.0);  // 8% graduación
        negra = new Negra(10.0, "Chequia");       // calcula graduación
        jarraRubia = new Jarra(0.5, rubia);
        jarraNegra = new Jarra(1.0, negra);

        persona = new Persona(80.0, true, 50, new Pais("Alemania"));
        persona.agregarJarra(jarraRubia);
        persona.agregarJarra(jarraNegra);
        assertFalse(persona.estaEbria());
    }
    
    @Test
    public void testLeGusta() {
        rubia = new Rubia(5.0, "Alemania", 8.0);  // 8% graduación

        persona = new Persona(80.0, true, 100, new Pais("Belgica"));
        assertTrue(persona.leGusta(rubia));  // > 4 lúpulo
    }
}

