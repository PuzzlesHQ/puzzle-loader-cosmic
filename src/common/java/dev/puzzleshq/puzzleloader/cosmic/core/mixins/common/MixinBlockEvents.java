package dev.puzzleshq.puzzleloader.cosmic.core.mixins.common;

import com.badlogic.gdx.files.FileHandle;
import dev.puzzleshq.puzzleloader.cosmic.game.GameRegistries;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.block.InjectedBlockAction;
import dev.puzzleshq.puzzleloader.cosmic.game.events.block.EventRegisterBlockEvent;
import finalforeach.cosmicreach.gameevents.GameEvents;
import finalforeach.cosmicreach.gameevents.blockevents.BlockEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static finalforeach.cosmicreach.gameevents.GameEvents.INSTANCES;
import static finalforeach.cosmicreach.gameevents.GameEvents.JSON;

@Mixin(BlockEvents.class)
public class MixinBlockEvents {

    @Inject(method = "registerActions", at = @At("HEAD"))
    private static void registerActions(CallbackInfo ci) {
        BlockEvents.registerBlockEventAction(InjectedBlockAction.class);
    }

}
