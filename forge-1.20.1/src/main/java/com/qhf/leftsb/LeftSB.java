package com.qhf.leftsb;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;

import static com.qhf.leftsb.SlashBladeCompat.isSlashBlade;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(LeftSB.MODID)
@Mod.EventBusSubscriber(Dist.CLIENT)
public class LeftSB {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "leftsb";

    public LeftSB()
    {
        MinecraftForge.EVENT_BUS.register(this);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
            ClientConfigScreen.register();
        }
    }

    @SubscribeEvent
    public void reverseInput(InputEvent.MouseButton event) {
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
}
