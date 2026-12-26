package dev.puzzleshq.puzzleloader.cosmic.core.mixins.client;

import com.llamalad7.mixinextras.sugar.Local;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.connected.ISidedBlockConnector;
import finalforeach.cosmicreach.blocks.BlockState;
import finalforeach.cosmicreach.rendering.ChunkMeshGroup;
import finalforeach.cosmicreach.rendering.IMeshData;
import finalforeach.cosmicreach.rendering.entities.SubZoneRenderer;
import finalforeach.cosmicreach.world.Chunk;
import finalforeach.cosmicreach.world.Zone;
import finalforeach.cosmicreach.world.subzone.SubZone;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SubZoneRenderer.class)
public class MixinSubZoneRenderer {

    @Redirect(method = "lambda$rebuildMeshes$0", at = @At(value = "INVOKE", target = "Lfinalforeach/cosmicreach/blocks/BlockState;addVertices(Lfinalforeach/cosmicreach/rendering/IMeshData;IIII[S[ILfinalforeach/cosmicreach/blocks/BlockState;Lfinalforeach/cosmicreach/blocks/BlockState;Lfinalforeach/cosmicreach/blocks/BlockState;Lfinalforeach/cosmicreach/blocks/BlockState;Lfinalforeach/cosmicreach/blocks/BlockState;Lfinalforeach/cosmicreach/blocks/BlockState;)V"))
    private static void addVertices(
            BlockState instance,
            IMeshData meshData,
            int bx, int by, int bz, int opaqueBitmask,
            short[] blockLightLevels, int[] skyLightLevels,
            BlockState bnx, BlockState bpx, BlockState bny,
            BlockState bpy, BlockState bnz, BlockState bpz,
            @Local(name = "subZone", argsOnly = true) SubZone subZone
    ) {
        int cx = Math.floorDiv(bx, 16);
        int cy = Math.floorDiv(by, 16);
        int cz = Math.floorDiv(bz, 16);

        bx = (bx & 32) != 0 ? -((bx ^ 63) + 1) : bx;
        by = (by & 32) != 0 ? -((by ^ 63) + 1) : by;
        bz = (bz & 32) != 0 ? -((bz ^ 63) + 1) : bz;

        ISidedBlockConnector.getInstance().connect(
                subZone, subZone.getOrCreateProxyChunk(
                        cx,
                        cy,
                        cz
                ), instance,
                bx,
                by,
                bz,
                meshData,
                opaqueBitmask,
                blockLightLevels,
                skyLightLevels
        );
    }

}
