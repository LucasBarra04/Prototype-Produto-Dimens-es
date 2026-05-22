package Classes;

public class Produto implements Cloneable {
    private String nome;
    private Double preco;
    private String categoria;
    private Dimensoes dimensoes;

    public String getNome()               { return nome; }
    public void setNome(String nome)      { this.nome = nome; }
    public Double getPreco()              { return preco; }
    public void setPreco(Double preco)    { this.preco = preco; }
    public String getCategoria()          { return categoria; }
    public void setCategoria(String c)    { this.categoria = c; }
    public Dimensoes getDimensoes()       { return dimensoes; }
    public void setDimensoes(Dimensoes d) { this.dimensoes = d; }

    @Override
    public Object clone() {
        try {
            Produto clone = (Produto) super.clone();
            clone.dimensoes = (Dimensoes) this.dimensoes.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}