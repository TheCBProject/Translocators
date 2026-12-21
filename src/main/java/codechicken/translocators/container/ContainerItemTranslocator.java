package codechicken.translocators.container;

import codechicken.lib.inventory.InventorySimple;
import codechicken.lib.inventory.container.ContainerExtended;
import codechicken.lib.inventory.container.SlotDummy;
import codechicken.translocators.init.TranslocatorsModContent;
import codechicken.translocators.network.TranslocatorNetwork;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ContainerItemTranslocator extends ContainerExtended {

    public ContainerItemTranslocator(int windowId, Inventory playerInv, FriendlyByteBuf packet) {
        this(windowId, playerInv, new InventorySimple(9, packet.readUnsignedShort()));
    }

    public ContainerItemTranslocator(int windowId, Inventory playerInv, InventorySimple inv) {
        super(TranslocatorsModContent.containerItemTranslocator.get(), windowId, playerInv);

        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                this.addSlot(new SlotDummy(inv, y + x * 3, 62 + y * 18, 17 + x * 18, inv.limit));
            }
        }

        bindPlayerInventory(playerInv);
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return !(slot instanceof SlotDummy);
    }

    @Override
    public void sendLargeStack(ItemStack stack, int slot, ServerPlayer player) {
        var packet = TranslocatorNetwork.FILTER_GUI_SET_SLOT.toClient(player);
        packet.writeByte(slot);
        packet.cc$writeWithRegistryCodec(ItemStack.OPTIONAL_STREAM_CODEC, stack);
        packet.sendToPlayer(player);
    }
}
