package jogo.gameobject.character.Mob.Amigavel;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Player;
import jogo.voxel.VoxelWorld;

public class Villager extends AmigavelMob {
    public Villager(Vec3 pos) {
        super("Villager", 100, 1.5f, pos,"Models/villager/villager.gltf");
    }

    public void updateAI(float tpf, Player player, VoxelWorld world) {
        if (world != null) {
            int gridX = (int) Math.floor(this.position.x);
            int gridZ = (int) Math.floor(this.position.z);

            // Get height of solid block + 1.0f (so dog stands on top)
            int groundY = world.getTopSolidY(gridX, gridZ);
            if (groundY < 0) groundY = 0;

            // Smoothly interpolate Y for a "hop" effect or just snap to it
            // For simplicity, we just snap to the top of the block + small offset
            this.position.y = groundY + 1.5f;
        }
    }
}