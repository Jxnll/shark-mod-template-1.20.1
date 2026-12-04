
package com.jenell.sharkmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SharkMod implements ModInitializer {

	public static final String MOD_ID = "sharkmod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final EntityType<SharkEntity> SHARK = Registry.register(
			Registries.ENTITY_TYPE,
			new Identifier(MOD_ID, "shark"),
			EntityType.Builder.create(SharkEntity::new, SpawnGroup.WATER_CREATURE)
					.setDimensions(1.4f, 0.9f)
					.build("sharkmod:shark")
	);

	public static final Item SHARK_SPAWN_EGG = Registry.register(
			Registries.ITEM,
			new Identifier(MOD_ID, "shark_spawn_egg"),
			new SpawnEggItem(SHARK, 0x416D83, 0xD8E2E8, new Item.Settings())
	);

	@Override
	public void onInitialize() {

		FabricDefaultAttributeRegistry.register(
				SHARK,
				SharkEntity.createMobAttributes()
						.add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0)
						.add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0)
						.add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.8)
						.add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32.0)
		);

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS)
				.register(entries -> entries.add(SHARK_SPAWN_EGG));

		LOGGER.info("SHARK MOD LOADED!");
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
