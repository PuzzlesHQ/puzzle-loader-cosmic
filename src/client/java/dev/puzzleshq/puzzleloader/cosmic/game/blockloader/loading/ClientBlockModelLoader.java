package dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading;

import com.badlogic.gdx.utils.GdxRuntimeException;
import dev.puzzleshq.annotation.Internal;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.generation.model.BlockModelGenerator;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModel;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModelJson;
import finalforeach.cosmicreach.util.Identifier;
import finalforeach.cosmicreach.util.assets.GameAssetLoader;
import org.hjson.Stringify;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Internal
public class ClientBlockModelLoader implements ISidedBlockModelLoader {

    public final Map<ModelKey, BlockModel> modelCache = new ConcurrentHashMap<>();
    public final Set<ModelKey> keys = modelCache.keySet();

    @Override
    public boolean hasModel(String name, int x, int y, int z, boolean rotateXYFaceUVsByZ) {
        return keys.contains(new ModelKey(name, x, y, z, rotateXYFaceUVsByZ));
    }

    @Override
    public BlockModel load(String name, int x, int y, int z, boolean rotateXYFaceUVsByZ, boolean replace) {
        ModelKey key = new ModelKey(name, x, y, z, rotateXYFaceUVsByZ);
        if (!replace && keys.contains(key)) return modelCache.get(key);

        try {
            String json = GameAssetLoader.loadAsset(Identifier.of(name)).readString();

            BlockModel model = internalLoadFromJson(key, json);
            modelCache.put(key, model);
            return model;
        } catch (GdxRuntimeException | NullPointerException e) {
            LOGGER.warn("Failed to load model '{}', loading '{}' as a backup!", name, ERROR_BLOCK_MODEL);
            return load(ERROR_BLOCK_MODEL, 0, 0, 0, false, false);
        }
    }

    @Override
    public BlockModel load(String name, String json, int x, int y, int z, boolean rotateXYFaceUVsByZ, boolean replace) {
        ModelKey key = new ModelKey(name, x, y, z, rotateXYFaceUVsByZ);
        if (!replace && keys.contains(key)) return modelCache.get(key);

        BlockModel model = internalLoadFromJson(key, json);
        modelCache.put(key, model);
        return model;
    }

    @Override
    public void setModelByKey(ModelKey key, BlockModel model) {
        modelCache.put(key, model);
    }

    @Override
    public BlockModel getByKey(ModelKey key) {
        return modelCache.getOrDefault(key, load(ISidedBlockModelLoader.ERROR_BLOCK_MODEL, key.x(), key.y(), key.z(), key.rotateXYFaceUVsByZ(), false));
    }

    private final Method fromJson;
    {
        try {
            fromJson = BlockModelJson.class.getMethod("fromJson", String.class, int.class, int.class, int.class, boolean.class);
            fromJson.setAccessible(true);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    private BlockModel internalLoadFromJson(ModelKey key, String json) {
        try {
            return (BlockModel) fromJson.invoke(null, json, key.x(), key.y(), key.z(), key.rotateXYFaceUVsByZ());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

}
