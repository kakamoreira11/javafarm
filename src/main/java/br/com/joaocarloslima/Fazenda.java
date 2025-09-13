package br.com.joaocarloslima;

import java.util.ArrayList;
import java.util.List;
import br.com.joaocarloslima.model.Batata;
import br.com.joaocarloslima.model.Morango;
import br.com.joaocarloslima.model.Cenoura;


public class Fazenda {
    private List<Terreno> terrenos;
    private Celeiro celeiro;
    private final int LINHAS = 13;
    private final int COLUNAS = 13;

    public Fazenda() {
        this.celeiro = new Celeiro();
        this.terrenos = new ArrayList<>();
        inicializarTerrenos();
    }

    private void inicializarTerrenos() {
        for (int x = 0; x < LINHAS; x++) {
            for (int y = 0; y < COLUNAS; y++) {
                terrenos.add(new Terreno(x, y));
            }
        }
    }

    public void plantarBatata(int x, int y) {
        Terreno terreno = getTerreno(x, y);
        
        if (terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno (" + x + ", " + y + ") já está ocupado.");
        }
        
        if (!celeiro.temBatatas()) {
            throw new IllegalStateException("Não há batatas disponíveis no celeiro para plantar.");
        }
        
        celeiro.consumirBatata();
        terreno.plantar(new Batata());
    }

    public void plantarCenoura(int x, int y) {
        Terreno terreno = getTerreno(x, y);
        
        if (terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno (" + x + ", " + y + ") já está ocupado.");
        }
        
        if (!celeiro.temCenouras()) {
            throw new IllegalStateException("Não há cenouras disponíveis no celeiro para plantar.");
        }
        
        celeiro.consumirCenoura();
        terreno.plantar(new Cenoura());
    }

    public void plantarMorango(int x, int y) {
        Terreno terreno = getTerreno(x, y);
        
        if (terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno (" + x + ", " + y + ") já está ocupado.");
        }
        
        if (!celeiro.temMorangos()) {
            throw new IllegalStateException("Não há morangos disponíveis no celeiro para plantar.");
        }
        
        celeiro.consumirMorango();
        terreno.plantar(new Morango());
    }

    public void colher(int x, int y) {
        Terreno terreno = getTerreno(x, y);
        
        if (!terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno (" + x + ", " + y + ") está vazio. Não há nada para colher.");
        }
        
        if (!terreno.podeColher()) {
            throw new IllegalStateException("Produto no terreno (" + x + ", " + y + ") ainda não está pronto para colheita.");
        }
        
        terreno.colher(celeiro);
    }

    public Terreno getTerreno(int x, int y) {
        if (x < 0 || x >= LINHAS || y < 0 || y >= COLUNAS) {
            throw new IllegalArgumentException("Coordenadas inválidas: (" + x + ", " + y + ")");
        }
        
        for (Terreno terreno : terrenos) {
            if (terreno.getX() == x && terreno.getY() == y) {
                return terreno;
            }
        }
        
        throw new IllegalStateException("Terreno (" + x + ", " + y + ") não encontrado.");
    }

    public void avancarCiclo() {
        for (Terreno terreno : terrenos) {
            terreno.crescerProdutos();
        }
    }

    public Celeiro getCeleiro() { return celeiro; }
    public List<Terreno> getTerrenos() { return terrenos; }
    public int getLinhas() { return LINHAS; }
    public int getColunas() { return COLUNAS; }

    public String getInfo() {
        int terrenosOcupados = 0;
        int terrenosProntos = 0;
        
        for (Terreno terreno : terrenos) {
            if (terreno.estaOcupado()) {
                terrenosOcupados++;
                if (terreno.podeColher()) {
                    terrenosProntos++;
                }
            }
        }
        
        return String.format("Fazenda %dx%d - Terrenos: %d/%d ocupados (%d prontos) | %s",
                LINHAS, COLUNAS, terrenosOcupados, terrenos.size(), terrenosProntos, celeiro.getInfo());
    }
}