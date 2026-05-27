package ar.edu.unahur.obj2.marcas;

public class Rubia extends Marca{
    private final Double graduacion;

    public Rubia(Double lupulo, String pais, Double graduacion) {
        super(lupulo, pais);
        this.graduacion = graduacion;
    }

    
    @Override
    public Double getGraduacion() {
        return graduacion;
    }

}
