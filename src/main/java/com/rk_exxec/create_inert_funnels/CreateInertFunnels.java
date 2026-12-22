/*=====================================================================
Create: Inert Funnels
Adds a new filter type to select basin recipes based on input
Copyright (C) 2026  rk-exxec

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU Affero General Public License as
published by the Free Software Foundation, either version 3 of the
License, or (at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU Affero General Public License for more details.

You should have received a copy of the GNU Affero General Public License
along with this program.  If not, see <https://www.gnu.org/licenses/>.
=====================================================================*/


package com.rk_exxec.create_inert_funnels;

import com.mojang.logging.LogUtils;
import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.rk_exxec.create_inert_funnels.mixins.BlockEntityTypeMixin;
import net.createmod.catnip.lang.FontHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.List;
import java.util.Set;



// The value here should match an entry in the META-INF/mods.toml file
@Mod(CreateInertFunnels.MODID)
public class CreateInertFunnels
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "create_inert_funnels";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID)
		.defaultCreativeTab((ResourceKey<CreativeModeTab>) AllCreativeModeTabs.BASE_CREATIVE_TAB.getKey())
		.setTooltipModifierFactory(item ->
			new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
				.andThen(TooltipModifier.mapNull(KineticStats.create(item)))
		);

    public CreateInertFunnels(IEventBus modEventBus, ModContainer container)
    {
        modEventBus.addListener(CreateInertFunnels::commonSetup);
        REGISTRATE.registerEventListeners(modEventBus);
        InertBlocks.register();
//        MyItems.register();
//        MyDataComponents.register(modEventBus);
//        MyMenuTypes.register();
//        MyPackets.register();

    }

    private static void commonSetup(FMLCommonSetupEvent event)
    {
        event.enqueueWork(() -> {
            BlockEntityTypeMixin funnelType =
                    (BlockEntityTypeMixin) (Object) AllBlockEntityTypes.FUNNEL.get();
            Set<Block> validBlocks = new HashSet<>(funnelType.create_inert_funnels$getValidBlocks());
            validBlocks.addAll(List.of(
                    InertBlocks.ANDESITE_FUNNEL_INERT.get(),
                    InertBlocks.ANDESITE_BELT_FUNNEL_INERT.get(),
                    InertBlocks.BRASS_FUNNEL_INERT.get(),
                    InertBlocks.BRASS_BELT_FUNNEL_INERT.get()
            ));
            funnelType.create_inert_funnels$setValidBlocks(Set.copyOf(validBlocks));
        });
        LOGGER.info("Create: Inert Funnels: Green wave for your items!");
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
    public static CreateRegistrate getRegistrate(){
        return REGISTRATE;
    }
}
