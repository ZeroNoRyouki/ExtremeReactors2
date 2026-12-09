package it.zerono.mods.extremereactors.gamecontent.compat.opencomputers;

import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.network.ManagedPeripheral;
import li.cil.oc.api.network.Message;
import li.cil.oc.api.network.Node;

/** A computer port whose block entity is directly visible on the OC network. */
public interface OCComputerPort extends Environment, ManagedPeripheral {

    OCComputerPortSupport ocSupport();

    @Override
    default Node node() {
        return ocSupport().node();
    }

    @Override
    default void onConnect(Node node) {
    }

    @Override
    default void onDisconnect(Node node) {
    }

    @Override
    default void onMessage(Message message) {
    }

    @Override
    default String[] methods() {
        return ocSupport().methods();
    }

    @Override
    default Object[] invoke(String method, Context context, Arguments args) throws Exception {
        return ocSupport().invoke(method, args);
    }
}
