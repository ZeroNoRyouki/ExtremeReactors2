package it.zerono.mods.extremereactors.gamecontent.compat.opencomputers;

import it.zerono.mods.zerocore.lib.compat.computer.ComputerPeripheral;
import li.cil.oc.api.Network;
import li.cil.oc.api.UnrecoverablePersistanceException;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.network.Node;
import li.cil.oc.api.network.Visibility;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Bridges the existing ZeroCore method collection to an OC component. */
public final class OCComputerPortSupport {

    private static final String NODE_TAG = "opencomputersNode";

    public OCComputerPortSupport(BlockEntity port, OCComputerPort environment,
                                 ComputerPeripheral<?> peripheral, String componentName) {
        this.port = port;
        this.peripheral = peripheral;
        var builder = Network.newNode(environment, Visibility.Network);
        this.node = builder == null ? null : builder.withComponent(componentName, Visibility.Network).create();

        List<String> names = new ArrayList<>();
        names.add("help");
        names.add("isMethodAvailable");
        peripheral.populateMethods(method -> names.add(method.getName()));
        this.methods = names.toArray(String[]::new);
    }

    public Node node() {
        return node;
    }

    public String[] methods() {
        return methods.clone();
    }

    public Object[] invoke(String method, Arguments args) {
        Object[] values = new Object[args.count()];
        for (int i = 0; i < values.length; i++) {
            Object value = args.checkAny(i);
            values[i] = value instanceof byte[] bytes ? new String(bytes, StandardCharsets.UTF_8) : value;
        }
        return peripheral.invoke(method, values);
    }

    public void onLoad() {
        if (node != null && port.getLevel() != null && !port.getLevel().isClientSide) {
            Network.joinOrCreateNetwork(port);
        }
    }

    public void remove() {
        if (node != null) {
            node.remove();
        }
    }

    public void load(CompoundTag data, HolderLookup.Provider registries) {
        if (node != null && data.contains(NODE_TAG)) {
            try {
                node.loadData(data.getCompound(NODE_TAG), registries);
            } catch (UnrecoverablePersistanceException ignored) {
                // An invalid address is replaced when the node joins a network.
            }
        }
    }

    public void save(CompoundTag data, HolderLookup.Provider registries) {
        if (node != null) {
            CompoundTag nodeData = new CompoundTag();
            node.saveData(nodeData, registries);
            data.put(NODE_TAG, nodeData);
        }
    }

    private final BlockEntity port;
    private final ComputerPeripheral<?> peripheral;
    private final Node node;
    private final String[] methods;
}
