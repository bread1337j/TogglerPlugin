package com.bread.toggleplugin;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;

public class TestEvent {

    public static void onPlayerReady(PlayerReadyEvent event) {
        Ref<EntityStore> player = event.getPlayerRef();
        assert player.getStore().getComponent(player, PlayerRef.getComponentType()) != null;
            EventTitleUtil.showEventTitleToPlayer(
                    player.getStore().getComponent(player, PlayerRef.getComponentType()),
                    Message.raw(Rights.getCrafting() + " | " + Rights.getPlacing() + " | " + Rights.getBreaking()), Message.raw("Skibidi my friend."), true);

    }





}
