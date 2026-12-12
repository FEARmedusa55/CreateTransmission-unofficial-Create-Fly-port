package com.serpenssolida.createtransmission.client;

import com.serpenssolida.createtransmission.content.chain.AbstractTransmissionChainBlock;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainBlockEntity;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers.ChainConnection;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers.ChainDirection;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainHelpers.ConnectionType;
import com.zurrtum.create.client.catnip.render.SpriteShiftEntry;
import com.zurrtum.create.client.content.kinetics.base.KineticBlockEntityVisual;
import com.zurrtum.create.client.content.kinetics.base.RotatingInstance;
import com.zurrtum.create.client.content.kinetics.belt.BeltVisual;
import com.zurrtum.create.client.content.processing.burner.ScrollInstance;
import com.zurrtum.create.client.flywheel.api.instance.Instance;
import com.zurrtum.create.client.flywheel.api.instance.Instancer;
import com.zurrtum.create.client.flywheel.api.model.Model;
import com.zurrtum.create.client.flywheel.api.visualization.VisualizationContext;
import com.zurrtum.create.client.flywheel.lib.model.Models;
import com.zurrtum.create.client.flywheel.lib.transform.TransformStack;
import com.zurrtum.create.client.foundation.render.AllInstanceTypes;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LightLayer;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

public class TransmissionChainVisual extends KineticBlockEntityVisual<TransmissionChainBlockEntity>
{
	protected final EnumMap<Direction, RotatingInstance> shaftInstances = new EnumMap<>(Direction.class);
	protected ScrollInstance chainInstance;

	public TransmissionChainVisual(VisualizationContext context, TransmissionChainBlockEntity blockEntity, float partialTick)
	{
		super(context, blockEntity, partialTick);

		ChainDirection facing = ChainDirection.of(blockState.getValue(AbstractTransmissionChainBlock.FACING));
		ChainConnection connection = AbstractTransmissionChainBlock.getConnection(blockState);

		//Shaft towards facing.
		shaftInstances.put(facing.direction, setupShaftData(facing.direction));

		//Chain instance.
		Instancer<ScrollInstance> chainKey = instancerProvider().instancer(AllInstanceTypes.SCROLLING, Models.partial(TransmissionChainRenderer.getChainModel(connection.type())));
		chainInstance = setupChainData(chainKey.createInstance(), CTSpriteShifts.CHAIN);

		//Shaft towards belt.
		if (connection.type() == ConnectionType.BELT)
		{
			Direction direction = facing.getDirectionFromSide(connection.side());
			RotatingInstance key = setupShaftData(direction);
			shaftInstances.put(direction, key);
		}

		//Update with other data.
		update(0);
	}

	@Override
	public void update(float partialTick)
	{
		Direction facing = blockState.getValue(AbstractTransmissionChainBlock.FACING);

		//Update shafts.
		for (Map.Entry<Direction, RotatingInstance> key : shaftInstances.entrySet())
		{
			Direction direction = key.getKey();
			Direction.Axis axis = direction.getAxis();

			key.getValue().setRotationAxis(axis)
			   .setRotationOffset(rotationOffset(blockEntity.getBlockState(), direction.getAxis(), blockEntity.getBlockPos()))
			   .setRotationalSpeed(blockEntity.getSpeed() * blockEntity.getRotationSpeedModifier(direction) * RotatingInstance.SPEED_MULTIPLIER);

			key.getValue().setChanged();
		}

		//Update chain.
		chainInstance.setSpriteShift(CTSpriteShifts.CHAIN)
					 .speed(0, TransmissionChainRenderer.getChainRotationalSpeed(facing, blockEntity.getSpeed()) * blockEntity.getRotationSpeedModifier(facing) * BeltVisual.MAGIC_SCROLL_MULTIPLIER)
					 .setChanged();
	}

	@Override
	public void updateLight(float partialTick)
	{
		shaftInstances.forEach((direction, rotatingData) -> relight(pos, rotatingData));

		if (chainInstance != null)
			relight(pos, chainInstance);
	}

	@Override
	public void collectCrumblingInstances(Consumer<Instance> consumer)
	{
		consumer.accept(chainInstance);
		shaftInstances.forEach((direction, rotatingInstance) -> consumer.accept(rotatingInstance));
	}

	@Override
	protected void _delete()
	{
		chainInstance.delete();
		shaftInstances.values().forEach(RotatingInstance::delete);
		shaftInstances.clear();
	}

	/**
	 * Sets the starting data for a shaft model instance facing the given direction.
	 * @param direction the direction the shaft is facing.
	 *
	 * @return The {@link RotatingInstance} of the instance.
	 */
	private RotatingInstance setupShaftData(Direction direction)
	{
		int blockLight = level.getBrightness(LightLayer.BLOCK, pos);
		int skyLight = level.getBrightness(LightLayer.SKY, pos);

		Instancer<RotatingInstance> shaft = instancerProvider().instancer(AllInstanceTypes.ROTATING, getShaftModel(direction));

		Vector3f location = new Vector3f(getVisualPosition().getX(), getVisualPosition().getY(), getVisualPosition().getZ());

		RotatingInstance instance = shaft.createInstance();
		instance.setRotationAxis(direction.getAxis())
		   .setPosition(location)
		   .light(blockLight, skyLight);

		return instance;
	}

	private Model getShaftModel(Direction direction)
	{
		return Models.partial(CTModels.CHAIN_SHAFT, direction, (axis, modelTransform) ->
		{
			var msr = TransformStack.of(modelTransform);
			msr.center();
			msr.rotateToFace(direction.getOpposite());
			msr.uncenter();
		});

	}

	/**
	 * Sets the starting data for a chain model instance.
	 * @param spriteShift the sprite shift for animating the instance.
	 *
	 * @return The {@link ScrollInstance} of the chain.
	 */
	private ScrollInstance setupChainData(ScrollInstance instance, SpriteShiftEntry spriteShift)
	{
		Direction facing = blockState.getValue(AbstractTransmissionChainBlock.FACING);
		Quaternionf rotation = TransmissionChainHelpers.getRotation(blockEntity);

		instance.setSpriteShift(spriteShift, 1f, 0.5f)
		   .position(getVisualPosition())
		   .rotation(rotation)
		   .speed(0, TransmissionChainRenderer.getChainRotationalSpeed(facing, blockEntity.getSpeed()) * blockEntity.getRotationSpeedModifier(facing) * BeltVisual.MAGIC_SCROLL_MULTIPLIER)
		   .offset(0f, 0f)
		   .setChanged();

		return instance;
	}
}
