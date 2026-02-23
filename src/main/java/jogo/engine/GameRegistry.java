package jogo.engine;

import jogo.gameobject.GameObject;
import jogo.voxel.VoxelPaleteItens;
import jogo.voxel.VoxelPalette;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameRegistry {
    // Apenas guarda a lista de objetos lógicos
    private final List<GameObject> objects = new ArrayList<>();
    private final VoxelPalette blockPalette;
    private final VoxelPaleteItens itemPalette;

    // Construtor vazio (não precisa de física nem rootNode)
    public GameRegistry() {
        this.blockPalette = VoxelPalette.defaultPalette();
        this.itemPalette = VoxelPaleteItens.defaultPalette();
    }

    public synchronized void add(GameObject obj) {
        if (obj != null && !objects.contains(obj)) {
            objects.add(obj);
        }
    }

    public VoxelPalette getBlockPalette() {
        return blockPalette;
    }

    public VoxelPaleteItens getItemPalette() {
        return itemPalette;
    }

    public synchronized void remove(GameObject obj) {
        objects.remove(obj);
    }

    public synchronized List<GameObject> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(objects));
    }
}