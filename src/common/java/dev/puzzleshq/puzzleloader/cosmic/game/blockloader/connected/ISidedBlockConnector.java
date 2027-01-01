package dev.puzzleshq.puzzleloader.cosmic.game.blockloader.connected;

import dev.puzzleshq.annotation.Internal;
import finalforeach.cosmicreach.blocks.Block;
import finalforeach.cosmicreach.blocks.BlockState;
import finalforeach.cosmicreach.rendering.IMeshData;
import finalforeach.cosmicreach.world.Chunk;
import finalforeach.cosmicreach.world.Zone;

import java.util.concurrent.atomic.AtomicReference;

/**
 * The public-facing Block Connecting API that allows you to have more control over meshing.
 *
 * @since 1.0.0-alpha
 * @author Mr-Zombii
 */
public interface ISidedBlockConnector {

    @Internal
    AtomicReference<ISidedBlockConnector> INTERNAL = new AtomicReference<>();

    /**
     * The global connector instance per client/server side.
     */
    static ISidedBlockConnector getInstance() {
        return INTERNAL.get();
    }

    /**
     * Allows changing the meshing behavior of a certain block.
     *
     * @param block The block to register as a connected-block in the mesher.
     * @param function The function to use when meshing the block.
     */
    void registerAsConnectedBlock(Block block, ConnectorFunction function);

    /**
     * Allows changing the meshing behavior of a certain state of a block.
     *
     * @param state The state to register as a connected-block in the mesher.
     * @param function The function to use when meshing the block state.
     */
    void registerStateAsConnectedBlock(BlockState state, ConnectorFunction function);

    /**
     * The callback called everytime a registered blockstate is meshed.
     *
     * @param zone The parent container that is being processed.
     * @param chunk The chunk being meshed.
     * @param state The state being meshed.
     * @param bx The local X the state is at in the chunk
     * @param by The layer in the chunk the state is being stored.
     * @param bz The local Z the state is in the chunk layer.
     * @param opaqueBitmask the showing/hidden faces of the block.
     * @param blockLightLevels the surrounding block light levels.
     * @param skyLightLevels the surrounding skylight levels.
     */
    void connect(
            Zone zone, Chunk chunk, BlockState state,
            int bx, int by, int bz, IMeshData meshData, int opaqueBitmask,
            short[] blockLightLevels, int[] skyLightLevels
    );

    /**
     * The function that checks if a state is registered as a connected-block.
     *
     * @param state The state in question.
     */
    boolean isConnectedBlock(BlockState state);

    interface ConnectorFunction {
        /**
         * The callback called everytime a registered blockstate is meshed.
         *
         * @param zone The parent container that is being processed.
         * @param chunk The chunk being meshed.
         * @param state The state being meshed.
         * @param bx The local X the state is at in the chunk
         * @param by The layer in the chunk the state is being stored.
         * @param bz The local Z the state is in the chunk layer.
         * @param meshData The parent chunk mesh.
         * @param opaqueBitmask the showing/hidden faces of the block.
         * @param blockLightLevels the surrounding block light levels.
         * @param skyLightLevels the surrounding skylight levels.
         */
        void connect(
                Zone zone, Chunk chunk,
                BlockState state,
                int bx, int by, int bz,
                IMeshData meshData,
                int opaqueBitmask,
                short[] blockLightLevels, int[] skyLightLevels
        );
    }

}
