package jogo.gameobject.character.Mob.hostil;

import jogo.framework.math.Vec3;
import jogo.gameobject.character.Mob.Mob;
import jogo.gameobject.character.Player;
import jogo.voxel.VoxelWorld;

public abstract class HostilMob extends Mob {
    protected int damage;
    private float attackRange = 1.5f;     // Distância para parar e atacar
    private float attackCooldown = 1.5f;  // Tempo entre ataques (segundos)
    private float currentCooldown = 0f;

    public HostilMob(String name, int vida, float speed, int damage, Vec3 pos, String modelPath) {
        super(name, vida, speed, pos, modelPath);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    @Override
    public void updateAI(float tpf, Player player, VoxelWorld world) {
        if (player == null) return;

        // 1. Calcular Distância ao Jogador
        float dx = player.getPosition().x - this.position.x;
        float dz = player.getPosition().z - this.position.z;
        // Distância euclidiana simples (Pitágoras)
        float dist = (float) Math.sqrt(dx * dx + dz * dz);

        // Recuperar velocidade e dano (ajusta conforme a tua classe HostilMob)
        float moveSpeed = this.speed * dist;
        int danoAtaque = this.damage;

        // 2. Comportamento: Perseguir ou Atacar
        if (dist > attackRange) {
            // Move-se na direção do jogador
            float moveX = (dx / dist) * moveSpeed * tpf;
            float moveZ = (dz / dist) * moveSpeed * tpf;

            this.position.x += moveX;
            this.position.z += moveZ;
        } else {

            if (currentCooldown <= 0) {
                System.out.println("Zombie atacou o jogador! Dano: " + danoAtaque);
                player.levarDano(danoAtaque);

                // Reiniciar o cooldown
                currentCooldown = attackCooldown;
            }
        }

        // 3. Atualizar Cooldown
        if (currentCooldown > 0) {
            currentCooldown -= tpf;
        }

        // 4. Gravidade / Ajuste ao Terreno (Igual ao Cão)
        if (world != null) {
            int gridX = (int) Math.floor(this.position.x);
            int gridZ = (int) Math.floor(this.position.z);

            // Encontra o chão (topo do bloco sólido)
            int groundY = world.getTopSolidY(gridX, gridZ);
            if (groundY < 0) groundY = 0;

            // Coloca o mob em cima do bloco (+1.5f para ajustar o modelo)
            this.position.y = groundY + 1.5f;
        }
    }


}
