package com.bread.toggleplugin;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.OptionalArg;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class BlacklistCommand extends AbstractPlayerCommand {

    RequiredArg<String> optionArg;
    OptionalArg<PlayerRef> targetArg;


    public BlacklistCommand() {
        super("toggleBlacklist", "Removes/Adds player to the toggles");
        this.setPermissionGroup(GameMode.Creative);
        this.optionArg = this.withRequiredArg("Option", "Add/Remove", ArgTypes.STRING);
        this.targetArg = this.withOptionalArg("Target", "Player name", ArgTypes.PLAYER_REF);

    }

    @Override
    protected void execute(@NotNull CommandContext commandContext, @NotNull Store<EntityStore> store, @NotNull Ref<EntityStore> ref, @NotNull PlayerRef playerRef, @NotNull World world) {
        String arg = optionArg.get(commandContext);
        if(arg.equalsIgnoreCase("Add")){
            PlayerRef target = targetArg.get(commandContext);
            if(target != null){
                Rights.addToBlacklist(target);
            }
        }else if(arg.equalsIgnoreCase("Remove")){
            PlayerRef target = targetArg.get(commandContext);
            if(target != null) {
                Rights.removeFromBlacklist(target);
            }
        }else if(arg.equalsIgnoreCase("AddAll")){
            ArrayList<PlayerRef> players = (ArrayList<PlayerRef>) world.getPlayerRefs();
            for (PlayerRef plr : players) {
                if(plr != null) {
                    Rights.addToBlacklist(plr);
                }
            }
        }else if(arg.equalsIgnoreCase("RemoveAll")){
            ArrayList<PlayerRef> players = (ArrayList<PlayerRef>) world.getPlayerRefs();
            for (PlayerRef plr : players) {
                if(plr != null) {
                    Rights.removeFromBlacklist(plr);
                }
            }
        } else{
            playerRef.sendMessage(Message.raw("Possible arguments: \n - Add [plr] / AddAll \n - Remove [plr] / RemoveAll"));
        }

    }
}
