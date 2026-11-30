package de.dafuqs.spectrum.compat.create;

import com.simibubi.create.api.event.*;
import de.dafuqs.fractal.api.*;
import de.dafuqs.spectrum.api.item_group.*;
import de.dafuqs.spectrum.blocks.fluid.*;
import de.dafuqs.spectrum.blocks.gemstone.*;
import de.dafuqs.spectrum.compat.*;
import de.dafuqs.spectrum.registries.*;
import de.dafuqs.spectrum.registries.client.*;
import net.minecraft.client.renderer.*;
import net.minecraft.core.*;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.material.*;
import net.neoforged.bus.api.*;
import net.neoforged.fml.event.lifecycle.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.registries.*;
import org.jspecify.annotations.*;

import static de.dafuqs.spectrum.registries.SpectrumBlocks.*;
import static de.dafuqs.spectrum.registries.SpectrumItems.*;

public class CreateCompat extends SpectrumIntegrationPacks.ModIntegrationPack {

    public static DeferredItem<Item> PURE_BRASS = SpectrumItems.register("pure_brass", () -> new Item(IS.of()));
    public static DeferredBlock<SpectrumClusterBlock> SMALL_BRASS_BUD = SpectrumBlocks.register(cluster(blockWithItem("small_brass_bud", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).destroyTime(1.0f).mapColor(Blocks.ORANGE_CONCRETE.defaultMapColor()).requiresCorrectToolForDrops().noOcclusion(), SpectrumClusterBlock.GrowthStage.SMALL)), ModelTemplates.CROSS));
    public static DeferredBlock<SpectrumClusterBlock> LARGE_BRASS_BUD = SpectrumBlocks.register(cluster(blockWithItem("large_brass_bud", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.ofFullCopy(SMALL_BRASS_BUD.get()), SpectrumClusterBlock.GrowthStage.LARGE)), SpectrumModelTemplates.CRYSTALLARIEUM_FARMABLE));
    public static DeferredBlock<SpectrumClusterBlock> BRASS_CLUSTER = SpectrumBlocks.register(cluster(blockWithItem("brass_cluster", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.ofFullCopy(SMALL_BRASS_BUD.get()), SpectrumClusterBlock.GrowthStage.CLUSTER)), SpectrumModelTemplates.CRYSTALLARIEUM_FARMABLE));
    public static DeferredBlock<Block> PURE_BRASS_BLOCK = SpectrumBlocks.register(simple(blockWithItem("pure_brass_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK)))));

    public static DeferredItem<Item> PURE_ROSE_QUARTZ = SpectrumItems.register("pure_rose_quartz", () -> new Item(IS.of()));
    public static DeferredBlock<SpectrumClusterBlock> SMALL_ROSE_QUARTZ_BUD = SpectrumBlocks.register(cluster(blockWithItem("small_rose_quartz_bud", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).destroyTime(1.0f).mapColor(Blocks.RED_CONCRETE.defaultMapColor()).requiresCorrectToolForDrops().noOcclusion(), SpectrumClusterBlock.GrowthStage.SMALL)), ModelTemplates.CROSS));
    public static DeferredBlock<SpectrumClusterBlock> LARGE_ROSE_QUARTZ_BUD = SpectrumBlocks.register(cluster(blockWithItem("large_rose_quartz_bud", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.ofFullCopy(SMALL_ROSE_QUARTZ_BUD.get()), SpectrumClusterBlock.GrowthStage.LARGE)), SpectrumModelTemplates.CRYSTALLARIEUM_FARMABLE));
    public static DeferredBlock<SpectrumClusterBlock> ROSE_QUARTZ_CLUSTER = SpectrumBlocks.register(cluster(blockWithItem("rose_quartz_cluster", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.ofFullCopy(SMALL_ROSE_QUARTZ_BUD.get()), SpectrumClusterBlock.GrowthStage.CLUSTER)), SpectrumModelTemplates.CRYSTALLARIEUM_FARMABLE));
    public static DeferredBlock<Block> PURE_ROSE_QUARTZ_BLOCK = SpectrumBlocks.register(simple(blockWithItem("pure_rose_quartz_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_BLOCK)))));

    public static DeferredItem<Item> PURE_ZINC = SpectrumItems.register("pure_zinc", () -> new Item(IS.of()));
    public static DeferredBlock<SpectrumClusterBlock> SMALL_ZINC_BUD = SpectrumBlocks.register(cluster(blockWithItem("small_zinc_bud", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).destroyTime(1.0f).mapColor(Blocks.LIGHT_GRAY_CONCRETE.defaultMapColor()).requiresCorrectToolForDrops().noOcclusion(), SpectrumClusterBlock.GrowthStage.SMALL)), ModelTemplates.CROSS));
    public static DeferredBlock<SpectrumClusterBlock> LARGE_ZINC_BUD = SpectrumBlocks.register(cluster(blockWithItem("large_zinc_bud", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.ofFullCopy(SMALL_ZINC_BUD.get()), SpectrumClusterBlock.GrowthStage.LARGE)), SpectrumModelTemplates.CRYSTALLARIEUM_FARMABLE));
    public static DeferredBlock<SpectrumClusterBlock> ZINC_CLUSTER = SpectrumBlocks.register(cluster(blockWithItem("zinc_cluster", () -> new SpectrumClusterBlock(BlockBehaviour.Properties.ofFullCopy(SMALL_ZINC_BUD.get()), SpectrumClusterBlock.GrowthStage.CLUSTER)), SpectrumModelTemplates.CRYSTALLARIEUM_FARMABLE));
    public static DeferredBlock<Block> PURE_ZINC_BLOCK = SpectrumBlocks.register(simple(blockWithItem("pure_zinc_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)))));

    @Override
	public void register(IEventBus modBus) {
		NeoForge.EVENT_BUS.addListener(CreateCompat::addItemsToSubTabs);
		
		NeoForge.EVENT_BUS.addListener(CreateCompat::onPipeSpillCollision);
		NeoForge.EVENT_BUS.addListener(CreateCompat::onPipeFlowCollision);
	}
	
	@SubscribeEvent
	public static void addItemsToSubTabs(CreativeSubTabEvent event) {
		ResourceLocation subGroupId = event.subGroup().getIdentifier();
		
		if (subGroupId.equals(ItemGroupIDs.SUBTAB_PURE_RESOURCES)) {
            event.getItemDisplayBuilder().accept(PURE_BRASS);
            event.getItemDisplayBuilder().accept(SMALL_BRASS_BUD);
            event.getItemDisplayBuilder().accept(LARGE_BRASS_BUD);
            event.getItemDisplayBuilder().accept(BRASS_CLUSTER);
            event.getItemDisplayBuilder().accept(PURE_BRASS_BLOCK);

            event.getItemDisplayBuilder().accept(PURE_ROSE_QUARTZ);
            event.getItemDisplayBuilder().accept(SMALL_ROSE_QUARTZ_BUD);
            event.getItemDisplayBuilder().accept(LARGE_ROSE_QUARTZ_BUD);
            event.getItemDisplayBuilder().accept(ROSE_QUARTZ_CLUSTER);
            event.getItemDisplayBuilder().accept(PURE_ROSE_QUARTZ_BLOCK);

            event.getItemDisplayBuilder().accept(PURE_ZINC);
            event.getItemDisplayBuilder().accept(SMALL_ZINC_BUD);
            event.getItemDisplayBuilder().accept(LARGE_ZINC_BUD);
            event.getItemDisplayBuilder().accept(ZINC_CLUSTER);
            event.getItemDisplayBuilder().accept(PURE_ZINC_BLOCK);
		}
	}
	
	private static void onPipeFlowCollision(PipeCollisionEvent.Flow event) {
		var result = handleBidirectionalCollision(event.getLevel(), event.getFirstFluid(), event.getSecondFluid());
		if (result != null)
			event.setState(result);
	}
	
	private static void onPipeSpillCollision(PipeCollisionEvent.Spill event) {
		var result = handleBidirectionalCollision(event.getLevel(), event.getPipeFluid(), event.getWorldFluid());
		if (result != null)
			event.setState(result);
	}
	
	// NOTE: firstFluid and secondFluid are assumed to be not null without checking,
	// since the default Create event handlers for pipe collisions would throw a NullPointerException otherwise.
	private static @Nullable BlockState handleBidirectionalCollision(Level world, Fluid firstFluid, Fluid secondFluid) {
		final FluidState firstState = firstFluid.defaultFluidState();
		final FluidState secondState = secondFluid.defaultFluidState();
		
		// Handle fluid 1
		final BlockState result = spectrumFluidCollision(world, firstState, secondState);
		if (result != null) return result;
		
		// Handle fluid 2
		return spectrumFluidCollision(world, secondState, firstState);
	}
	
	private static @Nullable BlockState spectrumFluidCollision(Level world, FluidState state, FluidState otherState) {
		if (state.createLegacyBlock().getBlock() instanceof SpectrumFluidBlock spectrumFluid)
			return spectrumFluid.handleFluidCollision(world, state, otherState, Direction.DOWN);
		return null;
	}
	
	@Override
	public void registerClient(FMLClientSetupEvent event) {
		ItemBlockRenderTypes.setRenderLayer(SMALL_BRASS_BUD.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(LARGE_BRASS_BUD.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(BRASS_CLUSTER.get(), RenderType.cutout());

        ItemBlockRenderTypes.setRenderLayer(SMALL_ROSE_QUARTZ_BUD.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(LARGE_ROSE_QUARTZ_BUD.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ROSE_QUARTZ_CLUSTER.get(), RenderType.cutout());

        ItemBlockRenderTypes.setRenderLayer(SMALL_ZINC_BUD.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(LARGE_ZINC_BUD.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(ZINC_CLUSTER.get(), RenderType.cutout());
	}
	
}
