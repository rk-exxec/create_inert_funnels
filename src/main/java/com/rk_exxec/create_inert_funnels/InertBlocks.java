package com.rk_exxec.create_inert_funnels;

import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.logistics.funnel.FunnelItem;
import com.simibubi.create.content.logistics.funnel.FunnelMovementBehaviour;
import com.simibubi.create.foundation.block.render.ReducedDestroyEffects;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.material.MapColor;

import static com.simibubi.create.api.behaviour.movement.MovementBehaviour.movementBehaviour;
import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;

public class InertBlocks {
    private static final CreateRegistrate REGISTRATE = CreateInertFunnels.getRegistrate();

    static {
        REGISTRATE.setCreativeTab(AllCreativeModeTabs.BASE_CREATIVE_TAB);
    }

    public static final BlockEntry<InertAndesiteFunnelBlock> ANDESITE_FUNNEL_INERT =
            REGISTRATE.block("inert_andesite_funnel", InertAndesiteFunnelBlock::new)
                    .addLayer(() -> RenderType::cutoutMipped)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.STONE))
                    .transform(pickaxeOnly())
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .clientExtension(() -> () -> new ReducedDestroyEffects())
                    .onRegister(movementBehaviour(FunnelMovementBehaviour.andesite()))
                    .blockstate(new InertFunnelGenerator("inert_andesite", false)::generate)
                    .item(FunnelItem::new)
                    .tag(AllTags.AllItemTags.CONTRAPTION_CONTROLLED.tag)
                    .model(InertFunnelGenerator.itemModel("inert_andesite"))
                    .build()
                    .register();

    public static final BlockEntry<InertBeltFunnelBlock> ANDESITE_BELT_FUNNEL_INERT =
            REGISTRATE.block("inert_andesite_belt_funnel", p -> new InertBeltFunnelBlock(InertBlocks.ANDESITE_FUNNEL_INERT, p))
                    .addLayer(() -> RenderType::cutoutMipped)
                    .initialProperties(SharedProperties::stone)
                    .properties(p -> p.mapColor(MapColor.STONE))
                    .transform(pickaxeOnly())
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .clientExtension(() -> () -> new ReducedDestroyEffects())
                    .blockstate(new InertBeltFunnelGenerator("inert_andesite")::generate)
                    .loot((p, b) -> p.dropOther(b, ANDESITE_FUNNEL_INERT.get()))
                    .register();

    public static final BlockEntry<InertBrassFunnelBlock> BRASS_FUNNEL_INERT =
            REGISTRATE.block("inert_brass_funnel", InertBrassFunnelBlock::new)
                    .addLayer(() -> RenderType::cutoutMipped)
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.mapColor(MapColor.TERRACOTTA_YELLOW))
                    .transform(pickaxeOnly())
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .clientExtension(() -> () -> new ReducedDestroyEffects())
                    .onRegister(movementBehaviour(FunnelMovementBehaviour.brass()))
                    .blockstate(new InertFunnelGenerator("inert_brass", true)::generate)
                    .item(FunnelItem::new)
                    .tag(AllTags.AllItemTags.CONTRAPTION_CONTROLLED.tag)
                    .model(InertFunnelGenerator.itemModel("inert_brass"))
                    .build()
                    .register();

    public static final BlockEntry<InertBeltFunnelBlock> BRASS_BELT_FUNNEL_INERT =
            REGISTRATE.block("inert_brass_belt_funnel", p -> new InertBeltFunnelBlock(InertBlocks.BRASS_FUNNEL_INERT, p))
                    .addLayer(() -> RenderType::cutoutMipped)
                    .initialProperties(SharedProperties::softMetal)
                    .properties(p -> p.mapColor(MapColor.TERRACOTTA_YELLOW))
                    .transform(pickaxeOnly())
                    .tag(AllTags.AllBlockTags.SAFE_NBT.tag)
                    .clientExtension(() -> () -> new ReducedDestroyEffects())
                    .blockstate(new InertBeltFunnelGenerator("inert_brass")::generate)
                    .loot((p, b) -> p.dropOther(b, BRASS_FUNNEL_INERT.get()))
                    .register();

    // Load this class

    public static void register() {
    }

}
