package jogo.appstate;

import jogo.framework.math.Vec3;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.character.Player;
import jogo.gameobject.item.inventario.Slot;
import jogo.voxel.VoxelWorld;
import java.io.File;
import java.util.Scanner;

public class LoadGame {

    // recebe as mudanças de blocos
    public static long load(Player player, VoxelWorld world) {
        File f = new File("game.txt");
        if (!f.exists()) {
            System.out.println("Nenhum save encontrado.");
            return -1; // Retorna -1 se não houver save
        }

        long loadedSeed = 0;

        // cria scanner
        try (Scanner sc = new Scanner(f)) {
            Inventario inv = player.getinventario();
            sc.useLocale(java.util.Locale.US);

            while (sc.hasNext()) {
                String type = sc.next();

                switch (type) {
                    case "SEED" -> {
                        loadedSeed = sc.nextLong();
                    }

                    case "POS" -> {
                        float x = sc.nextFloat();
                        float y = sc.nextFloat();
                        float z = sc.nextFloat();
                        player.setPosition(new Vec3(x, y, z));
                    }

                    case "SLOT" -> {
                        int index = sc.nextInt();
                        byte id = (byte) sc.nextInt();
                        int qtd = sc.nextInt();
                        // Ajuste para garantir que o slot existe
                        Slot s = inv.getSlots()[index];
                        if (s != null) {
                            s.setID(id);
                            s.setQuantidade(qtd);
                        }
                    }

                    case "BLOCK" -> {
                        int x = sc.nextInt();
                        int y = sc.nextInt();
                        int z = sc.nextInt();
                        byte id = (byte) sc.nextInt();
                        // Aplica a mudança diretamente no mundo carregado
                        world.setBlock(x, y, z, id);
                    }
                }
            }
            System.out.println("Jogo carregado!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return loadedSeed;
    }
}