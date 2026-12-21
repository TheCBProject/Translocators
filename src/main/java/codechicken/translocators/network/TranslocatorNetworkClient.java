package codechicken.translocators.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Created by covers1624 on 12/21/26.
 */
public class TranslocatorNetworkClient extends TranslocatorNetwork {

    public static void initClient() {
        CHANNEL.assignClientHandler(FILTER_GUI_SET_SLOT, TranslocatorNetworkClient::handleFilterGuiSetSlot);
    }

    private static void handleFilterGuiSetSlot(RegistryFriendlyByteBuf packet, IPayloadContext ctx) {
        ctx.player().containerMenu.getSlot(packet.readUnsignedByte()).set(packet.cc$readWithRegistryCodec(ItemStack.OPTIONAL_STREAM_CODEC));
    }
}
