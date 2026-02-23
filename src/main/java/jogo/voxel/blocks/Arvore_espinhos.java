package jogo.voxel.blocks;

import jogo.voxel.TextureBlockType;

public class Arvore_espinhos extends TextureBlockType {
    public Arvore_espinhos() {
        super("Arvore de espinhos", "Textures/arvoresespinhos.png", 3f);
    }

    @Override
    public int getDamage() {
        return 5;
    }
}
