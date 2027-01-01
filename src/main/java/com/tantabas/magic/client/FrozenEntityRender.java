package com.tantabas.magic.client;

import com.tantabas.magic.TantabasMagic;
import com.tantabas.magic.events.FrozenEntityHandler;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.EntityModel;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        value = Dist.CLIENT,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class FrozenEntityRenderer {

    private static final ResourceLocation ICE_TEXTURE =
            new ResourceLocation(
                    "minecraft",
                    "textures/block/packed_ice.png"
            );

    @SubscribeEvent
    public static <T extends LivingEntity, M extends EntityModel<T>>
    void onRenderFrozenEntity(RenderLivingEvent.Post<T, M> event) {

        T entity = event.getEntity();

        if (!entity.getPersistentData().getBoolean(
                FrozenEntityHandler.FROZEN_TAG)) {
            return;
        }

        VertexConsumer vertex = event.getMultiBufferSource()
                .getBuffer(RenderType.entityTranslucent(ICE_TEXTURE));

        event.getRenderer().getModel().renderToBuffer(
                event.getPoseStack(),
                vertex,
                event.getPackedLight(),
                OverlayTexture.NO_OVERLAY,
                0.55F,
                0.85F,
                1.0F,
                0.55F
        );
    }
}
