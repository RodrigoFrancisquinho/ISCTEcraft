package jogo.appstate;

import jogo.engine.GameRegistry;
import jogo.framework.math.Vec3;
import jogo.gameobject.character.Player;
import jogo.gameobject.character.Mob.Amigavel.Cao;
import jogo.gameobject.character.Mob.Amigavel.Villager;
import jogo.gameobject.character.Mob.hostil.WitherSkeleton;
import jogo.gameobject.character.Mob.hostil.Zombie;

public class MobFactory {

    private final GameRegistry registry;
    private Player playerRef;

    public MobFactory(GameRegistry registry) {
        this.registry = registry;
    }

    public void setPlayer(Player player) {
        this.playerRef = player;
    }

    public Cao spawncao(Vec3 pos) {
        Cao z = new Cao(pos);

        registry.add(z);

        return z;
    }

    public Zombie spawnZombie(Vec3 pos) {
        Zombie z = new Zombie(pos);
        registry.add(z);

        return z;
    }

    public WitherSkeleton spawnEsqueleto(Vec3 pos) {
        WitherSkeleton z = new WitherSkeleton(pos);
        registry.add(z);

        return z;
    }

    public Villager spawnvillager(Vec3 pos) {
        Villager z = new Villager(pos);
        registry.add(z);

        return z;
    }


}
