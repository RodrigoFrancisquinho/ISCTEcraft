package jogo.appstate;

import jogo.framework.math.Vec3;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.character.Player;
import jogo.gameobject.item.inventario.Slot; // Corrigido: Slot com S maiúsculo
import jogo.voxel.VoxelWorld.Vector3i;

import java.io.*;
import java.util.Map;

public class SaveGame {
    public static void save(Player player, long seed, Map<Vector3i, Byte> modifiedBlocks) {

        File file = new File("game.txt");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            bw.write("SEED " + seed);
            bw.newLine();

            Vec3 p = player.getPosition();
            bw.write("POS " + p.x + " " + p.y + " " + p.z);
            bw.newLine();

            Inventario inv = player.getinventario();
            Slot[] slots = inv.getSlots();

            for (int i = 0; i < slots.length; i++) {
                Slot s = slots[i];
                if (s != null) {
                    bw.write("SLOT " + i + " " + s.getVoxelID() + " " + s.getQuantidade());
                    bw.newLine();
                }
            }

            // Percorre o mapa de mudanças (Coordenada -> Novo ID do Bloco)
            for (Map.Entry<Vector3i, Byte> entry : modifiedBlocks.entrySet()) {
                Vector3i pos = entry.getKey();
                byte blockID = entry.getValue();
                // Escreve no ficheiro "BLOCK x y z id"
                bw.write("BLOCK " + pos.x + " " + pos.y + " " + pos.z + " " + blockID);
                bw.newLine();
            }

            bw.flush();
            System.out.println("Jogo guardado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao escrever no ficheiro: " + e.getMessage());
        }
    }
}