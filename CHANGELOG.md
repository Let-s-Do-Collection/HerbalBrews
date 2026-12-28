[1.2.0]

**Changed**
* Drinks are now placed with Shift + Right-Click, a normal Right-Click drinks them
* Drinks now affect the player who drinks them, regardless of how many players are nearby
* Most drinks now last 3 minutes, Milk Coffee 4 minutes and Rooibos Tea 30 seconds
* Balanced: grants 4 absorption hearts, renewed after 10 seconds without taking damage
* Tough: takes effect immediately at low health for 5 seconds, followed by a 20 second pause
* Feral: grants +3 attack damage and +2 hearts
* Lifeleech: deals real damage, so monsters die normally and drop their loot. Heals up to 2 hearts per pulse
* Bonding: grants 2 absorption hearts and heals players with Bonding while they are close to each other
* Deeprush: grants Haste I to III depending on depth

**Fixed**
* Coffee, Milk Coffee and Yerba Mate Tea having no effect on the player drinking them
* The last drink of a stack having no effect
* Lifeleech being passed back and forth between players endlessly
* Luck bonus of Oolong Tea remaining after the effect ended
* Lavender Tea and Oolong Tea interfering with Strength, Health Boost and Luck
* Glass Bottles not being returned after drinking, a Jug returns one per drink once it is emptied (#1208)
* Drinks from other sources than the Tea Kettle, e.g. Create recipes, having no effect
* Tea Kettle merging drinks with different effects into one stack
* Effect ids of Tea Kettle recipes being sent to clients with the wrong namespace

***
[1.1.5]

**Fixed**
* Armor and clothing no longer stack, each piece takes its own slot

**Changed**
* Foundation is no longer bundled inside the mod. It is now a separate required download, Modrinth and CurseForge install it automatically
* The creative tab tooltip now has a colored frame and shows the mod id, like the other Let's Do mods

***
[1.1.4]

**Fixed**
* Flask tooltip showing a wildly incorrect (20x too long) potion duration instead of the actual applied effect duration
* Jug losing its stored tea's data on save/reload instead of persisting it, which could corrupt the containing chunk's save data
* Item duplication when a Create contraption caused a Jug or placed Drink to break without clearing its contents first
* Removed redundant render calls in the Tea Kettle and Cauldron GUIs (thanks to Awoolanche)

**Added**
* Italian translation (thanks to Serena)

***

[1.1.3]

**Fixed**
* Potion duration shown in drink tooltips not matching the actual applied effect duration
* Duplicate application of food-based effects when consuming drinks
* Prevented a server crash when tea leaf drying tick runs on a blockstate without the DRYING property

**Changed**
* Tooltips now match the style of other Let’s Do mods
* Minor texture improvements

**Added** 
* Ko_Kr translation (thanks to cs8minty)
*** 

[1.1.2]

**Fixed**
* Loot tables for `wild_coffee`, `wild_rooibos`, `wild_yerba_mate`, `hibiscus`, `lavender` now properly drop the plant when harvested with Shears or Silk Touch
* StoveBlock crash on place/load 

***

[1.1.1]

**Fixed**
* TeaCupBlock no longer crashes on dedicated servers by removing client-only class references
* Corrected block destruction handling to ensure potion contents drop properly outside Creative mode
* All flower loot tables unified with vanilla grass-style logic (normal drop = flower, with shears = tea_blossom)

***

[1.1.0]

** Ported to 1.21.1 **

***

[1.0.12]

**Fixed**
* `dried_green_tea_leaf_block` and `dried_out_green_tea_leaf_block` not being included in the `mineable` tag
