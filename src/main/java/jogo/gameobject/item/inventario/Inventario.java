package jogo.gameobject.item.inventario;

public class Inventario {
    private Slot[] slots;


    public Inventario(int tamanho) {
        slots = new Slot[tamanho];
        for (int i = 0; i < tamanho; i++) {
            slots[i] = new Slot((byte) -1, 0);
        }
    }

    public void adicionarItem(byte voxelID, int quantidade) {
        for (Slot s : slots) {
            if (s.getVoxelID() == voxelID && s.adicionar(voxelID, quantidade)) {
                return;
            }
        }

        for (Slot s : slots) {
            if (s.vazio()) {
                s.adicionar(voxelID, quantidade);
                return;
            }
        }
    }

    public void removerItem(byte voxelID, int quantidade) {
        for (Slot s : slots) {
            if (s.getVoxelID() == voxelID) {
                s.remover(quantidade);
                return;
            }
        }
    }

    public Slot[] getSlots() {
        return slots;
    }

    public int getTamanho() {
        return slots.length;
    }

    public void setSlots(Slot[] slots) {
        this.slots = slots;
    }

    public byte getItemId(int slotIndex) {
        return slots[slotIndex].getVoxelID();
    }

    public int getItemCount(int slotIndex) {
        return slots[slotIndex].getQuantidade();
    }

    public void removeFromSlot(int slotIndex, int amount) {
        slots[slotIndex].remover(amount);
    }

    public byte Dropar(int index, int qtd) {
        if (index < 0 || index >= slots.length) return -1;

        Slot s = slots[index];

        if (s.vazio()) return -1;

        byte idRemovido = s.getVoxelID();

        if (s.remover(qtd)) {
            return idRemovido;
        }

        return -1;
    }

    public boolean necessidadecraft(byte voxelID, int quantidadeNecessaria) {
        int quantidadeEncontrada = 0;
        for (Slot s : slots) {
            if (s.getVoxelID() == voxelID) {
                quantidadeEncontrada += s.getQuantidade();
                if (s.getQuantidade() >= quantidadeNecessaria) {
                    removerItem(s.getVoxelID(), quantidadeNecessaria);
                    return true;
                }
            }
        }
        System.out.println("Recursos insuficientes");
        return false;
    }
}
