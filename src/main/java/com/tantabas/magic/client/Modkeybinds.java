package com.tantabas.magic.client;

import com.tantabas.magic.TantabasMagic;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class ModKeybinds {

    public static final KeyMapping FROST_TOUCH =
            new KeyMapping("key.tantabasmagic.frost_touch",
                    InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_Z,
                    "key.categories.tantabasmagic");

    public static final KeyMapping ABSOLUTE_ZERO =
            new KeyMapping("key.tantabasmagic.absolute_zero",
                    InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_X,
                    "key.categories.tantabasmagic");

    public static final KeyMapping ICE_AGE =
            new KeyMapping("key.tantabasmagic.ice_age",
                    InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C,
                    "key.categories.tantabasmagic");

    public static final KeyMapping ICE_SPIKES =
            new KeyMapping("key.tantabasmagic.ice_spikes",
                    InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V,
                    "key.categories.tantabasmagic");

    public static final KeyMapping ABILITY_WHEEL =
            new KeyMapping("key.tantabasmagic.ability_wheel",
                    InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G,
                    "key.categories.tantabasmagic");

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(FROST_TOUCH);
        event.register(ABSOLUTE_ZERO);
        event.register(ICE_AGE);
        event.register(ICE_SPIKES);
        event.register(ABILITY_WHEEL);
    }
}
