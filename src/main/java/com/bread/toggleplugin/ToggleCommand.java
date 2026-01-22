package com.bread.toggleplugin;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import org.jetbrains.annotations.NotNull;

/**
 * This is an example command that will simply print the name of the plugin in chat when used.
 */
public class ToggleCommand extends AbstractPlayerCommand {

    RequiredArg<String> messageArg;

    public ToggleCommand() {
        super("toggle", "Toggles things");
        this.setPermissionGroup(GameMode.Creative);
        this.messageArg = this.withRequiredArg("Target", "Crafting / Placing / Breaking", ArgTypes.STRING);
    }

    @Override
    protected void execute(@NotNull CommandContext commandContext, @NotNull Store<EntityStore> store, @NotNull Ref<EntityStore> ref, @NotNull PlayerRef playerRef, @NotNull World world) {
        String arg = messageArg.get(commandContext);
        if (arg.equalsIgnoreCase("Crafting")) {
            playerRef.sendMessage(Message.raw("Useful information: this specific toggle does not actually work and idk why"));
            Rights.toggleCrafting();
            playerRef.sendMessage(Message.raw("Toggled crafting : " + Rights.getCrafting()));
        } else if (arg.equalsIgnoreCase("Placing") || arg.equalsIgnoreCase("Place") || arg.equalsIgnoreCase("Build")) {
            Rights.togglePlacing();
            playerRef.sendMessage(Message.raw("Toggled placing : " + Rights.getPlacing()));
        } else if (arg.equalsIgnoreCase("Breaking")) {
            Rights.toggleBreaking();
            playerRef.sendMessage(Message.raw("Toggled breaking : " + Rights.getBreaking()));
        } else if (arg.equalsIgnoreCase("Damage") || arg.equalsIgnoreCase("EntityDamage")) {
            Rights.toggleDamageEntity();
            playerRef.sendMessage(Message.raw("Toggled entity damage : " + Rights.getDamageEntity()));
        } else if (arg.equalsIgnoreCase("BreakDamage")) {
            Rights.toggleDamageBlock();
            playerRef.sendMessage(Message.raw("Toggled block damage : " + Rights.getDamageBlock()));
        } else if (arg.equalsIgnoreCase("Pickup")) {
            Rights.togglePickupItem();
            playerRef.sendMessage(Message.raw("Toggled picking up items : " + Rights.getPickupItem()));
        } else if (arg.equalsIgnoreCase("DropItem") || arg.equalsIgnoreCase("Drop") || arg.equalsIgnoreCase("Drops")) {
            Rights.toggleDropItem();
            playerRef.sendMessage(Message.raw("Toggled item drops : " + Rights.getDropItem()));
        }else if (arg.equalsIgnoreCase("DropRequests") || arg.equalsIgnoreCase("DropRequest")) {
            Rights.toggleDropRequest();
            playerRef.sendMessage(Message.raw("Toggled player item drops : " + Rights.getDropRequest()));
        }else if(arg.equalsIgnoreCase("SwitchSlot")){
            Rights.toggleSwitchSlot();
            playerRef.sendMessage(Message.raw("Toggled switching offhand slot : " + Rights.getSwitchSlot()));
        }else if(arg.equalsIgnoreCase("UseBlocks") || arg.equalsIgnoreCase("UseBlock") || arg.equalsIgnoreCase("UsingBlocks") || arg.equalsIgnoreCase("UsingBlock")){
            Rights.toggleUseBlockEvent();
            playerRef.sendMessage(Message.raw("Toggled using blocks : " + Rights.getUseBlockEvent()));
        }else{
            playerRef.sendMessage(Message.raw("Invalid argument. Valid arguments: \n" +
                    "Placing/Place/Build, \nBreaking, \nDamage/EntityDamage, \nBreakDamage, \nDropItem/Drop, \nDropRequests, \nSwitchSlot, \nUseBlock"));
        }
        EventTitleUtil.showEventTitleToPlayer(playerRef, Message.raw(Rights.getCrafting() + " | " + Rights.getPlacing() + " | " + Rights.getBreaking()), Message.raw("Skibidi my friend."), true);
    }
}