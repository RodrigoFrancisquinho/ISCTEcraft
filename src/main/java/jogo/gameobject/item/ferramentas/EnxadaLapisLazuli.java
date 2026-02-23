package jogo.gameobject.item.ferramentas;

import jogo.voxel.VoxelPalette;
import jogo.gameobject.item.FerramentaMine;

public class EnxadaLapisLazuli extends FerramentaMine {
    public EnxadaLapisLazuli() {
        super("Armadura de esmeralda", 5, 90, "Textures/enxada_lapis.png");
    }

    @Override
    public float getEficienciaContra(byte blocoID) {
        if (blocoID == VoxelPalette.GRASS_ID) {
            return getEficiencia(); // Rápido na terra!
        }
        return 1.5f;
    }
}
