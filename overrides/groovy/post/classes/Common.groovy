import net.minecraft.item.ItemStack
import net.minecraftforge.fml.common.Loader
import net.minecraftforge.fml.common.registry.ForgeRegistries

/**
 * Utility functions shared across GregTech Expert 2 GroovyScript files.
 */
class Common {

    /**
     * Collects every registered item belonging to the given mod as meta-0 ItemStacks.
     * Returns an empty list when the mod is not loaded, so callers can iterate unconditionally.
     *
     * @param modid the namespace to filter registered items by
     */
    static List<ItemStack> itemsOf(String modid) {
        if (!Loader.isModLoaded(modid)) return []

        // Work from registry keys only: calling anything on every Item instance makes Groovy build a
        // MetaClass for foreign classes, and on a dedicated server that can fail for item blocks
        // whose tooltip code references client-only classes (e.g. bdlib's ItemBlockKeepData),
        // aborting the whole script loader.
        return ForgeRegistries.ITEMS.getKeys()
            .findAll { key -> key.getNamespace() == modid }
            .collect { key -> new ItemStack(ForgeRegistries.ITEMS.getValue(key), 1, 0) }
    }

}
