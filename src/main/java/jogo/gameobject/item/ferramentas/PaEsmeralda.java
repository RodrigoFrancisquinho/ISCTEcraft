package jogo.gameobject.item.ferramentas;

import jogo.voxel.VoxelPalette;
import jogo.gameobject.item.FerramentaMine;

public class PaEsmeralda extends FerramentaMine {
    public PaEsmeralda() {
        super("Pa de esmeralda", 7, 110, "Textures/pa_esmeralda.png");
    }

    @Override
    public float getEficienciaContra(byte blocoID) {
        if (blocoID == VoxelPalette.DIRT_ID || blocoID == VoxelPalette.GRASS_ID) {
            return getEficiencia(); // Rápido na terra!
        }
        return 1.5f;
    }
}
