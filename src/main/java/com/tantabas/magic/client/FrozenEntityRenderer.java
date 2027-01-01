package com.tantabas.magic.client;

import com.tantabas.magic.TantabasMagic;
import com.tantabas.magic.network.FrozenEntitySync;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import com.mojang.blaze3d.vertex.VertexConsumer;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        value = Dist.CLIENT,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class FrozenEntityRenderer {

    @SubscribeEvent
    public static void onRenderFrozenEntity(RenderLivingEvent.Post event) {

        LivingEntity entity = event.getEntity();

        if (!FrozenEntitySync.isFrozen(entity)) {
            return;
        }

        var renderer = event.getRenderer();

        VertexConsumer vertex = event.getMultiBufferSource()
                .getBuffer(RenderType.entityTranslucent(
                        renderer.getTextureLocation(entity)
                ));

        renderer.getModel().renderToBuffer(
                event.getPoseStack(),
                vertex,
                event.getPackedLight(),
                OverlayTexture.NO_OVERLAY,
                0.35F,
                0.75F,
                1.0F,
                0.65F
        );
    }
}
