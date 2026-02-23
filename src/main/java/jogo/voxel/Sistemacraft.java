package jogo.voxel;

import jogo.gameobject.character.Player;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.item.inventario.Receita;

public class Sistemacraft {
    private Player player;
    private Inventario inv;
    private Receita receita;

    public Sistemacraft(Player player, Inventario inv, Receita receita) {
        this.player = player;
        this.inv = inv;
        this.receita = receita;
    }
}