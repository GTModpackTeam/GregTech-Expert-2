////////////////////////////////////////
// Materials
////////////////////////////////////////
// Ingot
def ingots = [
    item('enderio:item_alloy_ingot'),
    item('enderio:item_alloy_ingot', 1),
    item('enderio:item_alloy_ingot', 2),
    item('enderio:item_alloy_ingot', 3),
    item('enderio:item_alloy_ingot', 4),
    item('enderio:item_alloy_ingot', 5),
    item('enderio:item_alloy_ingot', 6),
    item('enderio:item_alloy_ingot', 7),
    item('enderio:item_alloy_ingot', 8),
    item('enderio:item_alloy_ingot', 9),
    item('enderio:item_alloy_endergy_ingot'),
    item('enderio:item_alloy_endergy_ingot', 1),
    item('enderio:item_alloy_endergy_ingot', 2),
    item('enderio:item_alloy_endergy_ingot', 3),
    item('enderio:item_alloy_endergy_ingot', 4),
    item('enderio:item_alloy_endergy_ingot', 5),
    item('enderio:item_alloy_endergy_ingot', 6),
]

// Set Recipe
// Ingot
ingots.each { ingot ->
    mods.minecraft.furnace.removeByOutput(ingot)
}

// Gear
mods.minecraft.ore_dict.add('gearElectricalSteel', item('enderio:item_material', 11))
mods.minecraft.ore_dict.add('gearEnergeticAlloy', item('enderio:item_material', 12))
mods.minecraft.ore_dict.add('gearVibrantAlloy', item('enderio:item_material', 13))

// Capacitor
mods.minecraft.ore_dict.add('eio.capacitor', item('enderio:item_basic_capacitor'))
mods.minecraft.ore_dict.add('eio.capacitor', item('enderio:item_capacitor_silver'))
