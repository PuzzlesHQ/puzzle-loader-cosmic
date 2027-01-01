package dev.puzzleshq.puzzleloader.cosmic.core.mixins.client;

import com.badlogic.gdx.utils.OrderedMap;
import com.llamalad7.mixinextras.sugar.Local;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading.ISidedBlockModelLoader;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModelJson;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModelJsonTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockModelJson.class)
public class MixinBlockJsonModel {

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static BlockModelJson getInstance(String modelName, int rotX, int rotY, int rotZ) {
        return (BlockModelJson) ISidedBlockModelLoader.getInstance()
                .load(modelName, rotX, rotY, rotZ, false, false);
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static BlockModelJson getInstance(String modelName, int rotX, int rotY, int rotZ, boolean rotateTopBottom) {
        return (BlockModelJson) ISidedBlockModelLoader.getInstance()
                .load(modelName, rotX, rotY, rotZ, rotateTopBottom, false);
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static BlockModelJson getInstance(String modelName, float[] rotation, boolean rotateTopBottom) {
        return (BlockModelJson) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        (int)rotation[0],
                        (int)rotation[1],
                        (int)rotation[2],
                        rotateTopBottom,
                        false
                );
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static BlockModelJson getInstance(String modelName, float[] rotation) {
        return (BlockModelJson) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        (int)rotation[0],
                        (int)rotation[1],
                        (int)rotation[2],
                        false,
                        false
                );
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static BlockModelJson getInstanceFromJsonStr(String modelName, String modelJson, float[] rotation) {
        return (BlockModelJson) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        modelJson,
                        (int)rotation[0],
                        (int)rotation[1],
                        (int)rotation[2],
                        false,
                        false
                );
    }

    /**
     * @author Mr_Zombii
     * @reason Re-route Block Model Loading
     */
    @Overwrite
    public static BlockModelJson getInstanceFromJsonStr(String modelName, String modelJson, float[] rotation, boolean rotateTopBottom) {
        return (BlockModelJson) ISidedBlockModelLoader.getInstance()
                .load(
                        modelName,
                        modelJson,
                        (int)rotation[0],
                        (int)rotation[1],
                        (int)rotation[2],
                        rotateTopBottom,
                        false
                );
    }

    @Inject(method = "getInstanceFromParent", at = @At(value = "INVOKE", shift = At.Shift.BEFORE, target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static void getInstanceFromParentPut(
            String modelName,
            String parentModelName,
            OrderedMap<String, BlockModelJsonTexture> parentTextures,
            float[] rotation,
            boolean rotateTopBottom,
            CallbackInfoReturnable<BlockModelJson> cir,
            @Local(name = "b") BlockModelJson b
    ) {
        ISidedBlockModelLoader.ModelKey key = new ISidedBlockModelLoader.ModelKey(
                modelName,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                rotateTopBottom
        );
        ISidedBlockModelLoader.getInstance().setModelByKey(key, b);
    }

    @Inject(method = "getInstanceFromParent", at = @At("RETURN"), cancellable = true)
    private static void getInstanceFromParentReturn(
            String modelName, String parentModelName,
            OrderedMap<String, BlockModelJsonTexture> parentTextures,
            float[] rotation, boolean rotateTopBottom,
            CallbackInfoReturnable<BlockModelJson> cir
    ) {
        ISidedBlockModelLoader.ModelKey key = new ISidedBlockModelLoader.ModelKey(
                modelName,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                rotateTopBottom
        );
        cir.setReturnValue((BlockModelJson) ISidedBlockModelLoader.getInstance().getByKey(key));
    }

}
