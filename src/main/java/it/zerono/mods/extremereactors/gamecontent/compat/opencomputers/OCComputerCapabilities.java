package it.zerono.mods.extremereactors.gamecontent.compat.opencomputers;

import it.zerono.mods.extremereactors.gamecontent.Content;
import li.cil.oc.api.network.Environment;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

/** Matches the block capability queried by OC cables and network discovery. */
public final class OCComputerCapabilities {

    private OCComputerCapabilities() {
    }

    public static void register(RegisterCapabilitiesEvent event) {
        BlockCapability<Environment, Direction> capability = BlockCapability.createSided(
                ResourceLocation.fromNamespaceAndPath("opencomputers", "environment"), Environment.class);

        event.registerBlockEntity(capability, Content.TileEntityTypes.REACTOR_COMPUTERPORT.get(),
                (port, side) -> port instanceof Environment environment ? environment : null);
        event.registerBlockEntity(capability, Content.TileEntityTypes.TURBINE_COMPUTERPORT.get(),
                (port, side) -> port instanceof Environment environment ? environment : null);
        event.registerBlockEntity(capability, Content.TileEntityTypes.ENERGIZER_COMPUTERPORT.get(),
                (port, side) -> port instanceof Environment environment ? environment : null);
    }
}
