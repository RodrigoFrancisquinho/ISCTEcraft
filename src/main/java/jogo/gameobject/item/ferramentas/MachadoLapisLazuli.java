package jogo.gameobject.item.ferramentas;

import jogo.voxel.VoxelPalette;
import jogo.gameobject.item.FerramentaMine;

public class MachadoLapisLazuli extends FerramentaMine {
    public MachadoLapisLazuli() {
        super("Machado de Lapis lazuli", 5, 90, "Textures/machado_lapis.png");
    }
    @Override
    public float getEficienciaContra(byte blocoID) {
        // Se o bloco for PEDRA ou MINÉRIOS, usa a eficiência máxima (5.0)
        if (blocoID == VoxelPalette.WOOD_ID) {

            return getEficiencia(); // Retorna 5.0f
        }

        return 1.5f;
    }
}
