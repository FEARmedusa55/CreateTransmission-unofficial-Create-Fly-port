package com.serpenssolida.createtransmission.client;

import com.serpenssolida.createtransmission.CreateTransmission;
import com.zurrtum.create.client.flywheel.lib.model.baked.PartialModel;

public class CTModels
{
	public static final PartialModel CHAIN_SHAFT = model("transmission_chain/chain_shaft");
	public static final PartialModel CHAIN = model("transmission_chain/chain");
	public static final PartialModel CHAIN_CONNECTED = model("transmission_chain/chain_connected");
	public static final PartialModel CHAIN_BELT = model("transmission_chain/chain_belt");

	private CTModels() {}

	public static void init()
	{
		//Loads the class so the partial models are known before models are baked.
	}

	private static PartialModel model(String path)
	{
		return PartialModel.of(CreateTransmission.asResource("block/" + path));
	}
}
