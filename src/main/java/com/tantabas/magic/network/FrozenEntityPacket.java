package com.tantabas.magic.network;

import com.tantabas.magic.client.FrozenEntityClientHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class FrozenEntityPacket {

    private final int entityId;

    public FrozenEntityPacket(int entityId) {
        this.entityId = entityId;
    }

    public static void encode(
            FrozenEntityPacket packet,
            FriendlyByteBuf buffer
    ) {
        buffer.writeInt(packet.entityId);
    }

    public static FrozenEntityPacket decode(FriendlyByteBuf buffer) {
        return new FrozenEntityPacket(buffer.readInt());
    }

    public static void handle(
            FrozenEntityPacket packet,
            Supplier<NetworkEvent.Context> context
    ) {
        NetworkEvent.Context ctx = context.get();

        ctx.enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(
                        Dist.CLIENT,
                        () -> () -> FrozenEntityClientHandler.handle(
                                packet.entityId
                        )
                )
        );

        ctx.setPacketHandled(true);
    }
}
