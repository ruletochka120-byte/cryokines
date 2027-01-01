package com.tantabas.magic.client;

import com.tantabas.magic.TantabasMagic;
import com.tantabas.magic.network.FrostTouchPacket;
import com.tantabas.magic.network.ModNetwork;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        value = Dist.CLIENT
)
public class AbilityInputHandler {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (ModKeybinds.FROST_TOUCH.consumeClick()) {
            ModNetwork.CHANNEL.sendToServer(
                    new FrostTouchPacket()
            );
        }
    }
}
