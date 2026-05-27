package ar.edu.unahur.obj2.carpas;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.marcas.Jarra;
import ar.edu.unahur.obj2.marcas.Marca;
import ar.edu.unahur.obj2.persona.Persona;

public class Carpa {
    private Integer limitePersonas;
    private Boolean bandaTradicional;
    private Marca marca;
    private List<Persona> personas = new ArrayList<>();

    public Carpa(Integer limitePersonas, Boolean bandaTradicional, Marca marca) {
        this.limitePersonas = limitePersonas;
        this.bandaTradicional = bandaTradicional;
        this.marca = marca;
    }

    public Boolean getBandaTradicional() {
        return bandaTradicional;
    }

    public Marca getMarca() {
        return marca;
    }

    public Integer cantidadPersonasCarpa(){
        return personas.size();
    }

    public Boolean dejaEntrarPersona(Persona persona){
        return alcanzaLimiteDePersonas() && !persona.estaEbria();
    }

    public Boolean alcanzaLimiteDePersonas(){
        return Boolean.valueOf(cantidadPersonasCarpa() < limitePersonas);
    }

    public Boolean puedeEntrarPersona(Persona persona){
        return dejaEntrarPersona(persona) && persona.quiereEntrar(this);
    }

    public void ingresarPersona(Persona persona){
        if (puedeEntrarPersona(persona)){
            personas.add(persona);
        } else {
           throw new RuntimeException("No ingresa.");
        }
    }

    public void servirJarraAPersona(Double litros, Persona persona){
        if (estaEnLaCarpa(persona)){
            persona.agregarJarra(new Jarra(litros, marca));
        } else{
             throw new RuntimeException("No esta en la carpa.");
        }
    }

    public Boolean estaEnLaCarpa(Persona persona) {
        return Boolean.valueOf(personas.contains(persona));
    }

    public Integer cantidadEbriosEmpedernidos(){
        return personas.stream().filter(Persona::esEbrioEmpedernido).toList().size();
    }

    public Boolean esHomogenia(){
        if (!personas.isEmpty()){
            String nacionalidad = personas.get(0).getNacionalidad().nombre();
            return personas.stream().allMatch(p -> p.getNacionalidad().nombre().equals(nacionalidad));
        }
        throw new RuntimeException("No hay personas en la carpa"); 
    }

    
}
