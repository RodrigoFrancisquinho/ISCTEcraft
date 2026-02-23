package jogo.gameobject.item.inventario;

import jogo.gameobject.character.Item;
import jogo.gameobject.item.FerramentaMine;

public class Slot {
    private byte voxelID;
    private int quantidade;


    public Slot(byte voxelID, int quantidade) {
        this.voxelID = voxelID;
        this.quantidade = quantidade;
    }

    public byte getVoxelID() {
        return voxelID;
    }

    public void setID(byte id) {
        this.voxelID = id;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean vazio() {
        return voxelID == -1 || quantidade <= 0;
    }

    public boolean adicionar(byte voxelID, int quantidade) {
        int limiteStack = (voxelID >= 100 && voxelID<107) ? 1 : 64;

        // 2. Se o slot estiver vazio, aceita o item mas respeita o limite definido acima
        if (vazio()) {
            this.voxelID = voxelID;
            // Math.min garante que se tentares adicionar 10 espadas, ele só guarda 1
            this.quantidade = Math.min(quantidade, limiteStack);
            return true;
        }

        // 3. Se o slot já tiver o mesmo item e ainda houver espaço no stack
        if (this.voxelID == voxelID && this.quantidade < limiteStack) {
            // Adiciona a quantidade, mas nunca ultrapassa o limiteStack
            this.quantidade = Math.min(this.quantidade + quantidade, limiteStack);
            return true;
        }

        // Se o slot estiver cheio ou for um item diferente
        return false;
    }

    public boolean remover(int quantidade) {
        if (vazio()) return false;

        this.quantidade -= quantidade;
        if (this.quantidade <= 0) {
            this.quantidade = 0;
            this.voxelID = -1;
        }
        return true;
    }
}
