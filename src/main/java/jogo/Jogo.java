package jogo;

import com.jme3.app.SimpleApplication;
import com.jme3.bullet.BulletAppState;
import com.jme3.bullet.PhysicsSpace;
import com.jme3.system.AppSettings;
import com.jme3.math.ColorRGBA;
import com.jme3.post.FilterPostProcessor;
import jogo.appstate.InputAppState;
import jogo.appstate.PlayerAppState;
import jogo.appstate.WorldAppState;
import jogo.appstate.HudAppState;
import jogo.appstate.RenderAppState;
import jogo.appstate.InteractionAppState;
import jogo.engine.GameRegistry;
import jogo.engine.RenderIndex;
import jogo.framework.math.Vec3;
import jogo.appstate.MobFactory;
import jogo.gameobject.item.ferramentas.*;
import jogo.gameobject.item.minerios.*;
import jogo.gameobject.character.Item;

/**
 * Main application entry.
 */
public class Jogo extends SimpleApplication {
    private GameRegistry registry;
    private MobFactory mobFactory;
    private BulletAppState bulletAppState;

    public static void main(String[] args) {
        Jogo app = new Jogo();
        app.setShowSettings(true); // show settings dialog
        AppSettings settings = new AppSettings(true);
        settings.setTitle("IscteCraft");
        settings.setWidth(1280);
        settings.setHeight(720);
        settings.setGammaCorrection(true); // enable sRGB gamma-correct rendering
        app.setSettings(settings);
        app.start();
    }


    @Override
    public void simpleInitApp() {
        // disable flyCam, we manage camera ourselves
        flyCam.setEnabled(false);
        inputManager.setCursorVisible(false);
        viewPort.setBackgroundColor(new ColorRGBA(0.6f, 0.75f, 1f, 1f)); // sky-like

        // Physics
        bulletAppState = new BulletAppState();
        stateManager.attach(bulletAppState);
        bulletAppState.setDebugEnabled(false); // toggle off later
        PhysicsSpace physicsSpace = bulletAppState.getPhysicsSpace();

        // AppStates (order matters a bit: input -> world -> render -> interaction -> player)
        InputAppState input = new InputAppState();
        stateManager.attach(input);

        WorldAppState world = new WorldAppState(rootNode, assetManager, physicsSpace, cam, input,new GameRegistry());
        stateManager.attach(world);

        // Engine registry and render layers
        registry = new GameRegistry();
        RenderIndex renderIndex = new RenderIndex();
        stateManager.attach(new RenderAppState(rootNode, assetManager, registry, renderIndex));
        stateManager.attach(new InteractionAppState(rootNode, cam, input, renderIndex, world));

        // Post-processing: SSAO for subtle contact shadows
        try {
            FilterPostProcessor fpp = new FilterPostProcessor(assetManager);
            Class<?> ssaoCls = Class.forName("com.jme3.post.ssao.SSAOFilter");
            Object ssao = ssaoCls.getConstructor(float.class, float.class, float.class, float.class)
                    .newInstance(2.1f, 0.6f, 0.5f, 0.02f); // radius, intensity, scale, bias
            // Add filter via reflection to avoid compile-time dependency
            java.lang.reflect.Method addFilter = FilterPostProcessor.class.getMethod("addFilter", Class.forName("com.jme3.post.Filter"));
            addFilter.invoke(fpp, ssao);
            viewPort.addProcessor(fpp);
        } catch (Exception e) {
            System.out.println("SSAO not available (effects module missing?): " + e.getMessage());
        }

        // HUD (just a crosshair for now)
        HudAppState hud = new HudAppState(guiNode, assetManager, world,registry);
        stateManager.attach(hud);
        input.setHud(hud);

        //
        PlayerAppState player = new PlayerAppState(rootNode, assetManager, cam, input, physicsSpace, world);
        stateManager.attach(player);

        stateManager.attach(new jogo.appstate.NpcAppState(registry, player, world));

        //
        mobFactory = new MobFactory(registry);
        mobFactory.setPlayer(player.getPlayer());
        mobFactory.spawnZombie(new Vec3(152, 39, 165));
        mobFactory.spawncao(new Vec3(153, 37, 166));
        mobFactory.spawnEsqueleto(new Vec3(150, 39, 170));
        mobFactory.spawnvillager(new Vec3(150, 39, 165));

/*
        // registrar ferramentas
        Item.registar((byte) 20, new PicaretaRedstone());
        Item.registar((byte) 21, new EspadaFerro());
        Item.registar((byte) 22, new PicaretaOuro());
        Item.registar((byte) 23, new PaEsmeralda());
        Item.registar((byte) 24, new EnxadaLapisLazuli());
        Item.registar((byte) 25, new MachadoLapisLazuli());
        Item.registar((byte) 26, new Tesoura());
        Item.registar((byte) 27, new Redstone());
        Item.registar((byte) 28, new Diamond());
        Item.registar((byte) 29, new Emerald());
        Item.registar((byte) 30, new Ferro());
        Item.registar((byte) 31, new Lapis());
        Item.registar((byte) 32, new Ouro());*/
    }


    @Override
    public void simpleUpdate(float tpf) {
    }

}
