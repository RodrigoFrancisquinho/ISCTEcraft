package jogo.voxel.blocks;

import jogo.voxel.TextureBlockType;

public class Magma extends TextureBlockType {

    public Magma() {
        super("Magma", "Textures/magma.png", 4f);
    }

    @Override
    public int getDamage() {
        return 10;
    }
}
