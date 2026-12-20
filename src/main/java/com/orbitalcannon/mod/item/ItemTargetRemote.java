package com.orbitalcannon.mod.item;

import com.orbitalcannon.mod.ModConfig;
import com.orbitalcannon.mod.ModCreativeTab;
import com.orbitalcannon.mod.OrbitalCannonMod;
import com.orbitalcannon.mod.network.ModNetwork;
import com.orbitalcannon.mod.network.PacketOrbitalStrike;
import com.orbitalcannon.mod.strike.StrikeType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class ItemTargetRemote extends Item {
    private static final String KEY_MODE = "StrikeMode";

    public ItemTargetRemote() {
        this.setRegistryName(OrbitalCannonMod.MODID, "target_remote");
        this.setUnlocalizedName("target_remote");
        this.setCreativeTab(ModCreativeTab.INSTANCE);
        this.setMaxStackSize(1);
    }

    private StrikeType getMode(ItemStack stack) {
        if (!stack.hasTagCompound()) return StrikeType.KINETIC;
        return StrikeType.fromId(stack.getTagCompound().getInteger(KEY_MODE));
    }

    private void cycleMode(ItemStack stack, EntityPlayer player) {
        NBTTagCompound tag = stack.hasTagCompound() ? stack.getTagCompound() : new NBTTagCompound();
        StrikeType next = getMode(stack).next();
        tag.setInteger(KEY_MODE, next.ordinal());
        stack.setTagCompound(tag);
        player.sendStatusMessage(new TextComponentString("Режим: " + next.getDisplayName()), true);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (player.isSneaking()) {
            if (world.isRemote) cycleMode(stack, player);
            return new ActionResult<>(EnumActionResult.SUCCESS, stack);
        }
        if (world.isRemote) {
            RayTraceResult hit = player.rayTrace(ModConfig.remoteMaxRange, 1.0F);
            if (hit != null && hit.typeOfHit == RayTraceResult.Type.BLOCK) {
                ModNetwork.CHANNEL.sendToServer(
                    new PacketOrbitalStrike(hit.getBlockPos(), getMode(stack))
                );
            }
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }
}
