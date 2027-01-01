package com.tantabas.magic.network;

import com.tantabas.magic.TantabasMagic;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class ModNetwork {

    private static final String PROTOCOL = "1";

    public static final SimpleChannel CHANNEL =
            NetworkRegistry.newSimpleChannel(
                    new ResourceLocation(TantabasMagic.MOD_ID, "main"),
                    () -> PROTOCOL,
                    PROTOCOL::equals,
                    PROTOCOL::equals
            );

    private static boolean registered = false;

    public static void register() {
        if (registered) return;

        CHANNEL.registerMessage(
                0,
                FrostTouchPacket.class,
                FrostTouchPacket::encode,
                FrostTouchPacket::decode,
                FrostTouchPacket::handle
        );

        CHANNEL.registerMessage(
                1,
                FrozenEntityPacket.class,
                FrozenEntityPacket::encode,
                FrozenEntityPacket::decode,
                FrozenEntityPacket::handle
        );

        registered = true;
    }
}
