package com.tantabas.magic.client;

import com.tantabas.magic.TantabasMagic;
import com.tantabas.magic.network.FrozenEntitySync;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class FrozenEntityRenderer {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.AddLayers event) {

        for (EntityType<?> type : ForgeRegistries.ENTITY_TYPES.getValues()) {
            addLayer(event, type);
        }

        for (String skin : event.getSkins()) {
            addPlayerLayer(event, skin);
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addLayer(
            EntityRenderersEvent.AddLayers event,
            EntityType<?> type
    ) {
        try {
            LivingEntityRenderer renderer =
                    event.getRenderer((EntityType) type);

            if (renderer != null) {
                renderer.addLayer(new FrozenOverlayLayer(renderer));
            }
        } catch (ClassCastException ignored) {
            // Пропускаем сущности, которые не являются живыми.
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addPlayerLayer(
            EntityRenderersEvent.AddLayers event,
            String skin
    ) {
        LivingEntityRenderer renderer = event.getSkin(skin);

        if (renderer != null) {
            renderer.addLayer(new FrozenOverlayLayer(renderer));
        }
    }

    private static class FrozenOverlayLayer extends RenderLayer {

        private final LivingEntityRenderer renderer;

        public FrozenOverlayLayer(LivingEntityRenderer renderer) {
            super(renderer);
            this.renderer = renderer;
        }

        @Override
        public void render(
                PoseStack poseStack,
                MultiBufferSource buffer,
                int packedLight,
                Entity entity,
                float limbSwing,
                float limbSwingAmount,
                float partialTick,
                float ageInTicks,
                float netHeadYaw,
                float headPitch
        ) {
            if (!(entity instanceof LivingEntity living)
                    || !FrozenEntitySync.isFrozen(living)) {
                return;
            }

            ResourceLocation texture =
                    renderer.getTextureLocation(living);

            VertexConsumer vertex = buffer.getBuffer(
                    RenderType.entityTranslucent(texture)
            );

            getParentModel().renderToBuffer(
                    poseStack,
                    vertex,
                    packedLight,
                    OverlayTexture.NO_OVERLAY,
                    0.35F,
                    0.75F,
                    1.0F,
                    0.65F
            );
        }
    }
}
