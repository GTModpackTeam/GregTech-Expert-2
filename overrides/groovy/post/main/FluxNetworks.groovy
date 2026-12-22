if (!isLoaded('fluxnetworks')) return

////////////////////////////////////////
// Items
////////////////////////////////////////
// Flux

// Flux Core

// Flux Configurator
mods.minecraft.crafting.removeByOutput(item('fluxnetworks:fluxconfigurator'))
mods.minecraft.crafting.shapedBuilder()
    .output(item('fluxnetworks:fluxconfigurator'))
    .shape([
        [null, item('appliedenergistics2:material', 45), metaitem('quantumeye')],
        [null, metaitem('stickDarkSteel'), item('appliedenergistics2:material', 45)],
        [metaitem('stickDarkSteel'), null, null],
    ])
    .register()

////////////////////////////////////////
// Blocks
////////////////////////////////////////
// Flux Block

// Flux Plug
mods.minecraft.crafting.removeByOutput(item('fluxnetworks:fluxplug'))
assembler.recipeBuilder()
    .circuitMeta(4)
    .inputs(
        metaitem('emitter.ev') * 2,
        metaitem('sensor.ev') * 2,
        metaitem('cover.digital.wireless'),
        item('appliedenergistics2:smooth_sky_stone_block')
    )
    .outputs(item('fluxnetworks:fluxplug'))
    .duration(200)
    .EUt(30720)
    .buildAndRegister()

// Flux Point
mods.minecraft.crafting.removeByOutput(item('fluxnetworks:fluxpoint'))
assembler.recipeBuilder()
    .circuitMeta(6)
    .inputs(
        metaitem('emitter.ev') * 2,
        metaitem('sensor.ev') * 2,
        metaitem('cover.digital.wireless'),
        item('appliedenergistics2:smooth_sky_stone_block')
    )
    .outputs(item('fluxnetworks:fluxpoint'))
    .duration(200)
    .EUt(30720)
    .buildAndRegister()

// Flux Controller
mods.minecraft.crafting.removeByOutput(item('fluxnetworks:fluxcontroller'))
assembler.recipeBuilder()
    .circuitMeta(8)
    .inputs(
        metaitem('emitter.ev') * 2,
        metaitem('sensor.ev') * 2,
        metaitem('cover.digital.wireless') * 4,
        item('gregtech:transparent_casing', 2) * 4,
        item('appliedenergistics2:smooth_sky_stone_block')
    )
    .outputs(item('fluxnetworks:fluxcontroller'))
    .duration(200)
    .EUt(30720)
    .buildAndRegister()

// Flux Storage

// Herculean Flux Storage

// Gargantuan Flux Storage
