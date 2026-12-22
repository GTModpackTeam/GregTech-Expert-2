////////////////////////////////////////
// Items
////////////////////////////////////////
// Simple Machine Parts

// Machine Parts

// Enhanced Machine Parts

// Simple Machine Chassis
mods.minecraft.crafting.shapedBuilder()
    .output(item('enderio:item_material'))
    .shape([
        [ore('barsIron'), metaitem('plateIron'), ore('barsIron')],
        [metaitem('plateIron'), item('enderio:item_material', 20), metaitem('plateIron')],
        [ore('barsIron'), metaitem('plateIron'), ore('barsIron')],
    ])
    .register()

// Industrial Machine Chassis
alloySmelter.recipeBuilder()
    .inputs(
        ore('itemSimpleMachineChassi'),
        ore('dyeMachine')
    )
    .outputs(item('enderio:item_material', 1))
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Soul Machine Chassis
alloySmelter.recipeBuilder()
    .inputs(
        ore('itemSimpleMachineChassi'),
        ore('dyeSoulMachine')
    )
    .outputs(item('enderio:item_material', 53))
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Enhanced Machine Chassis
alloySmelter.recipeBuilder()
    .inputs(
        ore('itemEndSteelMachineChassi'),
        ore('dyeEnhancedMachine')
    )
    .outputs(item('enderio:item_material', 54))
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Soulless Machine Chassis
assembler.recipeBuilder()
    .inputs(
        item('enderio:block_industrial_insulation') * 6,
        ore('skullGuardianDiode') * 2,
        ore('itemSoulMachineChassi')
    )
    .outputs(item('enderio:item_material', 55))
    .duration(50)
    .EUt(480)
    .buildAndRegister()

// End Steel Chassis
assembler.recipeBuilder()
    .inputs(
        item('enderio:block_end_iron_bars') * 4,
        metaitem('plateEndSteel') * 4,
        ore('skullEnderResonator')
    )
    .outputs(item('enderio:item_material', 66))
    .duration(50)
    .EUt(480)
    .buildAndRegister()

// Photovoltaic Plate

// Conduit Binder
electricBlastFurnace.recipeBuilder()
    .inputs(
        metaitem('dustClay') * 3,
        metaitem('dustAndesite'),
        metaitem('dustDiorite')
    )
    .property('temperature', 1700)
    .outputs(item('enderio:item_material', 4))
    .duration(20)
    .EUt(480)
    .buildAndRegister()

// Silicon
// <ore:itemSilicon>.remove(<enderio:item_material:5>);

// Glider Wing
mods.minecraft.crafting.shapedBuilder()
    .output(item('enderio:item_material', 6))
    .shape([
        [null, null, metaitem('stickDarkSteel')],
        [null, metaitem('stickDarkSteel'), item('minecraft:leather')],
        [metaitem('stickDarkSteel'), item('minecraft:leather'), item('minecraft:leather')],
    ])
    .register()

// Glider Wings
mods.minecraft.crafting.shapedBuilder()
    .output(item('enderio:item_material', 7))
    .shape([
        [metaitem('screwDarkSteel'), metaitem('stickDarkSteel'), metaitem('screwDarkSteel')],
        [metaitem('ringDarkSteel'), metaitem('stickLongDarkSteel'), metaitem('ringDarkSteel')],
        [item('enderio:item_material', 6), metaitem('stickLongDarkSteel'), item('enderio:item_material', 6)],
    ])
    .register()

// Nutritious Stick

// Wooden Gear
mods.minecraft.ore_dict.remove('gearWood', item('enderio:item_material', 9))

// Stone Gear
mods.minecraft.ore_dict.remove('gearStone', item('enderio:item_material', 10))

// Infinity Bimetal Gear

// Energized Bimetal Gear

// Vibrant Bimetal Gear

// Dark Bimetal Gear

// Flour
mods.minecraft.ore_dict.remove('dustWheat', item('enderio:item_material', 21))

// Conduit Binder Composite

// Coal Powder
mods.minecraft.ore_dict.remove('dustCoal', item('enderio:item_material', 23))

// Iron Powder
mods.minecraft.ore_dict.remove('dustIron', item('enderio:item_material', 24))

// Gold Powder
mods.minecraft.ore_dict.remove('dustGold', item('enderio:item_material', 25))

// Copper Powder
mods.minecraft.ore_dict.remove('dustCopper', item('enderio:item_material', 26))

// Tin Powder
mods.minecraft.ore_dict.remove('dustTin', item('enderio:item_material', 27))

// Ender Pearl Powder
// <metaitem:nuggetEnderpearl>.remove(<enderio:item_material:28>);

// Obsidian Powder
mods.minecraft.ore_dict.remove('dustObsidian', item('enderio:item_material', 29))

// Cobalt Powder
mods.minecraft.ore_dict.remove('dustCobalt', item('enderio:item_material', 31))

// Lapis Powder
mods.minecraft.ore_dict.remove('dustLapis', item('enderio:item_material', 32))

// Quartz Powder
mods.minecraft.ore_dict.remove('dustNetherQuartz', item('enderio:item_material', 33))

// Confusing Powder

// Soul Powder

// Glowstone Dust

// Grains of Prescience
macerator.recipeBuilder()
    .inputs(ore('itemPrecientCrystal'))
    .outputs(item('enderio:item_material', 34))
    .duration(20)
    .EUt(2)
    .buildAndRegister()
mixer.recipeBuilder()
    .circuitMeta(2)
    .inputs(
        ore('itemVibrantPowder'),
        metaitem('dustPlatinum')
    )
    .outputs(item('enderio:item_material', 34) * 2)
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Grains of Vibrant
macerator.recipeBuilder()
    .inputs(ore('itemVibrantCrystal'))
    .outputs(item('enderio:item_material', 35))
    .duration(20)
    .EUt(2)
    .buildAndRegister()
mixer.recipeBuilder()
    .circuitMeta(2)
    .inputs(
        metaitem('dustVibrantAlloy'),
        metaitem('dustEmerald')
    )
    .outputs(item('enderio:item_material', 35) * 2)
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Grains of Piezallity
macerator.recipeBuilder()
    .inputs(ore('itemPulsatingCrystal'))
    .outputs(item('enderio:item_material', 36))
    .duration(20)
    .EUt(2)
    .buildAndRegister()
mixer.recipeBuilder()
    .circuitMeta(2)
    .inputs(
        metaitem('dustPulsatingIron'),
        metaitem('dustDiamond')
    )
    .outputs(item('enderio:item_material', 36) * 2)
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Grains of the End
macerator.recipeBuilder()
    .inputs(ore('itemEnderCrystal'))
    .outputs(item('enderio:item_material', 37))
    .duration(20)
    .EUt(2)
    .buildAndRegister()
mixer.recipeBuilder()
    .circuitMeta(2)
    .inputs(
        ore('itemVibrantPowder'),
        metaitem('dustEndSteel')
    )
    .fluidInputs(fluid('xpjuice') * 8000)
    .outputs(item('enderio:item_material', 37) * 2)
    .duration(600)
    .EUt(480)
    .buildAndRegister()

// Photovoltaic Composite
mods.minecraft.crafting.shapedBuilder()
    .output(item('enderio:item_material', 38))
    .shape([
        [metaitem('dustLapis'), metaitem('dustCoal'), null],
        [metaitem('dustSilicon'), null, null],
        [null, null, null],
    ])
    .register()

// Clippings and Trimmings
macerator.recipeBuilder()
    .inputs(ore('grass'))
    .outputs(item('enderio:item_material', 46))
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Twigs and Prunings
macerator.recipeBuilder()
    .inputs(item('minecraft:deadbush'))
    .outputs(item('enderio:item_material', 47))
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Organic Green Dye
alloySmelter.recipeBuilder()
    .inputs(
        item('enderio:item_material', 46) * 6,
        item('minecraft:egg')
    )
    .outputs(item('enderio:item_material', 48))
    .duration(56)
    .EUt(480)
    .buildAndRegister()

// Organic Brown Dye
alloySmelter.recipeBuilder()
    .inputs(
        item('enderio:item_material', 47) * 6,
        item('minecraft:egg')
    )
    .outputs(item('enderio:item_material', 49))
    .duration(56)
    .EUt(480)
    .buildAndRegister()

// Organic Black Dye
alloySmelter.recipeBuilder()
    .inputs(
        metaitem('dustCoal') * 3,
        item('minecraft:egg')
    )
    .outputs(item('enderio:item_material', 50))
    .duration(56)
    .EUt(480)
    .buildAndRegister()

// Industrial Dye Blend
mixer.recipeBuilder()
    .inputs(
        metaitem('dustNetherQuartz') * 4,
        metaitem('dustLapis') * 2,
        ore('dyeGreen') * 2,
        ore('dyeBlack')
    )
    .outputs(item('enderio:item_material', 51) * 9)
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Soul Attuned Dye Blend
mixer.recipeBuilder()
    .inputs(
        metaitem('dustNetherQuartz') * 4,
        metaitem('dustSoularium') * 2,
        ore('dyeBrown') * 2,
        ore('dyeBlack')
    )
    .outputs(item('enderio:item_material', 52) * 9)
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Enhanced Dye Blend
mixer.recipeBuilder()
    .inputs(
        ore('itemPulsatingPowder') * 4,
        metaitem('dustNetherQuartz') * 4,
        ore('dyeBlack')
    )
    .outputs(item('enderio:item_material', 67) * 9)
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Wireless Energy Transmitter
mods.minecraft.crafting.shapedBuilder()
    .output(item('enderio:item_material', 65))
    .shape([
        [item('minecraft:dye', 15), metaitem('plateElectricalSteel'), null],
        [null, item('minecraft:dye', 15), metaitem('plateElectricalSteel')],
        [item('minecraft:dye', 15), metaitem('plateElectricalSteel'), null],
    ])
    .register()

// Ender Fragment

// Withering Dust

// Remote Awareness Upgrade

// Cake Base

// Netherotta

// Infinity Rod

// Infinity Reagent

// Animal Token

// Monster Token

// Player Token

// Unfired Death Urn
mods.minecraft.crafting.shapedBuilder()
    .output(item('enderio:item_material', 81))
    .shape([
        [ore('itemClay'), ore('itemPulsatingPowder'), ore('itemClay')],
        [ore('itemClay'), null, ore('itemClay')],
        [ore('itemClay'), ore('itemClay'), ore('itemClay')],
    ])
    .register()

// Death Urn
alloySmelter.recipeBuilder()
    .inputs(
        item('minecraft:dye', 15) * 7,
        item('enderio:item_material', 81)
    )
    .outputs(item('enderio:block_death_pouch'))
    .duration(56)
    .EUt(480)
    .buildAndRegister()

// Infinity Dust
macerator.recipeBuilder()
    .inputs(item('enderio:item_material', 20))
    .outputs(item('enderio:block_infinity_fog'))
    .duration(500)
    .EUt(480)
    .buildAndRegister()

// Grains of Infinity
macerator.recipeBuilder()
    .inputs(item('enderio:block_infinity'))
    .outputs(item('enderio:item_material', 20) * 4)
    .duration(500)
    .EUt(480)
    .buildAndRegister()
macerator.recipeBuilder()
    .inputs(item('enderio:block_infinity', 1))
    .outputs(item('enderio:item_material', 20) * 16)
    .duration(500)
    .EUt(480)
    .buildAndRegister()
macerator.recipeBuilder()
    .inputs(item('enderio:block_infinity', 2))
    .outputs(item('enderio:item_material', 20) * 64)
    .duration(500)
    .EUt(480)
    .buildAndRegister()

// Infinity Dust Block
compressor.recipeBuilder()
    .inputs(item('enderio:item_material', 20) * 4)
    .outputs(item('enderio:block_infinity'))
    .duration(500)
    .EUt(480)
    .buildAndRegister()
rockBreaker.recipeBuilder()
    .notConsumable(item('enderio:block_infinity'))
    .outputs(item('enderio:block_infinity'))
    .duration(100)
    .EUt(480)
    .buildAndRegister()

// Compressed Infinity Dust Block
compressor.recipeBuilder()
    .inputs(item('enderio:block_infinity') * 4)
    .outputs(item('enderio:block_infinity', 1))
    .duration(500)
    .EUt(480)
    .buildAndRegister()

// Double Compressed Infinity Dust Block
compressor.recipeBuilder()
    .inputs(item('enderio:block_infinity', 1) * 4)
    .outputs(item('enderio:block_infinity', 2))
    .duration(500)
    .EUt(480)
    .buildAndRegister()

// Glowstone Nano-Particles
macerator.recipeBuilder()
    .inputs(ore('itemClayedGlowstone'))
    .outputs(item('enderio:block_holier_fog'))
    .duration(56)
    .EUt(480)
    .buildAndRegister()

// Glowstone Nano-Particles

// Owl Egg

// Grainy Capacitor
