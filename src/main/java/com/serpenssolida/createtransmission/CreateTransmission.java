package com.serpenssolida.createtransmission;

import com.serpenssolida.createtransmission.config.CTConfig;
import com.serpenssolida.createtransmission.content.chain.AbstractTransmissionChainBlock;
import com.zurrtum.create.api.contraption.BlockMovementChecks;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class CreateTransmission implements ModInitializer
{
	public static final String MOD_ID = "createtransmission";

	@Override
	public void onInitialize()
	{
		CTConfig.load();
		CTBlocks.init();
		CTBlockEntities.init();

		//Check used when glue is applied to transmission chain.
		BlockMovementChecks.registerAttachedCheck((state, world, pos, direction) ->
		{
			if (!(state.getBlock() instanceof AbstractTransmissionChainBlock chain))
				return BlockMovementChecks.CheckResult.PASS;

			return chain.hasShaftTowards(world, pos, state, direction) ? BlockMovementChecks.CheckResult.SUCCESS : BlockMovementChecks.CheckResult.FAIL;
		});
	}

	public static Identifier asResource(String path)
	{
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
