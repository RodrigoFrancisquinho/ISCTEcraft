O **IscteCraft** é um motor de jogo 3D ao estilo *Voxel* (inspirado em Minecraft), desenvolvido do zero em **Java**. O projeto foi criado no âmbito da unidade curricular de Programação Orientada a Objetos (POO) no **ISCTE-Sintra**, focando-se na aplicação de conceitos avançados de arquitetura de software e sistemas de jogo.

---

## Funcionalidades Principais

* **Mundo Infinito/Voxel:** Geração de terreno baseada em chunks utilizando o algoritmo *FastNoiseLite* para relevo realista.
* **Sistema de Inventário e Crafting:** Sistema completo de gestão de itens, slots e receitas de crafting (ex: criação de ferramentas de diamante, ferro e esmeralda).
* **Inteligência Artificial (NPCs & Mobs):** Mobs com diferentes comportamentos, incluindo:
    * **Hostis:** Zombies e Wither Skeletons que perseguem o jogador e atacam o player.
    * **Amigáveis:** Cães (seguem o jogador) e Villagers.
* **Mecânicas de RPG:** Sistema de vida (HP), blocos de cura e blocos especiais (Magma, Bedrock, LuckBlocks).
* **Persistência de Dados:** Funcionalidade de Save/Load para guardar o progresso do mundo e o estado do jogador.

## Tecnologias Utilizadas

* **Linguagem:** Java
* **Motor Gráfico:** [jMonkeyEngine](https://jmonkeyengine.org/) (jME3)
* **Gestão de Dependências:** Gradle
* **Matemática e Ruído:** FastNoiseLite para geração de terreno procedural.
* **Formatos de Modelos:** GLTF/GLB para assets 3D.
