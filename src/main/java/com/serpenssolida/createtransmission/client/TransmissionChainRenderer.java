package com.serpenssolida.createtransmission.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.serpenssolida.createtransmission.content.chain.AbstractTransmissionChainBlock;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainBlockEntity;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers.ChainConnection;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers.ChainDirection;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers.ConnectionType;
import com.zurrtum.create.client.catnip.animation.AnimationTickHolder;
import com.zurrtum.create.client.catnip.render.CachedBuffers;
import com.zurrtum.create.client.catnip.render.SpriteShiftEntry;
import com.zurrtum.create.client.catnip.render.SuperByteBuffer;
import com.zurrtum.create.client.catnip.render.SuperByteBufferRenderState;
import com.zurrtum.create.client.content.kinetics.base.KineticBlockEntityRenderer;
import com.zurrtum.create.client.flywheel.api.visualization.VisualizationManager;
import com.zurrtum.create.client.flywheel.lib.model.baked.PartialModel;
import com.zurrtum.create.client.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Draws the chain and its shafts where Flywheel does not, such as in Ponder scenes.
 */
public class TransmissionChainRenderer implements BlockEntityRenderer<TransmissionChainBlockEntity, TransmissionChainRenderer.State>
{
	public TransmissionChainRenderer(BlockEntityRendererProvider.Context context) {}

	@Override
	public State createRenderState()
	{
		return new State();
	}

	@Override
	public void extractRenderState(TransmissionChainBlockEntity be, State state, float partialTicks, Vec3 cameraPos, @Nullable CrumblingOverlay crumblingOverlay)
	{
		state.parts.clear();
		Level level = be.getLevel();

		if (VisualizationManager.supportsVisualization(level) || !(be.getBlockState().getBlock() instanceof AbstractTransmissionChainBlock))
			return;

		SmartBlockEntityRenderer.extractBase(level, be, state, crumblingOverlay);
		CardinalLighting lighting = SmartBlockEntityRenderer.getCardinalLighting(level);
		BlockState blockState = be.getBlockState();
		ChainConnection connection = AbstractTransmissionChainBlock.getConnection(blockState);
		Direction facing = blockState.getValue(AbstractTransmissionChainBlock.FACING);

		state.parts.add(chain(be, state, lighting, connection, facing));

		if (connection.type() == ConnectionType.BELT)
			state.parts.add(shaft(be, state, lighting, ChainDirection.of(facing).getDirectionFromSide(connection.side())));

		state.parts.add(shaft(be, state, lighting, facing));
	}

	private SuperByteBufferRenderState shaft(TransmissionChainBlockEntity be, State state, CardinalLighting lighting, Direction direction)
	{
		Direction.Axis axis = direction.getAxis();
		float angle = KineticBlockEntityRenderer.getAngleForBe(be, be.getBlockPos(), axis) * be.getRotationSpeedModifier(direction);

		SuperByteBuffer buffer = CachedBuffers.partial(CTModels.CHAIN_SHAFT, be.getBlockState());
		buffer.rotateCentered(angle, axis);
		buffer.rotateCentered(TransmissionChainHelpers.getBlockRotation(direction.getOpposite()));

		return buffer.cardinalLighting(lighting)
					 .light(state.lightCoords)
					 .color(KineticBlockEntityRenderer.getTintColor(be))
					 .extractRenderState();
	}

	private SuperByteBufferRenderState chain(TransmissionChainBlockEntity be, State state, CardinalLighting lighting, ChainConnection connection, Direction facing)
	{
		SuperByteBuffer buffer = CachedBuffers.partial(getChainModel(connection.type()), be.getBlockState());
		SpriteShiftEntry spriteShift = CTSpriteShifts.CHAIN;

		//Texture scroll.
		float speed = getChainRotationalSpeed(facing, be.getSpeed()) * be.getRotationSpeedModifier(facing);

		if (speed != 0)
		{
			float spriteSize = spriteShift.getTarget().getV1() - spriteShift.getTarget().getV0();
			double scroll = speed * AnimationTickHolder.getRenderTime(be.getLevel()) / (31.5 * 16);
			scroll = scroll - Math.floor(scroll);
			buffer.shiftUVScrolling(spriteShift, (float) (scroll * spriteSize * 0.5f));
		}

		//Rotate the model.
		buffer.rotateCentered(TransmissionChainHelpers.getRotation(be));

		return buffer.cardinalLighting(lighting).light(state.lightCoords).extractRenderState();
	}

	@Override
	public void submit(State state, PoseStack matrices, SubmitNodeCollector queue, CameraRenderState cameraState)
	{
		for (SuperByteBufferRenderState part : state.parts)
			part.submit(matrices, queue);
	}

	static PartialModel getChainModel(ConnectionType connectionType)
	{
		if (connectionType == ConnectionType.NONE)
			return CTModels.CHAIN;

		return connectionType == ConnectionType.CHAIN ? CTModels.CHAIN_CONNECTED : CTModels.CHAIN_BELT;
	}

	static float getChainRotationalSpeed(Direction direction, float speed)
	{
		return direction.getAxisDirection().getStep() * -speed * 0.415f;
	}

	public static class State extends BlockEntityRenderState
	{
		private final List<SuperByteBufferRenderState> parts = new ArrayList<>(3);
	}
}
