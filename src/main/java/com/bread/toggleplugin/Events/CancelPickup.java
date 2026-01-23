package com.bread.toggleplugin.Events;

import com.bread.toggleplugin.TogglePlugin;
import com.bread.toggleplugin.Rights;
import com.hypixel.hytale.component.Archetype;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.event.events.ecs.InteractivelyPickupItemEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CancelPickup extends EntityEventSystem<EntityStore, InteractivelyPickupItemEvent> {

    public CancelPickup() {
        super(InteractivelyPickupItemEvent.class);
    }

    @Override
    public @Nullable Query<EntityStore> getQuery() {
        return Archetype.empty();
    }

    @Override
    public void handle(int i, @NotNull ArchetypeChunk<EntityStore> archetypeChunk, @NotNull Store<EntityStore> store, @NotNull CommandBuffer<EntityStore> commandBuffer, @NotNull InteractivelyPickupItemEvent pickupItemEvent) {
        TogglePlugin.LOGGER.atInfo().log("sus");
        //another method that just doesnt get run honestly incredible
        PlayerRef plr = archetypeChunk.getComponent(i, PlayerRef.getComponentType());
        if(plr != null){
            if(Rights.isInBlacklist(plr)){
                return;
            }
        }
        if(!Rights.getPickupItem()){

            pickupItemEvent.setCancelled(true);
        }
    }
}
