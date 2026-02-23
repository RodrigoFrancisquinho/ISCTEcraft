package jogo.gameobject.item.ferramentas;

import jogo.voxel.VoxelPalette;
import jogo.gameobject.item.FerramentaMine;

public class PicaretaOuro extends FerramentaMine {
    public PicaretaOuro() {
        super("Picareta de ouro", 4, 120, "Textures/picareta de ouro.png");
    }

    @Override
    public float getEficienciaContra(byte blocoID) {
        // Se o bloco for PEDRA ou MINÉRIOS, usa a eficiência máxima (5.0)
        if (blocoID == VoxelPalette.STONE_ID ||
                blocoID == VoxelPalette.IRON_ID ||
                blocoID == VoxelPalette.GOLD_ID ||
                blocoID == VoxelPalette.DIAMOND_ID ||
                blocoID == VoxelPalette.REDSTONE_ID ||
                blocoID == VoxelPalette.LAPIS_ID ||
                blocoID == VoxelPalette.EMERALD_ID) {

            return getEficiencia(); // Retorna 5.0f
        }

        return 1.5f;
    }
}
