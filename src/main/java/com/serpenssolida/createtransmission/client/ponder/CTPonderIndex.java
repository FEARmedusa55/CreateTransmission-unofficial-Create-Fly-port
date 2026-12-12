package com.serpenssolida.createtransmission.client.ponder;

import com.serpenssolida.createtransmission.CTBlocks;
import com.serpenssolida.createtransmission.CreateTransmission;
import com.zurrtum.create.client.infrastructure.ponder.AllCreatePonderTags;
import com.zurrtum.create.client.ponder.api.registration.PonderPlugin;
import com.zurrtum.create.client.ponder.api.registration.PonderSceneRegistrationHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class CTPonderIndex implements PonderPlugin
{
	@Override
	public void registerScenes(PonderSceneRegistrationHelper<Identifier> sceneRegistrationHelper)
	{
		PonderSceneRegistrationHelper<Block> helper = sceneRegistrationHelper.withKeyFunction(BuiltInRegistries.BLOCK::getKey);

		helper.forComponents(CTBlocks.TRANSMISSION_CHAIN, CTBlocks.ANDESITE_ENCASED_TRANSMISSION_CHAIN, CTBlocks.BRASS_ENCASED_TRANSMISSION_CHAIN)
			  .addStoryBoard("chain/usage", CTPonderScenes::chainUsage, AllCreatePonderTags.KINETIC_RELAYS)
			  .addStoryBoard("chain/encasing", CTPonderScenes::chainEncasing);
	}

	@Override
	public String getModId()
	{
		return CreateTransmission.MOD_ID;
	}
}
