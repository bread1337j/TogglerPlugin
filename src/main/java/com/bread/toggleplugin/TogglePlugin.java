package com.bread.toggleplugin;

import com.bread.toggleplugin.Events.*;
import com.bread.toggleplugin.Events.*;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.event.events.ecs.CraftRecipeEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

public class TogglePlugin extends JavaPlugin {
    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    private static TogglePlugin instance;

    private boolean allowCrafting;

    public TogglePlugin(JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Hello from %s version %s", this.getName(), this.getManifest().getVersion().toString());
    }

    public static TogglePlugin get(){
        return instance;
    }

    @Override
    protected void setup() {
        instance = this;
        Rights.init();
        this.getCommandRegistry().registerCommand(new ToggleCommand());
        this.getCommandRegistry().registerCommand(new BlacklistCommand());

        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, TestEvent::onPlayerReady);

        this.getEntityStoreRegistry().registerSystem(new CancelCraft(CraftRecipeEvent.Pre.class)); //ts does NOT work bro
        this.getEntityStoreRegistry().registerSystem(new CancelBreak(BreakBlockEvent.class));
        this.getEntityStoreRegistry().registerSystem(new CancelPlace());
        this.getEntityStoreRegistry().registerSystem(new CancelDamage());
        this.getEntityStoreRegistry().registerSystem(new CancelBlockDamage());
        this.getEntityStoreRegistry().registerSystem(new CancelPickup());
        this.getEntityStoreRegistry().registerSystem(new CancelDrop());
        this.getEntityStoreRegistry().registerSystem(new CancelDropRequest());
        this.getEntityStoreRegistry().registerSystem(new CancelSwitchSlot());
        this.getEntityStoreRegistry().registerSystem(new CancelUseBlock());


    }
}
