package jogo.appstate;

import com.jme3.app.Application;
import com.jme3.app.state.BaseAppState;
import jogo.engine.GameRegistry;
import jogo.gameobject.GameObject;
import jogo.gameobject.character.Player;
import jogo.gameobject.character.Mob.Amigavel.Cao;
import jogo.gameobject.character.Mob.Amigavel.Villager;
import jogo.gameobject.character.Mob.hostil.WitherSkeleton;
import jogo.gameobject.character.Mob.hostil.Zombie;

public class NpcAppState extends BaseAppState {

    private final GameRegistry registry;
    private final PlayerAppState playerState;
    private final WorldAppState worldState;

    public NpcAppState(GameRegistry registry, PlayerAppState playerState, WorldAppState worldState) {
        this.registry = registry;
        this.playerState = playerState;
        this.worldState = worldState;
    }

    @Override
    protected void initialize(Application app) {}

    @Override
    protected void cleanup(Application app) {}

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void update(float tpf) {
        // Get necessary data
        Player player = playerState.getPlayer();

        // Loop through all objects in the registry
        for (GameObject obj : registry.getAll()) {
            // If we find a dog, run its AI logic
            if (obj instanceof Cao) {
                ((Cao) obj).updateAI(tpf, player, worldState.getVoxelWorld());
            }

            else if (obj instanceof Villager) {
                ((Villager) obj).updateAI(tpf, player, worldState.getVoxelWorld());
            }

            else if (obj instanceof WitherSkeleton) {
                ((WitherSkeleton) obj).updateAI(tpf, player, worldState.getVoxelWorld());
            }

            else if (obj instanceof Zombie) {
                ((Zombie) obj).updateAI(tpf, player, worldState.getVoxelWorld());
            }
        }
    }
}