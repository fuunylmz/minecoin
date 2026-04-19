package org.fuuny.minecoin.dataGenerator

import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.LanguageProvider
import net.neoforged.neoforge.data.event.GatherDataEvent
import org.fuuny.minecoin.Minecoin

object DataGenerator{
    fun onGatherData(event: GatherDataEvent) {
        val gen = event.generator
        val packOutput = gen.packOutput
        val existingFileHelper = event.existingFileHelper
        gen.addProvider(event.includeClient(), EnglishLanguageProvider(packOutput))
        gen.addProvider(event.includeClient(), ChineseLanguageProvider(packOutput))
        gen.addProvider(event.includeClient(), ItemModelGenerator(packOutput, existingFileHelper))
    }
}
// 前三个参数分别是 Data Generator 本身，模组 ID，以及语言代码
// 语言代码对应语言文件的资源路径，此处为 minecoin:en_us
class EnglishLanguageProvider(output: PackOutput) : LanguageProvider(output, Minecoin.ID,"en_us") {
    override fun addTranslations(){
        this.add("chat.minecoin.welcome", "Deduct 1 to receive Hellfire");
        this.add("item.minecoin.rainbow_apple","rainbow apple")
    }
}

class ChineseLanguageProvider(output: PackOutput) : LanguageProvider(output, Minecoin.ID,"zh_cn") {
    override fun addTranslations(){
        this.add("chat.minecoin.welcome", "扣一送地狱火");
        this.add("item.minecoin.rainbow_apple", "炫彩苹果")

    }
}
