package org.cloudburstmc.blockstateupdater;

import org.cloudburstmc.blockstateupdater.util.tagupdater.CompoundTagUpdaterContext;

public class BlockStateUpdater_1_26_60 implements BlockStateUpdater {

    public static final BlockStateUpdater INSTANCE = new BlockStateUpdater_1_26_60();

    @Override
    public void registerUpdaters(CompoundTagUpdaterContext ctx) {
        ctx.addUpdater(1, 26, 60, false, false)
                .match("name", "minecraft:fire")
                .visit("states")
                .tryAdd("minecraft:connection_up", (byte) 0)
                .tryAdd("minecraft:connection_north", (byte) 0)
                .tryAdd("minecraft:connection_east", (byte) 0)
                .tryAdd("minecraft:connection_south", (byte) 0)
                .tryAdd("minecraft:connection_west", (byte) 0);

        ctx.addUpdater(1, 26, 60, false, false)
                .match("name", "minecraft:chorus_plant")
                .visit("states")
                .tryAdd("minecraft:connection_up", (byte) 0)
                .tryAdd("minecraft:connection_down", (byte) 0)
                .tryAdd("minecraft:connection_north", (byte) 0)
                .tryAdd("minecraft:connection_east", (byte) 0)
                .tryAdd("minecraft:connection_south", (byte) 0)
                .tryAdd("minecraft:connection_west", (byte) 0);

        ctx.addUpdater(1, 26, 60, false, false)
                .match("name", "minecraft:redstone_wire")
                .visit("states")
                .tryAdd("redstone_north", "none")
                .tryAdd("redstone_east", "none")
                .tryAdd("redstone_south", "none")
                .tryAdd("redstone_west", "none");
    }
}
