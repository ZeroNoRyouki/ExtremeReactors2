package it.zerono.mods.extremereactors.gamecontent.compat.opencomputers;

import it.zerono.mods.extremereactors.gamecontent.multiblock.reactor.part.ReactorComputerPortEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;

/** Direct OC network implementation of the reactor computer port. */
public final class OCReactorComputerPortEntity extends ReactorComputerPortEntity implements OCComputerPort {

    private final OCComputerPortSupport oc;

    public OCReactorComputerPortEntity(BlockPos position, BlockState state) {
        super(position, state);
        this.oc = new OCComputerPortSupport(this, this, getPeripheral(), "br_reactor");
    }

    @Override
    public OCComputerPortSupport ocSupport() {
        return oc;
    }

    @Override
    public void onLoad() {
        super.onLoad();
        oc.onLoad();
    }

    @Override
    public void onChunkUnloaded() {
        oc.remove();
        super.onChunkUnloaded();
    }

    @Override
    public void setRemoved() {
        oc.remove();
        super.setRemoved();
    }

    @Override
    public void loadAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.loadAdditional(data, registries);
        oc.load(data, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        oc.save(data, registries);
    }
}
