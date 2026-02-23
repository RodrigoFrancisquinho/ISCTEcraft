package jogo.gameobject.item;

import jogo.gameobject.GameObject;

public class DropdItem extends GameObject {
    private byte itemID;
    private int quantidade;

    public DropdItem(byte itemID) {
        super("Drop_" + System.nanoTime());
        this.position.set(position.x, position.y, position.z);
        this.itemID = itemID;
        this.quantidade = quantidade;
    }

    public byte getItemID() { return itemID; }
    public int getQuantidade() { return quantidade; }
}