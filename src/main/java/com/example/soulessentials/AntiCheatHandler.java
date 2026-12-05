package com.example.soulessentials;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AntiCheatHandler {
    private static final Map<UUID, Long> lastBreakTime = new HashMap<>();
    private static final Map<UUID, BlockPos> lastBreakPos = new HashMap<>();

    public static void register() {
        AttackBlockCallback.EVENT.register((player, world, hand, pos, direction) -> {
            if (world.isClient() || !(player instanceof ServerPlayerEntity serverPlayer)) return ActionResult.PASS;

            UUID uuid = player.getUuid();
            long currentTime = System.currentTimeMillis();
            
            if (lastBreakTime.containsKey(uuid) && lastBreakPos.containsKey(uuid)) {
                long timeDiff = currentTime - lastBreakTime.get(uuid);
                BlockPos lastPos = lastBreakPos.get(uuid);
                
                if (timeDiff < 50 && lastPos.getSquaredDistance(pos) > 4) {
                    serverPlayer.networkHandler.disconnect(Text.literal("§4Anti-Cheat: Illegal block breaking speed detected."));
                    return ActionResult.FAIL;
                }
            }
            
            lastBreakTime.put(uuid, currentTime);
            lastBreakPos.put(uuid, pos);
            return ActionResult.PASS;
        });
    }
}
