package jogo.gameobject.item.inventario.receitas;

import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.item.inventario.Receita;
import jogo.gameobject.item.inventario.Slot;

public class SistemaCrafting {

    public static boolean tentarCraftar(Inventario inv, Receita receita) {
        // 1. Verificar se tem o primeiro ingrediente
        if (!temQuantidadeSuficiente(inv, receita.getInputID(), receita.getCusto())) {
            System.out.println("Falta ingrediente 1: " + receita.getInputID());
            return false;
        }

        // 2. Verificar se tem o segundo ingrediente (caso a receita use, custo > 0)
        if (receita.getCusto2() > 0) {
            if (!temQuantidadeSuficiente(inv, receita.getInput2(), receita.getCusto2())) {
                System.out.println("Falta ingrediente 2: " + receita.getInput2());
                return false;
            }
        }

        // Tirar os itens.
        consumirItens(inv, receita.getInputID(), receita.getCusto());

        if (receita.getCusto2() > 0) {
            consumirItens(inv, receita.getInput2(), receita.getCusto2());
        }

        // 4. Entregar o item final
        inv.adicionarItem(receita.getOutputID(), receita.getQuantidade());
        System.out.println("Item craftado: " + receita.getNome());
        return true;
    }

    private static boolean temQuantidadeSuficiente(Inventario inv, byte id, int qtdNecessaria) {
        int conta = 0;
        for (Slot s : inv.getSlots()) {
            if (s.getVoxelID() == id) {
                conta += s.getQuantidade();
            }
        }
        return conta >= qtdNecessaria;
    }

    private static void consumirItens(Inventario inv, byte id, int qtdParaRemover) {
        int restante = qtdParaRemover;
        for (Slot s : inv.getSlots()) {
            if (restante <= 0) break;

            if (s.getVoxelID() == id) {
                int noSlot = s.getQuantidade();
                // Se o slot tem mais ou igual ao que falta
                if (noSlot > restante) {
                    s.setQuantidade(noSlot - restante);
                    restante = 0;
                } else {
                    // Se o slot tem menos, tiramos tudo e continuamos a procurar
                    restante -= noSlot;
                    s.setQuantidade(0);
                    s.setID((byte)-1);
                }
            }
        }
    }
}