package ar.edu.unahur.obj2.marcas;

public class Jarra {
    private Double litros;
    private Marca marca;

    public Jarra(Double litros, Marca marca) {
        this.litros = litros;
        this.marca = marca;
    }

    public Double getLitros() {
        return litros;
    }

    public Double getContenidoAlcohol() {
        return litros * marca.getGraduacion() / 100;
    }

    public String getPais(){
        return marca.getPais();
    }

    public Marca getMarca(){
        return marca;
    }

}
