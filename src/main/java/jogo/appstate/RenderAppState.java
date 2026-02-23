package jogo.appstate;

import com.jme3.app.Application;
import com.jme3.app.state.BaseAppState;
import com.jme3.asset.AssetManager;
import com.jme3.math.Vector3f;
import com.jme3.scene.Node;
import com.jme3.scene.Spatial;
import jogo.engine.GameRegistry;
import jogo.engine.RenderIndex;
import jogo.framework.math.Vec3;
import jogo.gameobject.GameObject;
import jogo.gameobject.character.Mob.Amigavel.Cao;
import jogo.gameobject.character.Mob.hostil.WitherSkeleton;
import jogo.gameobject.character.Mob.hostil.Zombie;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import jogo.gameobject.character.Mob.Mob;

public class RenderAppState extends BaseAppState {

    private final Node rootNode;
    private final AssetManager assetManager;
    private final GameRegistry registry;
    private final RenderIndex renderIndex;

    private Node gameNode;
    private final Map<GameObject, Spatial> instances = new HashMap<>();

    //
    public RenderAppState(Node rootNode, AssetManager assetManager, GameRegistry registry, RenderIndex renderIndex) {
        this.rootNode = rootNode;
        this.assetManager = assetManager;
        this.registry = registry;
        this.renderIndex = renderIndex;
    }

    @Override
    protected void initialize(Application app) {
        gameNode = new Node("GameObjects");
        rootNode.attachChild(gameNode);
    }

    @Override
    public void update(float tpf) {
        // Ensure each registered object has a spatial and sync position
        var current = registry.getAll();
        Set<GameObject> alive = new HashSet<>(current);

        for (GameObject obj : current) {
            Spatial s = instances.get(obj);
            if (s == null) {
                s = createSpatialFor(obj);
                if (s != null) {
                    gameNode.attachChild(s);
                    instances.put(obj, s);
                    renderIndex.register(s, obj);
                }
            }
            if (s != null) {
                Vec3 p = obj.getPosition();
                s.setLocalTranslation(new Vector3f(p.x, p.y, p.z));
            }
        }

        // Cleanup: remove spatials for objects no longer in registry
        var it = instances.entrySet().iterator();
        while (it.hasNext()) {
            var e = it.next();
            if (!alive.contains(e.getKey())) {
                Spatial s = e.getValue();
                renderIndex.unregister(s);
                if (s.getParent() != null) s.removeFromParent();
                it.remove();
            }
        }
    }

    private Spatial createSpatialFor(GameObject obj) {
         if (obj instanceof Mob mob) {
            String modelPath = mob.getModels();

            if (modelPath == null || modelPath.isEmpty()) {
                System.out.println("Mob sem modelo definido: " + mob.getName());
                return null;
            }
            try {
                Spatial model = assetManager.loadModel(modelPath);
                if(obj instanceof Cao cao){
                    model.setLocalScale(0.075f);}

                else if(obj instanceof Zombie zombie || obj instanceof WitherSkeleton){
                    model.setLocalScale(5f);
                }
                else{
                    model.setLocalScale(1f);
                }

                return model;

            } catch (Exception e) {
                System.err.println("Erro ao carregar modelo do Mob: " + modelPath);
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    @Override
    protected void cleanup(Application app) {
        if (gameNode != null) {
            gameNode.removeFromParent();
            gameNode = null;
        }
        instances.clear();
    }

    @Override
    protected void onEnable() { }

    @Override
    protected void onDisable() { }
}
