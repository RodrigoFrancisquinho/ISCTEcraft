package jogo.gameobject.character;

import jogo.gameobject.GameObject;

import java.util.HashMap;
import java.util.Map;

public abstract class Item extends GameObject {
    private static final Map<Byte, Item> itensRegistados = new HashMap<>();
    private String textura;

    public Item(String name, String textura) {
        super(name);
        this.textura = textura;
    }

    public String getTextura() {
        return textura;
    }

    //
    public static void registar(byte id, Item item) {
        itensRegistados.put(id, item);
    }

    //
    public static Item getPeloID(byte id) {
        return itensRegistados.get(id);
    }

    //
    public static boolean existe(byte id) {
        return itensRegistados.containsKey(id);
    }

    public void onInteract() {
    }
}