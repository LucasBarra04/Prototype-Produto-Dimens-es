package Classes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoPrototypeTest {

    private Produto original;

    @BeforeEach
    void setUp() {
        Dimensoes dim = new Dimensoes();
        dim.setAltura(30.0);
        dim.setLargura(20.0);
        dim.setPeso(1.5);

        original = new Produto();
        original.setNome("Notebook Gamer");
        original.setPreco(4999.90);
        original.setCategoria("Eletronicos");
        original.setDimensoes(dim);
    }

    @Test
    void cloneDeveRetornarInstanciaDiferente() {
        Produto clone = (Produto) original.clone();
        assertNotSame(original, clone);
    }

    @Test
    void cloneDeveCopiarsValoresPrimitivos() {
        Produto clone = (Produto) original.clone();
        assertEquals(original.getNome(),      clone.getNome());
        assertEquals(original.getPreco(),     clone.getPreco());
        assertEquals(original.getCategoria(), clone.getCategoria());
    }

    @Test
    void cloneDimensoesDeveSerInstanciaDiferente() {
        Produto clone = (Produto) original.clone();
        assertNotSame(original.getDimensoes(), clone.getDimensoes());
    }

    @Test
    void alterarNomeDoCloneNaoDeveAfetarOriginal() {
        Produto clone = (Produto) original.clone();
        clone.setNome("Notebook Gamer Plus");
        assertEquals("Notebook Gamer", original.getNome());
    }

    @Test
    void alterarPrecoDoCloneNaoDeveAfetarOriginal() {
        Produto clone = (Produto) original.clone();
        clone.setPreco(5999.90);
        assertEquals(4999.90, original.getPreco(), 0.01);
    }

    @Test
    void alterarPesoDoCloneNaoDeveAfetarOriginal() {
        Produto clone = (Produto) original.clone();
        clone.getDimensoes().setPeso(2.5);
        assertEquals(1.5, original.getDimensoes().getPeso(), 0.01);
    }

    @Test
    void alterarAlturaDoCloneNaoDeveAfetarOriginal() {
        Produto clone = (Produto) original.clone();
        clone.getDimensoes().setAltura(45.0);
        assertEquals(30.0, original.getDimensoes().getAltura(), 0.01);
    }

    @Test
    void cloneDimensoesDeveCopiarsValores() {
        Produto clone = (Produto) original.clone();
        assertEquals(original.getDimensoes().getAltura(),  clone.getDimensoes().getAltura());
        assertEquals(original.getDimensoes().getLargura(), clone.getDimensoes().getLargura());
        assertEquals(original.getDimensoes().getPeso(),    clone.getDimensoes().getPeso());
    }
}