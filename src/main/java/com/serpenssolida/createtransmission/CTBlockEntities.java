package com.serpenssolida.createtransmission;

import com.serpenssolida.createtransmission.content.chain.TransmissionChainBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class CTBlockEntities
{
	public static final BlockEntityType<TransmissionChainBlockEntity> TRANSMISSION_CHAIN = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE,
			CreateTransmission.asResource("transmission_chain"),
			new BlockEntityType<>(
					(pos, state) -> new TransmissionChainBlockEntity(CTBlockEntities.TRANSMISSION_CHAIN, pos, state),
					Set.of(CTBlocks.TRANSMISSION_CHAIN, CTBlocks.ANDESITE_ENCASED_TRANSMISSION_CHAIN, CTBlocks.BRASS_ENCASED_TRANSMISSION_CHAIN)));

	private CTBlockEntities() {}

	public static void init()
	{
		//Loads the class, which registers the block entity type.
	}
}
