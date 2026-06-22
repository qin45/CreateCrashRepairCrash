package com.crashrepaircrash;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(CreateCrashRepairCrash.MOD_ID)
public class CreateCrashRepairCrash {
    public static final String MOD_ID = "createcrashrepaircrash";
    private static final Logger LOGGER = LogUtils.getLogger();

    public CreateCrashRepairCrash(FMLJavaModLoadingContext context) {
        // When both CreateCrashRepair and CreateCrash are installed,
        // the "fix" is complete — time for the next verse.
        if (ModList.get().isLoaded("createcrashrepair") && ModList.get().isLoaded("createcrash")) {
            throw new RuntimeException("Never gonna make you cry, never gonna say goodbye, " +
                "never gonna tell a lie, and hurt you.");
        }
        LOGGER.info("CreateCrashRepairCrash loaded - no conflict detected");
    }
}
