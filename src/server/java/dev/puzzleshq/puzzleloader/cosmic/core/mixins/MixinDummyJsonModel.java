package dev.puzzleshq.puzzleloader.cosmic.core.mixins;

import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading.ISidedBlockModelLoader;
import finalforeach.cosmicreach.rendering.blockmodels.DummyBlockModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(DummyBlockModel.class)
public class MixinDummyJsonModel {

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static DummyBlockModel getInstance(String modelName, float[] rotation) {
        return (DummyBlockModel) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        (int) rotation[0],
                        (int) rotation[1],
                        (int) rotation[2],
                        false,
                        false
                );
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static DummyBlockModel getInstance(String modelName, float[] rotation, boolean rotateTopBottom) {
        return (DummyBlockModel) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        (int) rotation[0],
                        (int) rotation[1],
                        (int) rotation[2],
                        rotateTopBottom,
                        false
                );
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static DummyBlockModel getInstanceFromJsonStr(String modelName, String modelJson, float[] rotation) {
        return (DummyBlockModel) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        modelJson,
                        (int) rotation[0],
                        (int) rotation[1],
                        (int) rotation[2],
                        false,
                        false
                );
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static DummyBlockModel getInstanceFromJsonStr(String modelName, String modelJson, float[] rotation, boolean rotateTopBottom) {
        return (DummyBlockModel) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        modelJson,
                        (int) rotation[0],
                        (int) rotation[1],
                        (int) rotation[2],
                        rotateTopBottom,
                        false
                );
    }

}
