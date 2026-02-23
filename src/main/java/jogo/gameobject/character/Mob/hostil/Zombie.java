package jogo.gameobject.character.Mob.hostil;

import jogo.framework.math.Vec3;

public class Zombie extends HostilMob {

    public Zombie(Vec3 pos) {
        super("Zombie", 150, 0.3f, 5, pos, "Models/Zombie/Zombie.gltf");
    }

}
