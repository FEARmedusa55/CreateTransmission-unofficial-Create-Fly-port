package com.serpenssolida.createtransmission.client;

import com.serpenssolida.createtransmission.CreateTransmission;
import com.zurrtum.create.client.catnip.render.SpriteShiftEntry;
import com.zurrtum.create.client.catnip.render.SpriteShifter;

public class CTSpriteShifts
{
	public static final SpriteShiftEntry CHAIN = SpriteShifter.get(
			CreateTransmission.asResource("block/chain"), CreateTransmission.asResource("block/chain_scroll"));

	private CTSpriteShifts() {}

	public static void init()
	{
		//Loads the class so the sprite shift is registered before textures are stitched.
	}
}
