package org.example.muc.moregate.sgjourney.dhd.cameleon;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;
import net.povstalec.sgjourney.common.block_entities.dhd.AbstractDHDEntity;
import net.povstalec.sgjourney.common.sgjourney.dhd.SGJourneyBlockEntityDHD;
import org.example.muc.moregate.blockEntity.CameleonDHDBlockEntity;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class CameleonBlockEntityDHD extends CameleonDHD implements SGJourneyBlockEntityDHD<CameleonDHDBlockEntity> {
    protected final CameleonDHDBlockEntity dhd;

    public CameleonBlockEntityDHD(CameleonDHDBlockEntity dhd)
    {
        this.dhd = dhd;
        loadFromBlockEntity(dhd);
    }

    @Override
    public @Nullable MinecraftServer getServer() {
        return dhd.getLevel().getServer();
    }

    @Override
    public @Nullable ResourceKey<Level> getDimension() {
        return dhd.getLevel().dimension();
    }

    @Override
    public BlockPos getBlockPos() {
        return dhd.getBlockPos();
    }

    @Override
    public @Nullable CameleonDHDBlockEntity getDHDBlockEntity() {
        return dhd;
    }

    @Override
    public void updateFromBlockEntity(CameleonDHDBlockEntity cameleonDHDBlockEntity) {}
}
