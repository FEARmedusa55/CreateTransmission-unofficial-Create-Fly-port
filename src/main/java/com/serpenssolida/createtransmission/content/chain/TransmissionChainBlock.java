package com.serpenssolida.createtransmission.content.chain;

import com.zurrtum.create.content.decoration.encasing.EncasableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class TransmissionChainBlock extends AbstractTransmissionChainBlock implements EncasableBlock
{

	public TransmissionChainBlock(Properties properties)
	{
		super(properties);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack item, BlockState state, Level world, BlockPos pos, Player player, InteractionHand interactionHand, BlockHitResult ray)
	{
		if (player.isShiftKeyDown() || !player.mayBuild())
			return InteractionResult.TRY_WITH_EMPTY_HAND;

		ItemStack heldItem = player.getItemInHand(interactionHand);
		InteractionResult result = tryEncase(state, world, pos, heldItem, player, interactionHand, ray);
		if (result.consumesAction())
			return result;

		return InteractionResult.TRY_WITH_EMPTY_HAND;
	}


}

