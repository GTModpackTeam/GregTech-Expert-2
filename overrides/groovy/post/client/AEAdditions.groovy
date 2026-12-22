// side: client

import static post.classes.Common.*

mods.jei.ingredient.hide(item('aeadditions:terminal.universal.wireless'))
mods.jei.ingredient.hide(item('aeadditions:terminal.fluid.wireless'))
mods.jei.ingredient.hide(item('aeadditions:certustank'))
mods.jei.ingredient.hide(item('aeadditions:gas_interface'))
mods.jei.ingredient.hide(item('aeadditions:part.base', 2))

////////////////////////////////////////
itemsOf('aeadditions').each { stack ->
    if (stack.displayName.contains('ME Fluid Pattern')) mods.jei.ingredient.hide(stack)
}
