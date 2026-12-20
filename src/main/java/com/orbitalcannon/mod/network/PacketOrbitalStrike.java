package com.orbitalcannon.mod.network;

import com.orbitalcannon.mod.strike.StrikeManager;
import com.orbitalcannon.mod.strike.StrikeType;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketOrbitalStrike implements IMessage {
    private BlockPos targetPos = BlockPos.ORIGIN;
    private int strikeTypeId = 0;

    public PacketOrbitalStrike() {}

    public PacketOrbitalStrike(BlockPos targetPos, StrikeType type) {
        this.targetPos = targetPos;
        this.strikeTypeId = type.ordinal();
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.targetPos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.strikeTypeId = buf.readByte();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(targetPos.getX());
        buf.writeInt(targetPos.getY());
        buf.writeInt(targetPos.getZ());
        buf.writeByte(strikeTypeId);
    }

    public static class Handler implements IMessageHandler<PacketOrbitalStrike, IMessage> {
        @Override
        public IMessage onMessage(PacketOrbitalStrike msg, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().player;
            player.getServerWorld().addScheduledTask(() -> {
                StrikeType type = StrikeType.fromId(msg.strikeTypeId);
                StrikeManager.triggerStrike(player.getServerWorld(), msg.targetPos, type, player);
            });
            return null;
        }
    }
}
