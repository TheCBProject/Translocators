package codechicken.translocators.init;

import codechicken.multipart.api.RegisterMultipartRenderersEvent;
import codechicken.translocators.client.gui.GuiTranslocator;
import codechicken.translocators.client.render.*;
import codechicken.translocators.handler.CraftingGridKeyHandler;
import codechicken.translocators.network.TranslocatorNetworkClient;
import net.covers1624.quack.util.CrashLock;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;

import static codechicken.translocators.Translocators.MOD_ID;

public class ClientInit {

    private static final CrashLock LOCK = new CrashLock("Already Initialized.");

    public static void init(IEventBus modBus) {
        LOCK.lock();

        TranslocatorModel.INSTANCE.register(modBus);

        modBus.addListener(ClientInit::onRegisterMultipartRenderers);
        modBus.addListener(ClientInit::onRegisterMenuScreens);
        modBus.addListener(ClientInit::onRegisterSpecialModelRenderers);
        modBus.addListener(ClientInit::registerRenderers);

        CraftingGridKeyHandler.init(modBus);
        TranslocatorTextures.init(modBus);
        TranslocatorNetworkClient.initClient();
    }

    private static void onRegisterMultipartRenderers(RegisterMultipartRenderersEvent event) {
        event.registerStaticPartRenderer(TranslocatorsModContent.itemTranslocatorPartType.get(), TranslocatorStaticPartRenderer::new);
        event.registerStaticPartRenderer(TranslocatorsModContent.fluidTranslocatorPartType.get(), TranslocatorStaticPartRenderer::new);

        event.registerDynamicPartRenderer(TranslocatorsModContent.itemTranslocatorPartType.get(), ItemTranslocatorDynamicPartRenderer::new);
        event.registerDynamicPartRenderer(TranslocatorsModContent.fluidTranslocatorPartType.get(), FluidTranslocatorDynamicPartRenderer::new);

        event.registerOutlinePartRenderer(TranslocatorsModContent.itemTranslocatorPartType.get(), new TranslocatorPartOutlineRenderer());
        event.registerOutlinePartRenderer(TranslocatorsModContent.fluidTranslocatorPartType.get(), new TranslocatorPartOutlineRenderer());
    }

    private static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(TranslocatorsModContent.containerItemTranslocator.get(), GuiTranslocator::new);
    }

    private static void onRegisterSpecialModelRenderers(RegisterSpecialModelRendererEvent event) {
        event.register(Identifier.fromNamespaceAndPath(MOD_ID, "translocator"), RenderTranslocatorItem.Unbaked.MAP_CODEC);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(TranslocatorsModContent.tileCraftingGridType.get(), RenderTileCraftingGrid::new);
    }

}
