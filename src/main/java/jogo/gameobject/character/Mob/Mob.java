package jogo.gameobject.character.Mob;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Character;
import jogo.gameobject.character.Player;
import jogo.voxel.VoxelWorld;

public abstract class Mob extends Character {

    protected Vec3 walkDirection = new Vec3(0,0,0);
    protected float speed;
    protected boolean jumping;

    protected String modelPath;

    public Mob(String name, int vida, float speed, Vec3 pos, String modelPath) {
        super(name, vida);
        this.speed = speed;
        this.setPosition(pos);
        this.modelPath = modelPath;
    }

    public String getModels() {
        return modelPath;
    }

    public void updateAI(float tpf, Player player, VoxelWorld world) {
    }
}
