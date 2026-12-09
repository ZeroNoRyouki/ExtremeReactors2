package it.zerono.mods.extremereactors.gamecontent.compat.opencomputers;

import it.zerono.mods.extremereactors.gamecontent.multiblock.energizer.part.EnergizerComputerPortEntity;
import it.zerono.mods.extremereactors.gamecontent.multiblock.reactor.part.ReactorComputerPortEntity;
import it.zerono.mods.extremereactors.gamecontent.multiblock.turbine.part.TurbineComputerPortEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;


/** Selects the OC-backed port only when OpenComputers is installed. */
public final class OCComputerPorts {

    private OCComputerPorts() {
    }

    public static ReactorComputerPortEntity reactor(BlockPos position, BlockState state) {
        return ModList.get().isLoaded("opencomputers")
                ? create("OCReactorComputerPortEntity", ReactorComputerPortEntity.class, position, state)
                : new ReactorComputerPortEntity(position, state);
    }

    public static TurbineComputerPortEntity turbine(BlockPos position, BlockState state) {
        return ModList.get().isLoaded("opencomputers")
                ? create("OCTurbineComputerPortEntity", TurbineComputerPortEntity.class, position, state)
                : new TurbineComputerPortEntity(position, state);
    }

    public static EnergizerComputerPortEntity energizer(BlockPos position, BlockState state) {
        return ModList.get().isLoaded("opencomputers")
                ? create("OCEnergizerComputerPortEntity", EnergizerComputerPortEntity.class, position, state)
                : new EnergizerComputerPortEntity(position, state);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        if (ModList.get().isLoaded("opencomputers")) {
            try {
                Class.forName(OCComputerPorts.class.getPackageName() + ".OCComputerCapabilities")
                        .getMethod("register", RegisterCapabilitiesEvent.class).invoke(null, event);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("Failed to register OpenComputers port capabilities", e);
            }
        }
    }

    private static <T> T create(String className, Class<T> portType, BlockPos position, BlockState state) {
        try {
            return portType.cast(Class.forName(OCComputerPorts.class.getPackageName() + "." + className)
                    .getConstructor(BlockPos.class, BlockState.class).newInstance(position, state));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to create OpenComputers port " + className, e);
        }
    }
}
