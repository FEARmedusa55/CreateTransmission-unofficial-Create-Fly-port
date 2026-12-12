package com.serpenssolida.createtransmission;

import com.serpenssolida.createtransmission.content.chain.EncasedTransmissionChainBlock;
import com.serpenssolida.createtransmission.content.chain.TransmissionChainBlock;
import com.zurrtum.create.content.decoration.encasing.EncasingRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class CTBlocks
{
	public static final TransmissionChainBlock TRANSMISSION_CHAIN = register("transmission_chain", TransmissionChainBlock::new);
	public static final EncasedTransmissionChainBlock ANDESITE_ENCASED_TRANSMISSION_CHAIN = register("andesite_encased_transmission_chain", EncasedTransmissionChainBlock::getAndesite);
	public static final EncasedTransmissionChainBlock BRASS_ENCASED_TRANSMISSION_CHAIN = register("brass_encased_transmission_chain", EncasedTransmissionChainBlock::getBrass);

	public static final Item TRANSMISSION_CHAIN_ITEM = registerItem();

	private CTBlocks() {}

	private static <T extends Block> T register(String path, Function<BlockBehaviour.Properties, T> factory)
	{
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, CreateTransmission.asResource(path));
		BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
				.pushReaction(PushReaction.POPPED)
				.noCollision()
				.strength(0.8f)
				.sound(SoundType.WOOL)
				.setId(key);
		return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties));
	}

	private static Item registerItem()
	{
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, CreateTransmission.asResource("transmission_chain"));
		BlockItem item = new BlockItem(TRANSMISSION_CHAIN, new Item.Properties().setId(key).useBlockDescriptionPrefix());
		item.registerBlocks(Item.BY_BLOCK, item);
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}

	public static void init()
	{
		EncasingRegistry.addVariant(TRANSMISSION_CHAIN, ANDESITE_ENCASED_TRANSMISSION_CHAIN);
		EncasingRegistry.addVariant(TRANSMISSION_CHAIN, BRASS_ENCASED_TRANSMISSION_CHAIN);

		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CreateTransmission.asResource("main"),
				CreativeModeTab.builder(null, -1)
						.title(Component.translatable("creativeTab." + CreateTransmission.MOD_ID + ".main"))
						.icon(() -> TRANSMISSION_CHAIN_ITEM.getDefaultInstance())
						.displayItems((params, output) -> output.accept(TRANSMISSION_CHAIN_ITEM))
						.build());
	}
}
