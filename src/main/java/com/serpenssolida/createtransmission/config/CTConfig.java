package com.serpenssolida.createtransmission.config;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Stands in for the NeoForge server config: {@code config/createtransmission.properties}, read at startup.
 */
public class CTConfig
{
	private static final Logger LOGGER = LoggerFactory.getLogger("createtransmission");
	private static boolean placingCheck = true;

	private CTConfig() {}

	/**
	 * When disabled, transmission chains can be placed anywhere instead of only on belts.
	 */
	public static boolean placingCheck()
	{
		return placingCheck;
	}

	public static void load()
	{
		Path file = FabricLoader.getInstance().getConfigDir().resolve("createtransmission.properties");

		try
		{
			if (Files.notExists(file))
			{
				Files.writeString(file, "# Set to false to allow placing transmission chains everywhere, not only on belts.\nplacing_check=true\n");
				return;
			}

			Properties properties = new Properties();

			try (Reader reader = Files.newBufferedReader(file))
			{
				properties.load(reader);
			}

			placingCheck = Boolean.parseBoolean(properties.getProperty("placing_check", "true").trim());
		}
		catch (IOException e)
		{
			LOGGER.warn("Could not read {}", file, e);
		}
	}
}
