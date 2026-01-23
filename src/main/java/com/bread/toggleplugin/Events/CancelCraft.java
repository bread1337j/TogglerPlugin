package com.bread.toggleplugin.Events;

import com.bread.toggleplugin.TogglePlugin;
import com.bread.toggleplugin.Rights;
import com.hypixel.hytale.component.*;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.event.events.ecs.CraftRecipeEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CancelCraft extends EntityEventSystem<EntityStore, CraftRecipeEvent.Pre> {

    public CancelCraft(@NotNull Class<CraftRecipeEvent.Pre> eventType) {
        super(eventType);
    }

    @Override
    public @Nullable Query<EntityStore> getQuery() {
        return Archetype.empty();
    }

    @Override
    public void handle(int i, @NotNull ArchetypeChunk<EntityStore> archetypeChunk, @NotNull Store<EntityStore> store, @NotNull CommandBuffer<EntityStore> commandBuffer, @NotNull CraftRecipeEvent.Pre breakBlockEvent) {
        //top 10 methods that literally just dont get run lol lmao xd
        TogglePlugin.LOGGER.atInfo().log("AAAAAAAAAAA");

        PlayerRef plr = archetypeChunk.getComponent(i, PlayerRef.getComponentType());
        if(plr != null){
            if(Rights.isInBlacklist(plr)){
                return;
            }
        }
        if(!Rights.getCrafting()){
            breakBlockEvent.setCancelled(true);
        }

    }
}
