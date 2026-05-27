package ar.edu.unahur.obj2.persona;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import ar.edu.unahur.obj2.carpas.Carpa;
import ar.edu.unahur.obj2.marcas.Jarra;
import ar.edu.unahur.obj2.marcas.Marca;
import ar.edu.unahur.obj2.pais.Pais;

public class Persona {
    private Double peso;
    private final List<Jarra> jarras = new ArrayList<>();
    private Boolean musicaTradicional;
    private Integer aguante;
    private Pais nacionalidad;

    public Persona(Double peso, Boolean musicaTradicional, Integer aguante, Pais nacionalidad) {
        this.peso = peso;
        this.musicaTradicional = musicaTradicional;
        this.aguante = aguante;
        this.nacionalidad = nacionalidad;
    }

    public Double getPeso() {
        return peso;
    }

    public Boolean getMusicaTradicional() {
        return musicaTradicional;
    }

    public Integer getAguante() {
        return aguante;
    }

    public List<Jarra> getJarras() {
        return jarras;
    }

    public void agregarJarra(Jarra jarra) {
        jarras.add(jarra);
    }

    public Integer cantidadDeJarras(){
        return jarras.size();
    }

    public Double totalAlcoholIngerido(){
        return jarras.stream()
        .mapToDouble(j -> j.getContenidoAlcohol())
        .sum();
    }

    public Boolean estaEbria(){
        return Boolean.valueOf(totalAlcoholIngerido() * peso > aguante);
    }

    public Boolean leGusta(Marca marca){
        return switch (nacionalidad.nombre()){
            case "Belgica" -> marca.getLupulo() > 4;
            case "Republica Checa" -> marca.getGraduacion() > 8;
            default -> Boolean.TRUE; //aleman le gustan todas al igual que cualquier otro
        };
    }

    public Boolean quiereEntrar(Carpa carpa){
        return leGustCervezaDeCarpa(carpa) && cumplePreferenciaMusical(carpa) && condicionNacionalidad(carpa);
    }

    public Boolean leGustCervezaDeCarpa(Carpa carpa){
        return Boolean.valueOf(leGusta(carpa.getMarca()));
    }

    public Boolean cumplePreferenciaMusical(Carpa carpa){
        return Boolean.valueOf(musicaTradicional.equals(carpa.getBandaTradicional()));
    }

    public Boolean condicionNacionalidad(Carpa carpa){
        return switch (nacionalidad.nombre()){
            case "Alemania" -> carpa.cantidadPersonasCarpa() % 2 == 0;
            default -> Boolean.TRUE;
        };
    }

    public Boolean esEbrioEmpedernido(){
        return estaEbria() && jarras.stream()
        .allMatch(j -> j.getLitros() >= 1);
    }

    public Boolean esPatriota(){
        return jarras.stream()
        .allMatch(j -> j.getPais().equals(nacionalidad.nombre()));
    }

    public Boolean sonCompatibles(Persona otra) {
        Set<Marca> misMarcas = jarras.stream().map(Jarra::getMarca).collect(Collectors.toSet());
        Set<Marca> susMarcas = otra.getJarras().stream().map(Jarra::getMarca).collect(Collectors.toSet());
        
        long coincidencias = misMarcas.stream().filter(susMarcas::contains).count();
        long diferencias = misMarcas.size() + susMarcas.size() - 2 * coincidencias;
        
        return coincidencias > diferencias;
    }


    public Pais getNacionalidad() {
        return nacionalidad;
    }
    
}
