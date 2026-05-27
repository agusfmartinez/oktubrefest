package ar.edu.unahur.obj2.marcas;

public class Negra extends Marca{   
    public Negra(Double lupulo, String pais) {
        super(lupulo, pais);
    }

    @Override
    public Double getGraduacion() {
        return Double.min(Reglamentaria.getValor(), lupulo * 2);
    }

}
