package com.phantomwing.theleadage.block;

import com.phantomwing.theleadage.sound.ModBlockSoundSets;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class ModBlockSetTypes {
    public static final BlockSetType LEAD = new BlockSetType(
            false,  // canOpenByHand — like iron: doors/trapdoors only open via redstone power
            false,  // canOpenByWindCharge
            false,
            BlockSetType.PressurePlateSensitivity.EVERYTHING,
            ModBlockSoundSets.LEAD,
            SoundEvents.IRON_DOOR_CLOSE,
            SoundEvents.IRON_DOOR_OPEN,
            SoundEvents.IRON_TRAPDOOR_CLOSE,
            SoundEvents.IRON_TRAPDOOR_OPEN,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF,
            SoundEvents.STONE_BUTTON_CLICK_ON
    );

    // Like LEAD, but the leaded glass door/trapdoor open by hand (and wind charge) like a wooden one,
    // and use the copper door/trapdoor sounds (there's no copper door sound set — copper doors break
    // with copper's, their identity comes from the open/close events).
    public static final BlockSetType LEADED_GLASS = new BlockSetType(
            true,   // canOpenByHand
            true,   // canOpenByWindCharge
            false,
            BlockSetType.PressurePlateSensitivity.EVERYTHING,
            BlockSoundSets.COPPER,
            SoundEvents.COPPER_DOOR_CLOSE,
            SoundEvents.COPPER_DOOR_OPEN,
            SoundEvents.COPPER_TRAPDOOR_CLOSE,
            SoundEvents.COPPER_TRAPDOOR_OPEN,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF,
            SoundEvents.STONE_BUTTON_CLICK_ON
    );
}
