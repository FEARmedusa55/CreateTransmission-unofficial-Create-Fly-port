package com.serpenssolida.createtransmission.client;

import com.serpenssolida.createtransmission.CTBlockEntities;
import com.serpenssolida.createtransmission.client.ponder.CTPonderIndex;
import com.zurrtum.create.client.AllBlockEntityRenders;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.tooltip.KineticTooltipBehaviour;
import com.zurrtum.create.client.ponder.foundation.PonderIndex;
import com.zurrtum.create.api.behaviour.BlockEntityBehaviour;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.resources.Identifier;

public class CreateTransmissionClient implements ClientModInitializer
{
	@Override
	public void onInitializeClient()
	{
		OverlaySpriteSource.register(Identifier.fromNamespaceAndPath("createtransmission", "overlay"));
		CTModels.init();
		CTSpriteShifts.init();
		AllBlockEntityRenders.visual(CTBlockEntities.TRANSMISSION_CHAIN, TransmissionChainRenderer::new, TransmissionChainVisual::new);
		BlockEntityBehaviour.addClient(CTBlockEntities.TRANSMISSION_CHAIN, KineticTooltipBehaviour::new);
		PonderIndex.addPlugin(new CTPonderIndex());
	}
}
