package codechicken.translocators;

import codechicken.translocators.handler.ConfigHandler;
import codechicken.translocators.init.ClientInit;
import codechicken.translocators.init.DataGenerators;
import codechicken.translocators.init.TranslocatorsModContent;
import codechicken.translocators.network.TranslocatorNetwork;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

import java.nio.file.Paths;

import static codechicken.translocators.Translocators.MOD_ID;

@Mod (MOD_ID)
public class Translocators {

    public static final String MOD_ID = "translocators";

    public Translocators(ModContainer container, IEventBus modBus) {
        TranslocatorsModContent.init(modBus);
        ConfigHandler.init(Paths.get("./config/translocators.cfg"));
        ConfigHandler.loadConfig();
        TranslocatorNetwork.init(modBus, container);
        if (FMLEnvironment.getDist().isClient()) {
            ClientInit.init(modBus);
        }

        DataGenerators.init(modBus);
    }
}
