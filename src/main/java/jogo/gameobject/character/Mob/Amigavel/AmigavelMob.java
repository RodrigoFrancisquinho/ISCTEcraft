package jogo.gameobject.character.Mob.Amigavel;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Mob.Mob;

public abstract class AmigavelMob extends Mob {
    public AmigavelMob(String name, int vida, float speed, Vec3 pos, String modelPath) {
        super(name, vida, speed, pos, modelPath);
    }

}

