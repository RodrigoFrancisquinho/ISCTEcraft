package jogo.appstate;

import jogo.engine.GameRegistry;
import com.jme3.app.Application;
import com.jme3.app.SimpleApplication;
import com.jme3.app.state.BaseAppState;
import com.jme3.asset.AssetManager;
import com.jme3.font.BitmapFont;
import com.jme3.font.BitmapText;
import com.jme3.math.ColorRGBA;
import com.jme3.scene.Node;
import com.jme3.scene.Spatial;
import com.jme3.ui.Picture;
import jogo.gameobject.character.Item;
import jogo.gameobject.character.Player;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.item.inventario.Slot;
import jogo.voxel.VoxelBlockType;
import jogo.voxel.VoxelPaleteItens;

import java.util.ArrayList;
import java.util.List;

public class HudAppState extends BaseAppState {

    private final Node guiNode;
    private final AssetManager assetManager;
    private final WorldAppState world;
    private BitmapText crosshair;
    private BitmapText textoVida;
    private Picture[] imagemslot;      // fundo dos slots
    private Picture[] imagemItem;      // textura dos blocos por cima
    private BitmapText[] slotquantidade;
    private float tempoAtualiza = 0f;
    private Player player;

    private Node craftingNode;
    private List<BitmapText> botoesReceitas = new ArrayList<>();
    private boolean menuAberto = false;
    private BitmapFont font;
    private Picture gameOverPic;
    private GameRegistry registry;


    public HudAppState(Node guiNode, AssetManager assetManager, WorldAppState world, GameRegistry gameRegistry) {
        this.guiNode = guiNode;
        this.assetManager = assetManager;
        this.world = world;
        this.registry = gameRegistry;
    }

    @Override
    protected void initialize(Application app) {
        font = assetManager.loadFont("Interface/Fonts/Default.fnt");

        // --- CROSSHAIR ---
        crosshair = new BitmapText(font, false);
        crosshair.setText("+");
        crosshair.setSize(font.getCharSet().getRenderedSize() * 2f);
        guiNode.attachChild(crosshair);
        centerCrosshair();

        // --- VIDA ---
        textoVida = new BitmapText(font, false);
        SimpleApplication sapp = (SimpleApplication) app;
        textoVida.setSize(font.getCharSet().getRenderedSize());
        textoVida.setText("Vida: ");
        textoVida.setLocalTranslation(10, sapp.getCamera().getHeight() - 10, 0);
        guiNode.attachChild(textoVida);

        // inventario
        imagemslot = new Picture[9];
        imagemItem = new Picture[9];
        slotquantidade = new BitmapText[9];

        for (int i = 0; i < 9; i++) {
            float x = 300 + i * 70;
            float y = 20;

            // Fundo do slot (quadrado base)
            Picture slotFundo = new Picture("slotFundo" + i);
            slotFundo.setImage(assetManager, "Textures/slot.png", true);
            slotFundo.setWidth(64);
            slotFundo.setHeight(64);
            slotFundo.setLocalTranslation(x, y, 0);
            guiNode.attachChild(slotFundo);
            imagemslot[i] = slotFundo;

            // Textura do item (por cima)
            Picture itemPic = new Picture("item" + i);
            itemPic.setWidth(48);
            itemPic.setHeight(48);
            itemPic.setLocalTranslation(x + 8, y + 8, 1); // centralizado no quadrado
            itemPic.setImage(assetManager, "Textures/fundo.png", true);
            guiNode.attachChild(itemPic);
            imagemItem[i] = itemPic;

            // Texto da quantidade
            BitmapText quantidade = new BitmapText(font, false);
            quantidade.setSize(font.getCharSet().getRenderedSize());
            quantidade.setLocalTranslation(x + 46, y + 15, 2);
            guiNode.attachChild(quantidade);
            slotquantidade[i] = quantidade;
        }

        //morte
        gameOverPic = new Picture("GameOver");
        try {
            gameOverPic.setImage(assetManager, "Interface/game_over.png", true);
        } catch (Exception e) {
            System.out.println("Aviso: Imagem game_over.png não encontrada na pasta Interface!");
        }

        gameOverPic.setWidth(500);
        gameOverPic.setHeight(300);

        // Centralizar no ecrã
        SimpleApplication sap = (SimpleApplication) app;
        float w = sapp.getCamera().getWidth();
        float h = sapp.getCamera().getHeight();
        gameOverPic.setLocalTranslation((w / 2) - 200, (h / 2) - 100, 10);

        // Começa escondida
        gameOverPic.setCullHint(Spatial.CullHint.Always);
        guiNode.attachChild(gameOverPic);
    }


    @Override
    public void update(float tpf) {
        centerCrosshair();

        if (player == null) return;

        tempoAtualiza += tpf;
        if (tempoAtualiza < 0.2f) return;
        tempoAtualiza = 0f;

        // Atualiza a vida do jogador
        textoVida.setText("Vida: " + player.getHealth());

        // inventario
        Inventario inv = player.getinventario();
        if (inv == null) return;

        Slot[] slots = inv.getSlots();

        int selecionado = player.getSlotSelecionado();

        for (int i = 0; i < slots.length; i++) {
            Slot s = slots[i];

            // Fundo do slot
            if (i == selecionado) {
                imagemslot[i].setImage(assetManager, "Textures/slotselecionado_mine.png", true);
            } else {
                imagemslot[i].setImage(assetManager, "Textures/slot.png", true);
            }

            // Conteúdo do slot
            if (s.vazio()) {
                imagemItem[i].setImage(assetManager, "Textures/fundo.png", true);
                slotquantidade[i].setText("");
            } else {
                String textura = getCaminhoTextura(s.getVoxelID());

                if (textura == null || textura.isEmpty()) {
                    imagemItem[i].setImage(assetManager, "Textures/slot.png", true);
                } else {
                    imagemItem[i].setImage(assetManager, textura, true);
                }

                slotquantidade[i].setText(String.valueOf(s.getQuantidade()));
            }
        }
    }



    private void centerCrosshair() {
        SimpleApplication sapp = (SimpleApplication) getApplication();
        int w = sapp.getCamera().getWidth();
        int h = sapp.getCamera().getHeight();
        float x = (w - crosshair.getLineWidth()) / 2f;
        float y = (h + crosshair.getLineHeight()) / 2f;
        crosshair.setLocalTranslation(x, y, 0);
    }

    private String getCaminhoTextura(byte id) {
        int unsignedId = Byte.toUnsignedInt(id);

        try {
            if (unsignedId < VoxelPaleteItens.ITEM_OFFSET) {
                var bloco = world.getVoxelWorld().getPalette().get(id);
                if (bloco instanceof jogo.voxel.TextureBlockType) {
                    String tex = ((jogo.voxel.TextureBlockType) bloco).getTextureName();
                    if (tex != null && !tex.isEmpty()) return tex;
                }
            }
            else {
                GameRegistry registry = world.getRegistry();
                if (registry != null) {
                    Item item = registry.getItemPalette().get(id);
                    if (item != null) {
                        String tex = item.getTextura();
                        if (tex != null && !tex.isEmpty()) return tex;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar textura para ID " + unsignedId);
        }

        return "Textures/quadrado.png";
    }

    @Override
    protected void cleanup(Application app) {
        if (crosshair != null) crosshair.removeFromParent();
    }

    @Override
    protected void onEnable() { }

    @Override
    protected void onDisable() { }

    public void setPlayer(Player player) {
        this.player = player;
    }

    private BitmapText criarTexto(String texto, float x, float y, ColorRGBA cor) {
        BitmapText bt = new BitmapText(font);
        bt.setText(texto);
        bt.setColor(cor);
        bt.setLocalTranslation(x, y, 0);
        guiNode.attachChild(bt);
        return bt;
    }

    private BitmapText criarBotao(String texto, float x, float y) {
        return criarTexto("[ " + texto + " ]", x, y, ColorRGBA.White);
    }

    private void remover(BitmapText t) {
        if (t != null) t.removeFromParent();
    }

    /**
     * Verifica se o rato está dentro do botão.
     */
    private boolean dentro(BitmapText bt, int mx, int my) {
        if (bt == null) return false;

        float x = bt.getLocalTranslation().x;
        float y = bt.getLocalTranslation().y;
        float largura = bt.getLineWidth();
        float altura = bt.getLineHeight();

        // JME: y cresce para cima, por isso (my <= y && my >= y-altura)
        return (mx >= x && mx <= x + largura &&
                my <= y && my >= y - altura);
    }

    public void showGameOver(boolean mostrar) {
        if (gameOverPic != null) {
            if (mostrar) {
                gameOverPic.setCullHint(Spatial.CullHint.Never); // Mostrar
            } else {
                gameOverPic.setCullHint(Spatial.CullHint.Always); // Esconder
            }
        }
    }

    public GameRegistry getRegistry() {
        return this.registry;
    }
}
