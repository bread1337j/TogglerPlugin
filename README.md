# TogglePlugin 

Very simple plugin that lets you toggle a bunch of ECS events, also has a blacklist. Intended use case is for hosting one-off events 

# Usage

## Toggling events

```
/toggle [arg] 
```

Possible Arguments: 

- Placing: Being able to place anything
- Breaking: Being able to break anything
- Damage: Entity damage
- BreakDamage: Block damage
- DropItem: Item drops (note: this effectively deletes dropped items, so if a player drops something they will not get it back)
- DropRequests: Player drops (with this, if a player drops something they get it back. All other drops are still turned on though)
- SwitchSlot: Switching offhand items
- UseBlocks: Interacting with blocks

Notable other arguments that are technically in the command but are broken for reasons that I will be attributing onto the game :trollface:

- Crafting: being able to craft
- Pickup: being able to pick up items 

## Blacklist

Players in the blacklist will not be affected by the toggles

```
/blacklist [option] <player> 
```

Possible arguments: 
- AddAll: Add every player in the server
- RemoveAll: Remove every player in the server
- Add <player>: player is a required arg, adds player to the blacklist
- Remove <player> player is a required arg, removes player from the blacklist 
