package com.bread.toggleplugin.Events;

import com.bread.toggleplugin.Rights;
import com.hypixel.hytale.component.Archetype;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CancelDamage extends EntityEventSystem<EntityStore, Damage> {

    public CancelDamage() {
        super(Damage.class);
    }

    @Override
    public @Nullable Query<EntityStore> getQuery() {
        return Archetype.empty();
    }

    @Override
    public void handle(int i, @NotNull ArchetypeChunk<EntityStore> archetypeChunk, @NotNull Store<EntityStore> store, @NotNull CommandBuffer<EntityStore> commandBuffer, @NotNull Damage damageEvent) {
        PlayerRef plr = archetypeChunk.getComponent(i, PlayerRef.getComponentType());
        if(plr != null){
            if(Rights.isInBlacklist(plr)){
                return;
            }
        }
        if(!Rights.getDamageEntity()){
            damageEvent.setCancelled(true);
        }
    }
}
