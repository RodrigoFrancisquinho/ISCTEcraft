package jogo.gameobject.item;

import jogo.gameobject.character.Item;

public abstract class FerramentaMine extends Item {
    private int eficiencia;
    private int durabilidade;
    private int durabilidadeMaxima;

    public FerramentaMine(String name, int eficiencia, int durabilidade, String textura) {
        super(name, textura);
        this.eficiencia = eficiencia;
        this.durabilidade = durabilidade;
        this.durabilidadeMaxima = durabilidade;
    }

    public float getEficienciaContra(byte blocoID) {
        return 1.0f;
    }

    public int getEficiencia() {
        return eficiencia;
    }

    public int getDurabilidade() {
        return durabilidade;
    }

    public void gastarDurabilidade() {
        this.durabilidade--;
    }

    public boolean estaQuebrada() {
        return this.durabilidade <= 0;
    }
}