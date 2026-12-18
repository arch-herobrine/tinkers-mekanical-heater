package dev.archthefile.tmekheater.client;

import dev.archthefile.tmekheater.TinkersMekanicalHeater;
import dev.archthefile.tmekheater.client.gui.GuiMechanicalHeater;
import dev.archthefile.tmekheater.registry.TMekHeaterContainerTypes;
import mekanism.client.ClientRegistrationUtil;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(modid = TinkersMekanicalHeater.MODID ,value = Dist.CLIENT ,bus = Mod.EventBusSubscriber.Bus.MOD)
public class TMekHeaterClientRegistration {
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void registerContainers(RegisterEvent event) {
        event.register(Registries.MENU, helper -> {
            ClientRegistrationUtil.registerScreen(TMekHeaterContainerTypes.MECHANICAL_HEATER, GuiMechanicalHeater::new);
        });
    }
}
