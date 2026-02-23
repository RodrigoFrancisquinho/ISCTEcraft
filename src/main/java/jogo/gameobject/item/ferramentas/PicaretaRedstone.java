package jogo.gameobject.item.ferramentas;

import jogo.gameobject.item.FerramentaMine;
import jogo.voxel.VoxelPalette;

public class PicaretaRedstone extends FerramentaMine {
    public PicaretaRedstone() {
        super("Picareta de diamante", 7, 140, "Textures/picareta_redstone.png");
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
