package org.fuuny.minecoin.event

import net.minecraft.network.chat.Component
import net.neoforged.neoforge.event.entity.player.PlayerEvent

object mineCoinEvent{
    fun onLoggedIn(event: PlayerEvent.PlayerLoggedInEvent){
        val player = event.entity
        player.sendSystemMessage(Component.translatable("chat.minecoin.welcome"))
    }
}