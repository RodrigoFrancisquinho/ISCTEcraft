package jogo.voxel;

// CORREÇÃO 1: Importar o Item correto (o pai das ferramentas)
import jogo.gameobject.character.Item;

import jogo.gameobject.item.ferramentas.*;
import jogo.gameobject.item.minerios.*;
import java.util.ArrayList;
import java.util.List;

public class VoxelPaleteItens {

    private final List<Item> items = new ArrayList<>();

    // OFFSET: Os itens vão começar no ID 100 para não se misturarem com os blocos (0-99)
    public static final int ITEM_OFFSET = 100;

    public byte register(Item item) {
        items.add(item);
        // O ID interno na lista é 0, 1, 2...
        // Mas o ID público será 100, 101, 102...
        int id = (items.size() - 1) + ITEM_OFFSET;

        if (id > 255) throw new IllegalStateException("Demasiados tipos de itens (>255)");
        return (byte) id;
    }

    public Item get(byte id) {
        int val = Byte.toUnsignedInt(id);

        // Se o ID for menor que 100, é um bloco, não um item! Retorna null.
        if (val < ITEM_OFFSET) return null;

        // Converte de volta para o índice da lista (ex: 100 -> 0)
        int idx = val - ITEM_OFFSET;

        if (idx < 0 || idx >= items.size()) return null;
        return items.get(idx);
    }

    public int size() { return items.size(); }

    public static VoxelPaleteItens defaultPalette() {
        VoxelPaleteItens p = new VoxelPaleteItens();

        // Registar Itens (IDs vão ser gerados automaticamente a partir de 100)
        p.register(new PicaretaRedstone());   // ID 100
        p.register(new EspadaFerro());        // ID 101
        p.register(new PicaretaOuro());       // ID 102
        p.register(new PaEsmeralda());        // ID 103
        p.register(new EnxadaLapisLazuli());  // ID 104
        p.register(new MachadoLapisLazuli()); // ID 105
        p.register(new Tesoura());            // ID 106

        // Registar Minérios (como itens de drop)
        p.register(new Redstone());           // ID 107
        p.register(new Diamond());            // ID 108
        p.register(new Emerald());            // ID 109
        p.register(new Ferro());              // ID 110
        p.register(new Lapis());              // ID 111
        p.register(new Ouro());               // ID 112

        return p;
    }

    public static final byte PICARETA_REDSTONE_ID = (byte) 100;
    public static final byte ESPADA_FERRO_ID = (byte) 101;
    public static final byte PICARETA_OURO_ID = (byte) 102;
    public static final byte PA_ESMERALDA_ID = (byte) 103;
    public static final byte ENXADA_LAPIS_ID = (byte) 104;
    public static final byte MACHADO_LAPIS_ID = (byte) 105;
    public static final byte TESOURA_ID = (byte) 106;

    public static final byte ORE_REDSTONE_ID = (byte) 107;
    public static final byte ORE_DIAMOND_ID = (byte) 108;
    public static final byte ORE_EMERALD_ID = (byte) 109;
    public static final byte ORE_IRON_ID = (byte) 110;
    public static final byte ORE_LAPIS_ID = (byte) 111;
    public static final byte ORE_GOLD_ID = (byte) 112;
}