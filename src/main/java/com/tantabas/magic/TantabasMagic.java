package com.tantabas.magic;

import com.tantabas.magic.network.ModNetwork;
import net.minecraftforge.fml.common.Mod;

@Mod(TantabasMagic.MOD_ID)
public class TantabasMagic {

    public static final String MOD_ID = "tantabasmagic";

    public TantabasMagic() {
        ModNetwork.register();

        System.out.println("Tantabas's Magic has been loaded!");
    }
}
