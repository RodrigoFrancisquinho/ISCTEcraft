package jogo.gameobject.item.ferramentas;

import jogo.voxel.VoxelPalette;
import jogo.gameobject.item.FerramentaMine;

public class Tesoura extends FerramentaMine {
    public Tesoura() {
        super("Tesoura", 6, 90, "Textures/tesoura.png");
    }
    @Override
    public float getEficienciaContra(byte blocoID) {
        if (blocoID == VoxelPalette.LEAVES_ID) {

            return getEficiencia();
        }

        return 1.5f;
    }
}
