package Classes;

public class Dimensoes implements Cloneable {
    private Double altura;
    private Double largura;
    private Double peso;

    public Double getAltura()          { return altura; }
    public void setAltura(Double a)    { this.altura = a; }
    public Double getLargura()         { return largura; }
    public void setLargura(Double l)   { this.largura = l; }
    public Double getPeso()            { return peso; }
    public void setPeso(Double p)      { this.peso = p; }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}