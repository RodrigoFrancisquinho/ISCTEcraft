package jogo.appstate;

import com.jme3.app.Application;
import com.jme3.app.state.BaseAppState;
import com.jme3.asset.AssetManager;
import com.jme3.bullet.PhysicsSpace;
import com.jme3.bullet.control.RigidBodyControl;
import com.jme3.light.AmbientLight;
import com.jme3.light.DirectionalLight;
import com.jme3.math.ColorRGBA;
import com.jme3.math.Vector3f;
import com.jme3.renderer.Camera;
import com.jme3.scene.Node;
import jogo.engine.GameRegistry;
import jogo.gameobject.GameObject;
import jogo.gameobject.character.Item;
import jogo.gameobject.character.Player;
import jogo.gameobject.item.DropdItem;
import jogo.gameobject.item.FerramentaMine;
import jogo.gameobject.item.inventario.Inventario;
import jogo.gameobject.item.inventario.Receita;
import jogo.gameobject.item.inventario.Slot;
import jogo.gameobject.item.inventario.receitas.*;
import jogo.util.Hit;
import jogo.voxel.*;

import java.util.Random;


public class WorldAppState extends BaseAppState {


    private float blockDamage = 0f;
    private VoxelWorld.Vector3i targetBlock = null;
    private float blockDurability = 0;
    private GameRegistry gameRegistry;
    private Player player;
    private Receita[] listaReceitas;

    public void setGameRegistry(GameRegistry registry) {
        this.gameRegistry = registry;
    }
    public GameRegistry getRegistry() {
        return gameRegistry;
    }
    public void setPlayer(Player player) {
        this.player = player;
    }


    private final Node rootNode;
    private final AssetManager assetManager;
    private final PhysicsSpace physicsSpace;
    private final Camera cam;
    private final InputAppState input;
    private PlayerAppState playerAppState;

    // world root for easy cleanup
    private Node worldNode;
    private VoxelWorld voxelWorld;
    private com.jme3.math.Vector3f spawnPosition;

    public WorldAppState(Node rootNode, AssetManager assetManager, PhysicsSpace physicsSpace, Camera cam, InputAppState input, GameRegistry gameRegistry) {
        this.rootNode = rootNode;
        this.assetManager = assetManager;
        this.physicsSpace = physicsSpace;
        this.cam = cam;
        this.input = input;
        this.gameRegistry = gameRegistry;
    }

    public void registerPlayerAppState(PlayerAppState playerAppState) {
        this.playerAppState = playerAppState;
    }

    @Override
    protected void initialize(Application app) {
        listaReceitas = new Receita[4];
        listaReceitas[0] = new ReceitaEspadaferro();      // Tecla V (receita1)
        listaReceitas[1] = new ReceitaPaesmeralda();      // Tecla B (receita2)
        listaReceitas[2] = new ReceitaPicaretaOuro();     // Tecla N (receita3)
        listaReceitas[3] = new ReceitaPicaretaRedstone();

        worldNode = new Node("World");
        rootNode.attachChild(worldNode);

        // Lighting
        AmbientLight ambient = new AmbientLight();
        ambient.setColor(ColorRGBA.White.mult(0.20f)); // slightly increased ambient
        worldNode.addLight(ambient);

        DirectionalLight sun = new DirectionalLight();
        sun.setDirection(new Vector3f(-0.35f, -1.3f, -0.25f).normalizeLocal()); // more top-down to reduce harsh contrast
        sun.setColor(ColorRGBA.White.mult(0.85f)); // slightly dimmer sun
        worldNode.addLight(sun);

        // Voxel world 16x16x16 (reduced size for simplicity)
        voxelWorld = new VoxelWorld(assetManager, 320, 45, 320);
        voxelWorld.generateLayers();
        voxelWorld.buildMeshes();
        voxelWorld.clearAllDirtyFlags();
        worldNode.attachChild(voxelWorld.getNode());
        voxelWorld.buildPhysics(physicsSpace);

        // compute recommended spawn
        spawnPosition = voxelWorld.getRecommendedSpawn();
    }

    public com.jme3.math.Vector3f getRecommendedSpawnPosition() {
        return spawnPosition != null ? spawnPosition.clone() : new com.jme3.math.Vector3f(25.5f, 12f, 25.5f);
    }

    public VoxelWorld getVoxelWorld() {
        return voxelWorld;
    }


    @Override
    public void update(float tpf) {
        //
        if (input != null && input.consumeDropRequest()) {

            if (playerAppState == null) return;
            Player player = playerAppState.getPlayer();
            Inventario inv = player.getinventario();

            int slotIndex = player.getSlotSelecionado();
            Slot slotAtual = inv.getSlots()[slotIndex];

            if (!slotAtual.vazio()) {

                byte idDoBloco = slotAtual.getVoxelID();

                slotAtual.remover(1); //

                GameObject itemNoMundo = new DropdItem(idDoBloco);

                Vector3f spawnPos = cam.getLocation().add(cam.getDirection().mult(2.0f));
                itemNoMundo.setPosition(spawnPos.x, spawnPos.y, spawnPos.z);

                gameRegistry.add(itemNoMundo);
                System.out.println("Dropaste o item ID: " + idDoBloco);
            }
        }

        //break
        boolean breaking = input != null && input.isMouseCaptured() && input.isBreakDown();

        var player = playerAppState != null ? playerAppState.getPlayer() : null;

        if (breaking && player != null) {
            var pick = voxelWorld.pickFirstSolid(cam, 6f);

            if (pick.isPresent()) {
                Hit hit = pick.get();
                VoxelWorld.Vector3i cell = hit.cell;
                byte voxelID = voxelWorld.getBlock(cell.x, cell.y, cell.z);
                VoxelBlockType blockType = voxelWorld.getPalette().get(voxelID);
                float miningPower = 1.0f;
                FerramentaMine ferramentaUsada = null;
                byte itemIDNaMao = -1;

                Inventario inv = player.getinventario();
                if (inv != null) {
                    int slotIdx = player.getSlotSelecionado();

                    if (inv.getSlots()[slotIdx] != null) {
                        itemIDNaMao = inv.getSlots()[slotIdx].getVoxelID();

                        Item item = gameRegistry.getItemPalette().get(itemIDNaMao);
                        if (item != null) {
                            if (item instanceof FerramentaMine) {
                                ferramentaUsada = (FerramentaMine) item;
                                miningPower = ferramentaUsada.getEficienciaContra(voxelID);
                            }
                        }
                    }
                }

                //
                if (blockType instanceof TextureBlockType texturedBlock) {

                    if (targetBlock == null || !targetBlock.equals(cell)) {
                        targetBlock = cell;
                        blockDurability = texturedBlock.getDurabilidade();
                    }

                    float damagePerFrame = miningPower * tpf;

                    blockDamage += damagePerFrame;

                    if (blockDamage >= blockDurability) {

                        if (voxelWorld.breakAt(cell.x, cell.y, cell.z, player)) {
                            targetBlock = null;
                            blockDamage = 0f;
                            voxelWorld.rebuildDirtyChunks(physicsSpace);
                            playerAppState.refreshPhysics();

                            if (ferramentaUsada != null) {
                                ferramentaUsada.gastarDurabilidade();

                                if (ferramentaUsada.estaQuebrada()) {
                                    player.getinventario().removerItem(itemIDNaMao, 1);
                                }
                            }

                            if (voxelID==VoxelPalette.CURABLOCO){
                                player.setHealth(player.getHealth()+10);

                            }

                            if (voxelID == VoxelPalette.LUCKBLOCK) {

                                byte[] premios = {1,2,3,4,5,6,7,7,8,9,10,11,12,13,14,15,16,17,18,100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 112};

                                Random random = new java.util.Random();
                                int index = random.nextInt(premios.length);
                                byte premioSorteado = premios[index];

                                player.adicionarItem(premioSorteado, 1);
                            }

                            if(voxelID == VoxelPalette.CHEATBLOCK){
                                byte[] cheat = {100, 101, 102, 103, 104, 105, 106,};
                                for (int i = 0; i < cheat.length; i++) {
                                    player.adicionarItem(cheat[i],1);
                                }
                            }
                        }
                    }
                } else {
                    targetBlock = null;
                    blockDamage = 0f;
                }
            } else {
                targetBlock = null;
                blockDamage = 0f;
            }

        } else {
            targetBlock = null;
            blockDamage = 0f;
        }

        // conexao entre as receitas, o input e o sistema de crafting
        if (input != null && input.consumeToggleShadingRequested()) {
            voxelWorld.toggleRenderDebug();
        }

        int receitaIndex = input.consumecraftingRequest();

        if (receitaIndex != -1) {
            // Verifica se o jogador existe
            if (playerAppState != null && playerAppState.getPlayer() != null) {
                Receita receitaEscolhida = listaReceitas[receitaIndex];

                // Tenta criar o item usando o inventário do jogador
                SistemaCrafting.tentarCraftar(playerAppState.getPlayer().getinventario(), receitaEscolhida);
            }
        }

        //colocar bloco
        boolean colocar = input != null && input.isMouseCaptured() && input.colocarblocoRequested();

        if (colocar && player != null) {
            var pick = voxelWorld.pickFirstSolid(cam, 6f);

            if (pick.isPresent()) {
                Hit hit = pick.get();
                VoxelWorld.Vector3i cell = hit.cell;

                int nx = (int) Math.signum(hit.normal.x);
                int ny = (int) Math.signum(hit.normal.y);
                int nz = (int) Math.signum(hit.normal.z);
                if (nx == 0 && ny == 0 && nz == 0) {

                    Vector3f d = cam.getDirection().normalize();
                    nx = (int) Math.signum(d.x);
                    ny = (int) Math.signum(d.y);
                    nz = (int) Math.signum(d.z);
                }

                int px = cell.x + nx;
                int py = cell.y + ny;
                int pz = cell.z + nz;

                if (px < 0 || py < 0 || pz < 0) return;

                if (voxelWorld.getBlock(px, py, pz) != VoxelPalette.AIR_ID) {
                    return;
                }

                Inventario inv = player.getinventario();
                int slot = player.getSlotSelecionado();

                byte blockID = inv.getItemId(slot);
                int quantidade = inv.getItemCount(slot);

                if (blockID == (byte) -1 || quantidade <= 0) {
                    return;
                }
                if (blockID <20) {
                    boolean colocado = voxelWorld.colocarBloco(px, py, pz, blockID);
                    if (colocado) {
                        inv.removeFromSlot(slot, 1);
                        voxelWorld.rebuildDirtyChunks(physicsSpace);
                        if (playerAppState != null) playerAppState.refreshPhysics();
                    }
                }
            }
        }

        // faz a ligacao entre a classe save game e o input
        if (input != null && input.consumeSavegameRequested()) {
            // Usamos voxelWorld e os novos métodos que vamos criar abaixo
            SaveGame.save(player, voxelWorld.getSeed(), voxelWorld.getModifiedBlocks());
        }

        // faz a ligacao entre a classe load game e o input
        if (input != null && input.consumeLoadgameRequested()) {
            // Carrega os dados e aplica as mudanças ao voxelWorld
            LoadGame.load(player, voxelWorld);

            // Atualiza o visual e a física após carregar
            voxelWorld.rebuildDirtyChunks(physicsSpace);
            if (playerAppState != null) playerAppState.refreshPhysics();
        }
    }

        @Override
    protected void cleanup(Application app) {
        if (worldNode != null) {
            worldNode.depthFirstTraversal(spatial -> {
                RigidBodyControl rbc = spatial.getControl(RigidBodyControl.class);
                if (rbc != null) {
                    physicsSpace.remove(rbc);
                    spatial.removeControl(rbc);
                }
            });
            worldNode.removeFromParent();
            worldNode = null;
        }
    }



    @Override
    protected void onEnable() { }

    @Override
    protected void onDisable() { }
}
