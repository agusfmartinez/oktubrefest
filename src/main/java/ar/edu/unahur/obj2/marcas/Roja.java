package ar.edu.unahur.obj2.marcas;

public class Roja extends Negra{

    public Roja(Double lupulo, String pais) {
        super(lupulo, pais);
    }

    @Override
    public Double getGraduacion() {
        return super.getGraduacion() * 1.25;
    }

    
}
