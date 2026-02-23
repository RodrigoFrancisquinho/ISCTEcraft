package jogo.gameobject.character.Mob.hostil;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Player;
import jogo.voxel.VoxelWorld;

public class WitherSkeleton extends HostilMob {

    public WitherSkeleton(Vec3 pos) {
        super("wither", 200, 0.4f, 15, pos, "Models/wither/wither.gltf");
    }
}
