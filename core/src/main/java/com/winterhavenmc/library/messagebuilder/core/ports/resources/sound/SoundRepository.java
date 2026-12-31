/*
 * Copyright (c) 2022-2025 Tim Savage.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, version 3.
 *
 * This program is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 *
 */

package com.winterhavenmc.library.messagebuilder.core.ports.resources.sound;

import com.winterhavenmc.library.messagebuilder.models.sound.SoundRecord;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;

import java.util.Collection;
import java.util.Optional;


/**
 * An interface that facilitates loading a custom sound configuration file and provides methods to play sounds in game
 */
public interface SoundRepository
{
	SoundRecord getRecord(Enum<?> soundId);


	/**
	 * get all keys from the sound configuration
	 *
	 * @return a Collection of Section of sound configuration keys
	 */
	Collection<String> getKeys();


	/**
	 * Play sound effect for player
	 *
	 * @param sender  the command sender (player) to play sound
	 * @param soundId the sound identifier enum member
	 */
	void play(CommandSender sender, Enum<?> soundId);


	/**
	 * Play sound effect for player
	 *
	 * @param sender  the command sender (player) to play sound
	 * @param soundId the sound identifier enum member name as String
	 */
	void play(CommandSender sender, String soundId);


	/**
	 * Play sound effect for location
	 *
	 * @param location the location at which to play sound
	 * @param soundId  the sound identifier enum member
	 */
	void play(Location location, Enum<?> soundId);


	/**
	 * Test string is valid bukkit sound name
	 *
	 * @param name the string to test
	 * @return true if passed string is contained in the Bukkit sounds enum; false if not
	 */
	@Deprecated
	boolean isValidBukkitSoundName(String name);


	/**
	 * Test string is valid Bukkit registry sound name
	 *
	 * @param name the string to test
	 * @return true if passed string is a valid Bukkit registry sound name; false if not
	 */
	boolean isRegistrySound(String name);


	/**
	 * Test string is valid sound config key in sounds.yml file
	 *
	 * @param key the string to test
	 * @return true if passed string is a valid key in sounds.yml file; false if not
	 */
	boolean isValidSoundConfigKey(String key);


	/**
	 * Get bukkit sound name for sound config file key
	 *
	 * @param key sound config file key
	 * @return Section - the Bukkit sound name for key
	 */
	String getBukkitSoundName(String key);


	boolean soundEffectsDisabled();


	Optional<String> matchLongest(Enum<?> messageId);


	void play(CommandSender sender, String keyString);
}
