package com.shark.battleroyale;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

public class LobbyBuilder {

    private static final int WIDTH  = 21;
    private static final int LENGTH = 41;
    private static final int HEIGHT = 9;

    private final World world;

    public LobbyBuilder(World world) {
        this.world = world;
    }

    public void build() {
        Location base = world.getSpawnLocation();

        for (int x = -WIDTH / 2; x <= WIDTH / 2; x++) {
            for (int z = 0; z < LENGTH; z++) {
                for (int y = 0; y <= HEIGHT; y++) {
                    Block b = base.clone().add(x, y, z).getBlock();

                    if (y == 0) {
                        b.setType((x + z) % 3 == 0
                                ? Material.GRAY_CONCRETE
                                : Material.COBBLESTONE);
                    } else if (y == HEIGHT) {
                        b.setType(Material.STONE_BRICKS);
                    } else if (x == -WIDTH / 2 || x == WIDTH / 2) {
                        b.setType(Material.DEEPSLATE_TILES);
                    } else if (z == 0 || z == LENGTH - 1) {
                        b.setType(Material.STONE_BRICKS);
                    } else {
                        b.setType(Material.AIR);
                    }
                }
            }
        }

        for (int x = -3; x <= 3; x++)
            for (int z = LENGTH / 2 - 3; z <= LENGTH / 2 + 3; z++)
                base.clone().add(x, 0, z).getBlock().setType(Material.POLISHED_ANDESITE);

        for (int z = 5; z < LENGTH; z += 8) {
            for (int side : new int[]{-WIDTH / 2 + 1, WIDTH / 2 - 1})
                for (int y = 1; y < HEIGHT; y++)
                    base.clone().add(side, y, z).getBlock().setType(Material.IRON_BLOCK);

            base.clone().add(0, HEIGHT - 1, z).getBlock().setType(Material.SEA_LANTERN);
        }

        for (int z = 4; z < LENGTH; z += 7) {
            for (int side : new int[]{-5, 5}) {
                for (int y = 1; y <= 2; y++)
                    base.clone().add(side, y, z).getBlock().setType(Material.IRON_BARS);
            }
        }

        int[][] crates = {{-6, 6}, {6, 10}, {-7, 18}, {7, 22}, {-6, 30}, {6, 34}};
        for (int[] c : crates) {
            base.clone().add(c[0], 1, c[1]).getBlock().setType(Material.CHEST);
            base.clone().add(c[0], 2, c[1]).getBlock().setType(Material.BARREL);
        }

        for (int z = 12; z <= 28; z += 8) {
            for (int side : new int[]{-WIDTH / 2 + 2, WIDTH / 2 - 2})
                base.clone().add(side, 3, z).getBlock().setType(Material.RED_BANNER);
        }

        for (int z = 8; z < LENGTH; z += 12) {
            base.clone().add(-WIDTH / 2 + 1, 5, z).getBlock().setType(Material.REDSTONE_LAMP);
            base.clone().add(WIDTH / 2 - 1, 5, z).getBlock().setType(Material.REDSTONE_LAMP);
        }

        for (int x = -3; x <= 3; x++)
            for (int y = 3; y <= 5; y++)
                base.clone().add(x, y, LENGTH - 2).getBlock().setType(Material.BLACK_CONCRETE);
    }
}
