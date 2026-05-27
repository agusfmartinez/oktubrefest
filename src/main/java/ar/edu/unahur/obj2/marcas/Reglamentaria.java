package ar.edu.unahur.obj2.marcas;

public class Reglamentaria {
    private static Reglamentaria instance = new Reglamentaria();
    private static Double valor = 6.0;
    
    private Reglamentaria() {
    }

    public static Reglamentaria getInstance() {
        return instance;
    }

    public static Double getValor(){
        return valor;
    }

    public static void setValor(Double nuevoValor){
        valor = nuevoValor;
    }
}
