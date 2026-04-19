package org.fuuny.minecoin.items

import net.minecraft.world.food.FoodProperties
import net.neoforged.neoforge.registries.DeferredRegister
import net.minecraft.world.item.Item
import org.fuuny.minecoin.Minecoin

object ModItems {
    val ITEMS = DeferredRegister.createItems(Minecoin.ID)

    val RAINBOW_APPLE = ITEMS.register("rainbow_apple") { name ->
        Item(
            Item.Properties()
                .food(
                    FoodProperties.Builder()
                        .nutrition(6)       // 恢复的饥饿值（鸡腿图标），每个图标=2点
                        .saturationModifier(0.8f) // 饱和度修正
                        .alwaysEdible()  // 可选：即使不饿也能吃
                        .build()
                )
        )
    }
}
