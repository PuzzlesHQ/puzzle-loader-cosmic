package dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading;

import dev.puzzleshq.annotation.Internal;
import dev.puzzleshq.annotation.documentation.NeedsDocumentation;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.generation.model.BlockModelGenerator;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModel;
import org.hjson.Stringify;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicReference;

/**
 * The public-facing Block Model Loading API that allows you to take control of the models.
 *
 * @since 1.8.0-alpha
 * @author Mr-Zombii
 */
@NeedsDocumentation
public interface ISidedBlockModelLoader {

    @Internal
    AtomicReference<ISidedBlockModelLoader> INTERNAL = new AtomicReference<>();
    @Internal
    String ERROR_BLOCK_MODEL = "base:models/blocks/model_debug.json";
    @Internal
    Logger LOGGER = LoggerFactory.getLogger("puzzle-model-loader");

    /**
     * The global model loader instance per client/server side.
     */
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

    /***
     * Allows over-writing an existing model with a pre-built block model object.
     *
     * @param key The ID of the model.
     * @param model The new model to use.
     *
     * @since 1.8.2-alpha
     * @author Mr-Zombii
     */
    void setModelByKey(ModelKey key, BlockModel model);

    /***
     * Allows direct access to get a block model using its model key.
     *
     * @param key The ID of the model.
     * @return The model that matches the key, will return {@link ISidedBlockModelLoader#ERROR_BLOCK_MODEL} if the requested block model cannot be found!
     *
     * @since 1.8.2-alpha
     * @author Mr-Zombii
     */
    BlockModel getByKey(ModelKey key);

    /**
     * The model ID
     */
    record ModelKey(String name, int x, int y, int z, boolean rotateXYFaceUVsByZ) {}

}
