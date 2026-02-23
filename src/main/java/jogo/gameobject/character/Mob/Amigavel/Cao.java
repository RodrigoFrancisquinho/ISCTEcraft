package jogo.gameobject.character.Mob.Amigavel;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Player;
import jogo.voxel.VoxelWorld;

public class Cao extends AmigavelMob {
    private float stopDistance;


    public Cao(Vec3 pos) {
        super("cao", 50, 6f, pos,"Models/cao/cao.glb");
        this.stopDistance = 2.0f;
    }
    @Override
    public void updateAI(float tpf, Player player, VoxelWorld world) {
        if (player == null) return;

        // 1. Calculate distance to player
        float dx = player.getPosition().x - this.position.x;
        float dz = player.getPosition().z - this.position.z;
        float dist = (float) Math.sqrt(dx * dx + dz * dz);

        // 2. Move towards player if too far
        if (dist > stopDistance) {
            // Normalize direction and scale by speed * time
            float moveX = (dx / dist) * speed * tpf;
            float moveZ = (dz / dist) * speed * tpf;

            this.position.x += moveX;
            this.position.z += moveZ;
        }

        // 3. Simple Gravity / Ground snapping
        // Find the ground height at the dog's new position so it doesn't float or sink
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
