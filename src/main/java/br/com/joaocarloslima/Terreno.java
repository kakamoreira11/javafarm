package br.com.joaocarloslima;

import br.com.joaocarloslima.model.Batata;
import br.com.joaocarloslima.model.Morango;
import br.com.joaocarloslima.model.Cenoura;
import java.util.Objects;

public class Terreno {

    private Batata batata;
    private Cenoura cenoura;
    private Morango morango;
    private int x;
    private int y;

    public Terreno(int x, int y) {
        this.x = x;
        this.y = y;
        this.batata = null;
        this.cenoura = null;
        this.morango = null;
    }

    public void plantar(Batata batata) {
        if (!estaOcupado()) {
            this.batata = batata;
        }
    }

    public void plantar(Cenoura cenoura) {
        if (!estaOcupado()) {
            this.cenoura = cenoura;
        }
    }

    public void plantar(Morango morango) {
        if (!estaOcupado()) {
            this.morango = morango;
        }
    }

    public void colher(Celeiro celeiro) {
        if (batata != null && batata.podeColher()) {
            celeiro.armazenarBatata();
            batata = null;
        } else if (cenoura != null && cenoura.podeColher()) {
            celeiro.armazenarCenoura();
            cenoura = null;
        } else if (morango != null && morango.podeColher()) {
            celeiro.armazenarMorango();
            morango = null;
        }
    }

    public boolean estaOcupado() {
        return batata != null || cenoura != null || morango != null;
    }

    public void crescerProdutos() {
        if (batata != null) {
            batata.crescer();
        }
        if (cenoura != null) {
            cenoura.crescer();
        }
        if (morango != null) {
            morango.crescer();
        }
    }

    public Batata getBatata() { return batata; }
    public Cenoura getCenoura() { return cenoura; }
    public Morango getMorango() { return morango; }
    public int getX() { return x; }
    public int getY() { return y; }

    public Object getProduto() {
        if (batata != null) return batata;
        if (cenoura != null) return cenoura;
        if (morango != null) return morango;
        return null;
    }

    public String getImagemProduto() {
        if (batata != null) return batata.getImagem();
        if (cenoura != null) return cenoura.getImagem();
        if (morango != null) return morango.getImagem();
        return null;
    }

    public boolean podeColher() {
        if (batata != null) return batata.podeColher();
        if (cenoura != null) return cenoura.podeColher();
        if (morango != null) return morango.podeColher();
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Terreno terreno = (Terreno) o;
        return x == terreno.x && y == terreno.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}