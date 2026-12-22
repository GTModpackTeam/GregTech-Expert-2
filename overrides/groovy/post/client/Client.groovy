// side: client
package post.client

import net.minecraftforge.event.entity.player.ItemTooltipEvent
import net.minecraft.client.resources.I18n
import static post.classes.Common.*

////////////////////////////////////////
// Tooltips
////////////////////////////////////////
event_manager.listen { ItemTooltipEvent event ->
    def stack = event.itemStack
    if (stack == null || stack.isEmpty()) return

    def tooltip = event.toolTip
    def id = stack.item.registryName?.toString()
    if (id == null) return
    def meta = stack.itemDamage

    // AE2 P2P Tunnel
    if (id == 'appliedenergistics2:part') {
        switch (meta) {
            case 460: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_me.tooltip.1')); break
            case 461: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_redstone.tooltip.1')); break
            case 462: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_chest.tooltip.1')); break
            case 463: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_bucket.tooltip.1')); break
            case 467: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_torch.tooltip.1')); break
            case 469: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_conduit.tooltip.1')); break
            case 470: tooltip.add('§a' + I18n.format('modpack.ae2.p2p_gtceu.tooltip.1')); break
        }
    // NAE2 P2P Interface Tunnel
    } else if (id == 'nae2:part' && meta == 1) {
        tooltip.add('§a' + I18n.format('modpack.nae2.p2p_interface.tooltip.1'))
    // AEAdditions Fluid Pattern
    } else if (id == 'aeadditions:pattern.fluid') {
        tooltip.add('§a' + I18n.format('modpack.aeadditions.fluid_pattern.tooltip.1'))
    // Mega Torch
    } else if (id == 'torchmaster:mega_torch' && meta == 0) {
        tooltip.add('§a' + I18n.format('modpack.torchmaster.mega_torch.tooltip.1'))
    // Feral Flare Lantern
    } else if (id == 'torchmaster:feral_flare_lantern') {
        tooltip.add('§a' + I18n.format('modpack.torchmaster.lantern.tooltip.1'))
    // Elevator
    } else if (id.startsWith('elevatorid:elevator_') && !id.endsWith('_black')) {
        tooltip.add('§a' + I18n.format('modpack.elevator.tooltip.1'))
    // Fluid Tank
    } else if (id == 'enderio:block_tank') {
        tooltip.add('§a' + I18n.format('modpack.enderio.tank.tooltip.1'))
    }
}

////////////////////////////////////////
// JEI
////////////////////////////////////////

// ---- AE2FluidCraftingRework.groovy ----
mods.jei.ingredient.hide(item('ae2fc:fluid_pattern_encoder'))
mods.jei.ingredient.hide(item('ae2fc:ingredient_buffer'))
mods.jei.ingredient.hide(item('ae2fc:large_ingredient_buffer'))

// ---- AE2Sutff.groovy ----
mods.jei.ingredient.hide(item('ae2stuff:grower'))
mods.jei.ingredient.hide(item('ae2stuff:inscriber'))

// ---- AEAdditions.groovy ----
mods.jei.ingredient.hide(item('aeadditions:terminal.universal.wireless'))
mods.jei.ingredient.hide(item('aeadditions:terminal.fluid.wireless'))
mods.jei.ingredient.hide(item('aeadditions:certustank'))
mods.jei.ingredient.hide(item('aeadditions:gas_interface'))
mods.jei.ingredient.hide(item('aeadditions:part.base', 2))

// ---- AppliedEnergistics.groovy ----
mods.jei.category.hideCategory('appliedenergistics2.grinder')
mods.jei.category.hideCategory('appliedenergistics2.inscriber')
mods.jei.ingredient.hide(item('appliedenergistics2:material', 2))
mods.jei.ingredient.hide(item('appliedenergistics2:material', 3))
mods.jei.ingredient.hide(item('appliedenergistics2:material', 8))
mods.jei.ingredient.hide(item('appliedenergistics2:material', 46))
mods.jei.ingredient.hide(item('appliedenergistics2:material', 49))
mods.jei.ingredient.hide(item('appliedenergistics2:material', 51))
mods.jei.ingredient.hide(item('appliedenergistics2:material', 40))
mods.jei.ingredient.hide(item('appliedenergistics2:creative_storage_cell'))
mods.jei.ingredient.hide(item('appliedenergistics2:color_applicator'))
mods.jei.ingredient.hide(item('appliedenergistics2:material'))
mods.jei.ingredient.hide(item('appliedenergistics2:charger'))

// ---- CompactMachines.groovy ----
mods.jei.category.hideCategory('compactmachines3.MultiblockMiniaturization')
mods.jei.ingredient.hide(item('compactmachines3:fieldprojector'))

// ---- DankNull.groovy ----
mods.jei.ingredient.hide(item('danknull:dank_null_panel_0'))
mods.jei.ingredient.hide(item('danknull:dank_null_panel_1'))
mods.jei.ingredient.hide(item('danknull:dank_null_panel_2'))
mods.jei.ingredient.hide(item('danknull:dank_null_panel_3'))
mods.jei.ingredient.hide(item('danknull:dank_null_panel_4'))
mods.jei.ingredient.hide(item('danknull:dank_null_panel_5'))
mods.jei.ingredient.hide(item('danknull:dank_null_6'))

// ---- DraconicEvolution.groovy ----
mods.jei.category.hideCategory('DraconicEvolution.Fusion')

// ---- FluxNetworks.groovy ----
mods.jei.ingredient.hide(item('fluxnetworks:flux'))
mods.jei.ingredient.hide(item('fluxnetworks:fluxcore'))
mods.jei.ingredient.hide(item('fluxnetworks:fluxblock'))
mods.jei.ingredient.hide(item('fluxnetworks:fluxstorage'))
mods.jei.ingredient.hide(item('fluxnetworks:herculeanfluxstorage'))
mods.jei.ingredient.hide(item('fluxnetworks:gargantuanfluxstorage'))

// ---- ForgeMicroblocks.groovy ----
mods.jei.ingredient.hide(item('microblockcbe:stone_rod'))

// ---- LazyAE2.groovy ----
mods.jei.category.hideCategory('threng.agg')
mods.jei.category.hideCategory('threng.purify')
mods.jei.category.hideCategory('threng.etch')
mods.jei.category.hideCategory('threng.energize')
mods.jei.ingredient.hide(item('threng:material'))
mods.jei.ingredient.hide(item('threng:material', 1))
mods.jei.ingredient.hide(item('threng:material', 2))
mods.jei.ingredient.hide(item('threng:material', 3))
mods.jei.ingredient.hide(item('threng:material', 4))
mods.jei.ingredient.hide(item('threng:material', 5))
mods.jei.ingredient.hide(item('threng:material', 6))
mods.jei.ingredient.hide(item('threng:material', 7))
mods.jei.ingredient.hide(item('threng:material', 8))
mods.jei.ingredient.hide(item('threng:material', 9))
mods.jei.ingredient.hide(item('threng:material', 10))
mods.jei.ingredient.hide(item('threng:material', 11))
mods.jei.ingredient.hide(item('threng:material', 12))
mods.jei.ingredient.hide(item('threng:material', 13))
mods.jei.ingredient.hide(item('threng:material', 14))
mods.jei.ingredient.hide(item('threng:machine'))
mods.jei.ingredient.hide(item('threng:machine', 1))
mods.jei.ingredient.hide(item('threng:machine', 2))
mods.jei.ingredient.hide(item('threng:machine', 5))

// ---- NAE2.groovy ----
mods.jei.ingredient.hide(item('nae2:material', 1))
mods.jei.ingredient.hide(item('nae2:material', 2))
mods.jei.ingredient.hide(item('nae2:material', 3))
mods.jei.ingredient.hide(item('nae2:material', 4))
mods.jei.ingredient.hide(item('nae2:material', 5))
mods.jei.ingredient.hide(item('nae2:material', 6))
mods.jei.ingredient.hide(item('nae2:material', 7))
mods.jei.ingredient.hide(item('nae2:material', 8))
mods.jei.ingredient.hide(item('nae2:storage_cell_256k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_1024k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_4096k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_16384k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_fluid_256k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_fluid_1024k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_fluid_4096k'))
mods.jei.ingredient.hide(item('nae2:storage_cell_fluid_16384k'))

// ---- OpenComputers.groovy ----
mods.jei.ingredient.hide(item('opencomputers:material', 4))

// ---- ProjectRed.groovy ----
mods.jei.ingredient.hide(item('projectred-core:resource_item', 105))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 250))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 300))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 301))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 312))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 342))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 100))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 101))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 102))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 103))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 104))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 200))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 201))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 202))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 251))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 252))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 420))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 421))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 410))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 400))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 401))
mods.jei.ingredient.hide(item('projectred-core:resource_item', 402))

// ---- TorchMaster.groovy ----
mods.jei.ingredient.hide(item('torchmaster:mega_torch', 1))

// ---- UtilityWorlds.groovy ----
mods.jei.ingredient.hide(item('utilityworlds:portal_mining'))

// ---- WRCBE.groovy ----
mods.jei.ingredient.hide(item('wrcbe:material', 0))
mods.jei.ingredient.hide(item('wrcbe:rep'))

// ---- eio/A_Machines.groovy ----
mods.jei.ingredient.hide(item('enderio:block_detector_block'))
mods.jei.ingredient.hide(item('enderio:block_detector_block_silent'))
mods.jei.ingredient.hide(item('enderio:block_power_monitor'))
mods.jei.ingredient.hide(item('enderio:block_advanced_power_monitor'))
mods.jei.ingredient.hide(item('enderio:block_simple_furnace'))
mods.jei.ingredient.hide(item('enderio:block_simple_alloy_smelter'))
mods.jei.ingredient.hide(item('enderio:block_alloy_smelter'))
mods.jei.ingredient.hide(item('enderio:block_enhanced_alloy_smelter'))
mods.jei.ingredient.hide(item('enderio:block_buffer', 32767))
mods.jei.ingredient.hide(item('enderio:block_farm_station'))
mods.jei.ingredient.hide(item('enderio:block_combustion_generator'))
mods.jei.ingredient.hide(item('enderio:block_enhanced_combustion_generator'))
mods.jei.ingredient.hide(item('enderio:block_simple_stirling_generator'))
mods.jei.ingredient.hide(item('enderio:block_stirling_generator'))
mods.jei.ingredient.hide(item('enderio:block_lava_generator'))
mods.jei.ingredient.hide(item('enderio:block_reservoir'))
mods.jei.ingredient.hide(item('enderio:block_omni_reservoir'))
mods.jei.ingredient.hide(item('enderio:block_simple_sag_mill'))
mods.jei.ingredient.hide(item('enderio:block_sag_mill'))
mods.jei.ingredient.hide(item('enderio:block_enhanced_sag_mill'))
mods.jei.ingredient.hide(item('enderio:block_slice_and_splice'))
mods.jei.ingredient.hide(item('enderio:block_solar_panel', 32767))
mods.jei.ingredient.hide(item('enderio:block_soul_binder'))
mods.jei.ingredient.hide(item('enderio:block_powered_spawner'))
mods.jei.ingredient.hide(item('enderio:block_creative_spawner'))
mods.jei.ingredient.hide(item('enderio:block_vat'))
mods.jei.ingredient.hide(item('enderio:block_enhanced_vat'))
mods.jei.ingredient.hide(item('enderio:block_niard'))
mods.jei.ingredient.hide(item('enderio:block_simple_crafter'))

// ---- eio/B_Items.groovy ----
mods.jei.ingredient.hide(item('enderio:item_cold_fire_igniter'))
mods.jei.ingredient.hide(item('enderio:item_magnet'))
mods.jei.ingredient.hide(item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar']))
mods.jei.ingredient.hide(
    item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar', 'enderio:enabled' : 1 as byte])
)
mods.jei.ingredient.hide(item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar1']))
mods.jei.ingredient.hide(
    item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar1', 'enderio:enabled' : 1 as byte])
)
mods.jei.ingredient.hide(item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar2']))
mods.jei.ingredient.hide(
    item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar2', 'enderio:enabled' : 1 as byte])
)
mods.jei.ingredient.hide(item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar3']))
mods.jei.ingredient.hide(
    item('enderio:item_dark_steel_upgrade', 1).withNbt(['enderio:dsu' : 'enderiomachines:solar3', 'enderio:enabled' : 1 as byte])
)

// ---- eio/C_Materials.groovy ----
mods.jei.ingredient.hide(item('enderio:item_material', 69))
mods.jei.ingredient.hide(item('enderio:item_material', 2))
mods.jei.ingredient.hide(item('enderio:item_material', 68))
mods.jei.ingredient.hide(item('enderio:item_material', 3))
mods.jei.ingredient.hide(item('enderio:item_material', 5))
mods.jei.ingredient.hide(item('enderio:item_material', 8))
mods.jei.ingredient.hide(item('enderio:item_material', 9))
mods.jei.ingredient.hide(item('enderio:item_material', 10))
mods.jei.ingredient.hide(item('enderio:item_material', 11))
mods.jei.ingredient.hide(item('enderio:item_material', 12))
mods.jei.ingredient.hide(item('enderio:item_material', 13))
mods.jei.ingredient.hide(item('enderio:item_material', 73))
mods.jei.ingredient.hide(item('enderio:item_material', 21))
mods.jei.ingredient.hide(item('enderio:item_material', 22))
mods.jei.ingredient.hide(item('enderio:item_material', 23))
mods.jei.ingredient.hide(item('enderio:item_material', 24))
mods.jei.ingredient.hide(item('enderio:item_material', 25))
mods.jei.ingredient.hide(item('enderio:item_material', 26))
mods.jei.ingredient.hide(item('enderio:item_material', 27))
mods.jei.ingredient.hide(item('enderio:item_material', 28))
mods.jei.ingredient.hide(item('enderio:item_material', 29))
mods.jei.ingredient.hide(item('enderio:item_material', 31))
mods.jei.ingredient.hide(item('enderio:item_material', 32))
mods.jei.ingredient.hide(item('enderio:item_material', 33))
mods.jei.ingredient.hide(item('enderio:item_material', 61))
mods.jei.ingredient.hide(item('enderio:item_material', 74))
mods.jei.ingredient.hide(item('enderio:item_material', 76))
mods.jei.ingredient.hide(item('enderio:item_material', 62))
mods.jei.ingredient.hide(item('enderio:item_material', 63))
mods.jei.ingredient.hide(item('enderio:item_material', 64))
mods.jei.ingredient.hide(item('enderio:item_material', 70))
mods.jei.ingredient.hide(item('enderio:item_material', 72))
mods.jei.ingredient.hide(item('enderio:item_material', 71))
mods.jei.ingredient.hide(item('enderio:item_material', 75))
mods.jei.ingredient.hide(item('enderio:item_material', 78))
mods.jei.ingredient.hide(item('enderio:item_material', 79))
mods.jei.ingredient.hide(item('enderio:item_material', 80))
mods.jei.ingredient.hide(item('enderio:block_holy_fog'))
mods.jei.ingredient.hide(item('enderio:block_holier_fog'))
mods.jei.ingredient.hide(item('enderio:item_owl_egg'))
mods.jei.ingredient.hide(item('enderio:item_capacitor_grainy'))

// ---- eio/D_Blocks.groovy ----
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever5'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever10'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever30'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever60'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever300'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever5i'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever10i'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever30i'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever60i'))
mods.jei.ingredient.hide(item('enderio:block_self_resetting_lever300i'))
mods.jei.ingredient.hide(item('enderio:block_decoration1', 32767))
mods.jei.ingredient.hide(item('enderio:block_decoration2', 32767))
mods.jei.ingredient.hide(item('enderio:block_decoration3', 32767))
mods.jei.ingredient.hide(item('enderio:block_confusion_charge'))
mods.jei.ingredient.hide(item('enderio:block_concussion_charge'))
mods.jei.ingredient.hide(item('enderio:block_ender_charge'))
mods.jei.ingredient.hide(item('enderio:block_painted_pressure_plate', 32767))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 1))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 2))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 3))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 4))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 5))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 6))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 7))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 8))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 9))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 10))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 11))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 12))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 13))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 14))
mods.jei.ingredient.hide(item('enderio:block_fused_quartz', 15))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 1))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 2))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 3))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 4))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 5))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 6))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 7))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 8))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 9))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 10))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 11))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 12))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 13))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 14))
mods.jei.ingredient.hide(item('enderio:block_fused_glass', 15))
mods.jei.ingredient.hide(item('enderio:block_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_holy_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_unholy_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_pasture_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_pasture_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_pasture_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_pasture_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_pasture_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_pasture_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_holy_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_holy_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_holy_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_holy_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_holy_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_holy_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_unholy_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_unholy_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_unholy_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_unholy_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_unholy_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_unholy_dark_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_pasture_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_pasture_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_pasture_enlightened_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_pasture_enlightened_fused_glass', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_pasture_dark_fused_quartz', 32767))
mods.jei.ingredient.hide(item('enderio:block_not_pasture_dark_fused_glass', 32767))

////////////////////////////////////////
// EnderIO Materials
////////////////////////////////////////
// Mirrors the lists in post/main/eio/globals.groovy (keep in sync)
// Ball
def balls = [
    item('enderio:item_alloy_ball'),
    item('enderio:item_alloy_ball', 1),
    item('enderio:item_alloy_ball', 2),
    item('enderio:item_alloy_ball', 3),
    item('enderio:item_alloy_ball', 4),
    item('enderio:item_alloy_ball', 5),
    item('enderio:item_alloy_ball', 6),
    item('enderio:item_alloy_ball', 7),
    item('enderio:item_alloy_ball', 8),
    item('enderio:item_alloy_ball', 9),
    item('enderio:item_alloy_endergy_ball'),
    item('enderio:item_alloy_endergy_ball', 1),
    item('enderio:item_alloy_endergy_ball', 2),
    item('enderio:item_alloy_endergy_ball', 3),
    item('enderio:item_alloy_endergy_ball', 4),
    item('enderio:item_alloy_endergy_ball', 5),
    item('enderio:item_alloy_endergy_ball', 6),
    item('enderio:item_material', 57),
    item('enderio:item_material', 58),
    item('enderio:item_material', 59),
]

// Nugget
def nuggets = [
    item('enderio:item_alloy_nugget'),
    item('enderio:item_alloy_nugget', 1),
    item('enderio:item_alloy_nugget', 2),
    item('enderio:item_alloy_nugget', 3),
    item('enderio:item_alloy_nugget', 4),
    item('enderio:item_alloy_nugget', 5),
    item('enderio:item_alloy_nugget', 6),
    item('enderio:item_alloy_nugget', 7),
    item('enderio:item_alloy_nugget', 8),
    item('enderio:item_alloy_nugget', 9),
    item('enderio:item_alloy_endergy_nugget'),
    item('enderio:item_alloy_endergy_nugget', 1),
    item('enderio:item_alloy_endergy_nugget', 2),
    item('enderio:item_alloy_endergy_nugget', 3),
    item('enderio:item_alloy_endergy_nugget', 4),
    item('enderio:item_alloy_endergy_nugget', 5),
    item('enderio:item_alloy_endergy_nugget', 6),
]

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

// Block
def blocks = [
    item('enderio:block_alloy'),
    item('enderio:block_alloy', 1),
    item('enderio:block_alloy', 2),
    item('enderio:block_alloy', 3),
    item('enderio:block_alloy', 4),
    item('enderio:block_alloy', 5),
    item('enderio:block_alloy', 6),
    item('enderio:block_alloy', 7),
    item('enderio:block_alloy', 8),
    item('enderio:block_alloy', 9),
    item('enderio:block_alloy_endergy'),
    item('enderio:block_alloy_endergy', 1),
    item('enderio:block_alloy_endergy', 2),
    item('enderio:block_alloy_endergy', 3),
    item('enderio:block_alloy_endergy', 4),
    item('enderio:block_alloy_endergy', 5),
    item('enderio:block_alloy_endergy', 6),
]

balls.each { mods.jei.ingredient.hide(it) }
nuggets.each { mods.jei.ingredient.hide(it) }
ingots.each { mods.jei.ingredient.hide(it) }
blocks.each { mods.jei.ingredient.hide(it) }

////////////////////////////////////////
// AE Additions / Applied Energistics
////////////////////////////////////////
itemsOf('aeadditions').each { stack ->
    if (stack.displayName.contains('ME Fluid Pattern')) mods.jei.ingredient.hide(stack)
}

itemsOf('appliedenergistics2').each { stack ->
    if (stack.displayName.contains('Cable Facade')) mods.jei.ingredient.hide(stack)
    if (stack.displayName.contains('Paint Ball')) mods.jei.ingredient.hide(stack)
}
