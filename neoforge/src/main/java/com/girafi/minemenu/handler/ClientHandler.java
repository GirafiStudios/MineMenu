package com.girafi.minemenu.handler;

import com.girafi.minemenu.MineMenuCommon;
import com.girafi.minemenu.compat.controllable.ControllableCompat;
import com.girafi.minemenu.data.menu.MenuSession;
import com.girafi.minemenu.gui.RadialMenuScreen;
import net.minecraft.resources.Identifier;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
import net.neoforged.neoforge.common.NeoForge;

import java.util.Set;

public class ClientHandler {

    public static void setup(FMLClientSetupEvent setupEvent, ModContainer modContainer) {
        if (ModList.get().isLoaded("controllable")) {
            setupEvent.enqueueWork(ControllableCompat::init);
        }
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        NeoForge.EVENT_BUS.addListener(ClientHandler::hideHudLayers);

        MineMenuCommon.loadMenuJson(FMLPaths.GAMEDIR.get().toFile());
        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingIn event) -> MenuSession.onJoin());
        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> MenuSession.onLeave());
    }

    private static final Set<Identifier> BOTTOM_HUD_LAYERS = Set.of(
            VanillaHudLayers.HOTBAR,
            VanillaHudLayers.CONTEXTUAL_INFO_BAR_BACKGROUND,
            VanillaHudLayers.CONTEXTUAL_INFO_BAR,
            VanillaHudLayers.EXPERIENCE_LEVEL,
            VanillaHudLayers.PLAYER_HEALTH,
            VanillaHudLayers.ARMOR_LEVEL,
            VanillaHudLayers.FOOD_LEVEL,
            VanillaHudLayers.VEHICLE_HEALTH,
            VanillaHudLayers.AIR_LEVEL,
            VanillaHudLayers.SELECTED_ITEM_NAME,
            VanillaHudLayers.SPECTATOR_TOOLTIP
    );

    private static void hideHudLayers(RenderHudLayerEvent.Pre event) {
        if (RadialMenuScreen.active && event.getName().equals(VanillaHudLayers.CROSSHAIR)) {
            event.setCanceled(true);
        } else if (RadialMenuScreen.shouldHideHud() && BOTTOM_HUD_LAYERS.contains(event.getName())) {
            event.setCanceled(true);
        }
    }
}
