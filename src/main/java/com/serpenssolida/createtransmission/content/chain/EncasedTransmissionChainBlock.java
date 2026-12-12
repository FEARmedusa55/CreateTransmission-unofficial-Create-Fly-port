package com.serpenssolida.createtransmission.content.chain;


import com.serpenssolida.createtransmission.CTBlocks;
import com.zurrtum.create.AllBlocks;
import com.zurrtum.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.zurrtum.create.content.decoration.encasing.EncasedBlock;
import com.zurrtum.create.content.kinetics.base.KineticBlockEntity;
import com.zurrtum.create.content.schematics.requirement.ItemRequirement;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;


public class EncasedTransmissionChainBlock extends AbstractTransmissionChainBlock implements EncasedBlock, SpecialBlockItemRequirement
{
	private final Block casing;

	public EncasedTransmissionChainBlock(Properties properties, Block casing)
	{
		super(properties);
		this.casing = casing;
	}

	public static EncasedTransmissionChainBlock getAndesite(Properties properties)
	{
		return new EncasedTransmissionChainBlock(properties, AllBlocks.ANDESITE_CASING);
	}

	public static EncasedTransmissionChainBlock getBrass(Properties properties)
	{
		return new EncasedTransmissionChainBlock(properties, AllBlocks.BRASS_CASING);
	}

	@Override
	public InteractionResult onSneakWrenched(BlockState state, UseOnContext context)
	{
		if (context.getLevel().isClientSide())
			return InteractionResult.SUCCESS;

		BlockState newState = CTBlocks.TRANSMISSION_CHAIN.defaultBlockState()
														 .setValue(FACING, state.getValue(FACING))
														 .setValue(CONNECTION_TYPE, state.getValue(CONNECTION_TYPE))
														 .setValue(CONNECTION_SIDE, state.getValue(CONNECTION_SIDE))
														 .setValue(WATERLOGGED, state.getValue(WATERLOGGED));

		context.getLevel().levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, context.getClickedPos(), Block.getId(state));
		KineticBlockEntity.switchToBlockState(context.getLevel(), context.getClickedPos(), newState);
		return InteractionResult.SUCCESS;
	}

	@Override
	public Block getCasing()
	{
		return casing;
	}

	@Override
	public void handleEncasing(BlockState state, Level level, BlockPos pos, ItemStack heldItem, Player player, InteractionHand hand, BlockHitResult ray)
	{
		BlockState newState = defaultBlockState()
				.setValue(FACING, state.getValue(FACING))
				.setValue(CONNECTION_TYPE, state.getValue(CONNECTION_TYPE))
				.setValue(CONNECTION_SIDE, state.getValue(CONNECTION_SIDE))
				.setValue(WATERLOGGED, state.getValue(WATERLOGGED));

		KineticBlockEntity.switchToBlockState(level, pos, newState);
	}

	@Override
	public ItemRequirement getRequiredItems(BlockState state, BlockEntity blockEntity)
	{
		return ItemRequirement.of(CTBlocks.TRANSMISSION_CHAIN.defaultBlockState(), blockEntity);
	}

	@Override
	protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData)
	{
		return CTBlocks.TRANSMISSION_CHAIN.asItem().getDefaultInstance();
	}
}
