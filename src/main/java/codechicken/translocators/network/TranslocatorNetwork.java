package codechicken.translocators.network;

import codechicken.lib.packet.StreamNetworkChannel;
import codechicken.lib.packet.StreamNetworkChannel.ClientPacketHandle;
import codechicken.lib.packet.StreamNetworkChannel.ServerPacketHandle;
import codechicken.translocators.init.TranslocatorsModContent;
import codechicken.translocators.tile.TileCraftingGrid;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import static codechicken.translocators.Translocators.MOD_ID;

/**
 * Created by covers1624 on 4/19/20.
 */
public class TranslocatorNetwork {

    protected static final StreamNetworkChannel CHANNEL = new StreamNetworkChannel(MOD_ID);

    public static final ClientPacketHandle FILTER_GUI_SET_SLOT = CHANNEL.playToClient("filter_gui_set_slot");

    public static final ServerPacketHandle CRAFTING_GRID_PLACE = CHANNEL.playToServer("crafting_grid_place", TranslocatorNetwork::handleCraftingGridPlace);
    public static final ServerPacketHandle CRAFTING_GRID_EXECUTE = CHANNEL.playToServer("crafting_grid_execute", TranslocatorNetwork::handleCraftingGridExecute);

    public static void init(IEventBus modBus, ModContainer container) {
        CHANNEL.init(modBus, container);
    }

    private static void handleCraftingGridPlace(RegistryFriendlyByteBuf packet, IPayloadContext ctx) {
        var player = ctx.player();
        var level = player.level();
        TranslocatorsModContent.blockCraftingGrid.get().placeBlock(level, player, packet.readBlockPos(), packet.readEnum(Direction.class));
    }

    private static void handleCraftingGridExecute(RegistryFriendlyByteBuf packet, IPayloadContext ctx) {
        if (ctx.player().level().getBlockEntity(packet.readBlockPos()) instanceof TileCraftingGrid tile) {
            tile.craft((ServerPlayer) ctx.player());
        }
    }
}
