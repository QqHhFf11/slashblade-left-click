package com.qhf.leftsb;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

import static com.qhf.leftsb.SBCompat.isSlashBlade;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = SlashBladeLeftClick.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = SlashBladeLeftClick.MODID, value = Dist.CLIENT)
public class SlashBladeLeftClickClient {
    public SlashBladeLeftClickClient(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void reverseInputPre(InputEvent.MouseButton.Pre event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (player == null || mc.gameMode == null || mc.screen != null || !mc.isWindowActive()) return;

        if (!isSlashBlade(player)) return;

        if (!(event.getButton()==0)) return;

        if (player.isUsingItem()
                && player.getUsedItemHand() == InteractionHand.OFF_HAND) {
            return;
        }

        if(event.getAction()== GLFW.GLFW_PRESS) {
            mc.gameMode.useItem(player, InteractionHand.MAIN_HAND);
            //KeyMapping.set(mc.options.keyUse.getKey(), true);
            if(mc.options.keyAttack.isDown())SyntheticUseState.setDown(mc.options.keyUse, true);
        }else if(event.getAction()==GLFW.GLFW_RELEASE){
            mc.gameMode.releaseUsingItem(player);
            //KeyMapping.set(mc.options.keyUse.getKey(), false);
            if(mc.options.keyAttack.isDown())SyntheticUseState.setDown(mc.options.keyUse, false);
        }
    }

    @SubscribeEvent
    public static void reverseInputPost(InputEvent.MouseButton.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (player == null || mc.gameMode == null || mc.screen != null || !mc.isWindowActive()) return;

        if (!isSlashBlade(player)) return;

        if (!(event.getButton()==0)) return;

        if (player.isUsingItem()
                && player.getUsedItemHand() == InteractionHand.OFF_HAND) {
            return;
        }

        if(event.getAction() == GLFW.GLFW_PRESS) {
            if(mc.options.keyAttack.isDown())SyntheticUseState.setDown(mc.options.keyUse, true);
        }else if(event.getAction()==GLFW.GLFW_RELEASE){
            if(mc.options.keyAttack.isDown())SyntheticUseState.setDown(mc.options.keyUse, false);
        }
    }
}
