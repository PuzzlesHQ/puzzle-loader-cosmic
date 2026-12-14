package dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading;

import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.generation.model.BlockModelGenerator;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModel;
import org.hjson.Stringify;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicReference;

public interface ISidedBlockModelLoader {

    AtomicReference<ISidedBlockModelLoader> INTERNAL = new AtomicReference<>();
    String ERROR_BLOCK_MODEL = "base:models/blocks/model_debug.json";
    Logger LOGGER = LoggerFactory.getLogger("puzzle-model-loader");

    static ISidedBlockModelLoader getInstance() {
        return INTERNAL.get();
    }

    boolean hasModel(String name, int x, int y, int z, boolean rotateXYFaceUVsByZ);

    default void loadForAllRotations(BlockModelGenerator generator, boolean rotateXYFaceUVsByZ, boolean replace) {
        for (int x = 360; x > -1; x -= 90) {
            for (int y = 360; y > -1; y -= 90) {
                for (int z = 360; z > -1; z -= 90) {
                    load(generator, x, y, z, rotateXYFaceUVsByZ, replace);
                }
            }
        }
    }

    default BlockModel load(BlockModelGenerator generator, int x, int y, int z, boolean rotateXYFaceUVsByZ, boolean replace) {
        String json = generator.toJson().toString(Stringify.PLAIN);

        return load(generator.getName(), json, x, y, z, rotateXYFaceUVsByZ, replace);
    }

    BlockModel load(String name, int x, int y, int z, boolean rotateXYFaceUVsByZ, boolean replace);
    BlockModel load(String name, String json, int x, int y, int z, boolean rotateXYFaceUVsByZ, boolean replace);

    record ModelKey(String name, int x, int y, int z, boolean rotateXYFaceUVsByZ) {}

}
