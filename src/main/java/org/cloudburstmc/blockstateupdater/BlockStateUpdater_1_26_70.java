package org.cloudburstmc.blockstateupdater;

import org.cloudburstmc.blockstateupdater.util.tagupdater.CompoundTagUpdaterContext;

public class BlockStateUpdater_1_26_70 implements BlockStateUpdater {

    public static final BlockStateUpdater INSTANCE = new BlockStateUpdater_1_26_70();

    @Override
    public void registerUpdaters(CompoundTagUpdaterContext ctx) {
        ctx.addUpdater(1, 26, 70, false, false)
                .match("name", "minecraft:powered_repeater")
                .visit("states")
                .tryAdd("locked", (byte) 0);

        ctx.addUpdater(1, 26, 70, false, false)
                .match("name", "minecraft:unpowered_repeater")
                .visit("states")
                .tryAdd("locked", (byte) 0);

        ctx.addUpdater(1, 26, 70, false, false)
                .match("name", "minecraft:scaffolding")
                .visit("states")
                .tryAdd("bottom", (byte) 0);
    }
}
