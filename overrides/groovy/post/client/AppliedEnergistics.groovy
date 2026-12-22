// side: client

import static post.classes.Common.*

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

itemsOf('appliedenergistics2').each { stack ->
    if (stack.displayName.contains('Cable Facade')) mods.jei.ingredient.hide(stack)
    if (stack.displayName.contains('Paint Ball')) mods.jei.ingredient.hide(stack)
}
