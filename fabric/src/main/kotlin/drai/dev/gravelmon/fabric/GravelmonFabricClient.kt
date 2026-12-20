package drai.dev.gravelmon.fabric

import drai.dev.gravelmon.registries.GravelmonBlocks
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap
import net.minecraft.client.renderer.RenderType

/**
 * The Poke Ball descriptions are shown by Gravel's Extended Battles on both loaders (its `GravelmonTooltipGenerator`); a handler here, on
 * Fabric only, showed each line twice there.
 */
class GravelmonFabricClient : ClientModInitializer {
    override fun onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(GravelmonBlocks.ORANGE_APRICORN, RenderType.cutout())
        BlockRenderLayerMap.INSTANCE.putBlock(GravelmonBlocks.PURPLE_APRICORN, RenderType.cutout())
        BlockRenderLayerMap.INSTANCE.putBlock(GravelmonBlocks.ORANGE_APRICORN_SAPLING, RenderType.cutout())
        BlockRenderLayerMap.INSTANCE.putBlock(GravelmonBlocks.PURPLE_APRICORN_SAPLING, RenderType.cutout())
    }
}
