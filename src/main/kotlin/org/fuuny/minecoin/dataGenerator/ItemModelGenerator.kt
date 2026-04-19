package org.fuuny.minecoin.dataGenerator

import net.minecraft.data.PackOutput
import net.neoforged.neoforge.client.model.generators.ItemModelProvider
import net.neoforged.neoforge.common.data.ExistingFileHelper
import org.fuuny.minecoin.Minecoin
import org.fuuny.minecoin.items.ModItems

class ItemModelGenerator(
    output: PackOutput,
    existingFileHelper: ExistingFileHelper
) : ItemModelProvider(output, Minecoin.ID, existingFileHelper) {

    override fun registerModels() {
        // 为 rainbow_apple 生成基本物品模型（使用 item/generated 父模型 + 同名纹理）
        // 这会自动生成 assets/minecoin/models/item/rainbow_apple.json
        // 纹理路径为 assets/minecoin/textures/item/rainbow_apple.png
        basicItem(ModItems.RAINBOW_APPLE.get())
    }
}
