package com.bread.toggleplugin;

import com.hypixel.hytale.server.core.universe.PlayerRef;

import java.util.Arrays;
import java.util.HashSet;

public class Rights {

    public static final int CRAFTING_PERM = 0;
    public static final int BREAKING_PERM = 1;
    public static final int PLACING_PERM = 2;
    public static final int DAMAGE_ENTITY_PERM = 3;
    public static final int DAMAGE_BLOCK_PERM = 4;
    public static final int PICKUP_ITEM_PERM = 5;
    public static final int DROP_ITEM_PERM = 6; //there's probably a better way to do this but lmao
    public static final int SWITCH_SLOT_PERM = 7;
    public static final int USE_BLOCK_PERM = 8;
    public static final int DROP_REQUEST_PERM = 9;

    public static boolean[] arr = new boolean[10];
    public static HashSet<PlayerRef> blacklist;

    public static void init(){
        Arrays.fill(arr, true);
        blacklist = new HashSet<>();
    }

    public static void addToBlacklist(PlayerRef player){
        blacklist.add(player);
    }
    public static void removeFromBlacklist(PlayerRef player){
        blacklist.remove(player);
    }
    public static boolean isInBlacklist(PlayerRef player){
        return blacklist.contains(player);
    }



    public static void toggleCrafting(){
        arr[CRAFTING_PERM] = !arr[CRAFTING_PERM];
    }

    public static void toggleBreaking(){
        arr[BREAKING_PERM] = !arr[BREAKING_PERM];
    }

    public static void togglePlacing(){
        arr[PLACING_PERM] = !arr[PLACING_PERM];
    }

    public static void toggleDamageEntity(){
        arr[DAMAGE_ENTITY_PERM] = !arr[DAMAGE_ENTITY_PERM];
    }

    public static void toggleDamageBlock(){
        arr[DAMAGE_BLOCK_PERM] = !arr[DAMAGE_BLOCK_PERM];
    }

    public static void togglePickupItem(){
        arr[PICKUP_ITEM_PERM] = !arr[PICKUP_ITEM_PERM];
    }

    public static void toggleDropItem(){
        arr[DROP_ITEM_PERM] = !arr[DROP_ITEM_PERM];
    }

    public static void toggleSwitchSlot(){
        arr[SWITCH_SLOT_PERM] = !arr[SWITCH_SLOT_PERM];
    }

    public static void toggleUseBlockEvent(){ //i'm like the modern day shakespeare when it comes to naming this stuff
        arr[USE_BLOCK_PERM] = !arr[USE_BLOCK_PERM];
    }

    public static void toggleDropRequest(){
        arr[DROP_REQUEST_PERM] = !arr[DROP_REQUEST_PERM];
    }

    /*
    comment for spacing purposes

     */

    public static boolean getCrafting(){
        return arr[CRAFTING_PERM];
    }

    public static boolean getBreaking(){
        return arr[BREAKING_PERM];
    }

    public static boolean getPlacing(){
        return arr[PLACING_PERM];
    }

    public static boolean getDamageEntity(){ return arr[DAMAGE_ENTITY_PERM]; }
    public static boolean getDamageBlock(){ return arr[DAMAGE_BLOCK_PERM]; }
    public static boolean getPickupItem(){ return arr[PICKUP_ITEM_PERM]; }
    public static boolean getDropItem(){ return arr[DROP_ITEM_PERM]; }
    public static boolean getSwitchSlot(){ return arr[SWITCH_SLOT_PERM]; }
    public static boolean getUseBlockEvent(){ return arr[USE_BLOCK_PERM]; }
    public static boolean getDropRequest(){ return arr[DROP_REQUEST_PERM]; }

}
