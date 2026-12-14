package dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading;

import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.generation.model.BlockModelGenerator;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.generation.state.State;
import finalforeach.cosmicreach.rendering.blockmodels.BlockModel;

public class SidedModelLoaderAdapter implements ISidedModelLoader {

    public static final ISidedModelLoader INSTANCE = new SidedModelLoaderAdapter();

    @Override
    public boolean hasModel(String name, float[] rotation) {
        return ISidedBlockModelLoader.getInstance().hasModel(
                name,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                false
        );
    }

    @Override
    public void loadModel(BlockModelGenerator modelGenerator, boolean coverAllRotations) {
        if (!coverAllRotations) {
            ISidedBlockModelLoader.getInstance()
                    .load(modelGenerator, 0, 0, 0, false, false);
            return;
        }

        ISidedBlockModelLoader.getInstance()
                .loadForAllRotations(modelGenerator, false, false);
    }

    @Override
    public void loadModel(BlockModelGenerator modelGenerator, boolean coverAllRotations, boolean override) {
        if (!coverAllRotations) {
            ISidedBlockModelLoader.getInstance()
                    .load(modelGenerator, 0, 0, 0, false, override);
            return;
        }

        ISidedBlockModelLoader.getInstance()
                .loadForAllRotations(modelGenerator, false, override);
    }

    @Override
    public BlockModel loadModel(BlockModelGenerator modelGenerator, float[] rotation) {
        return ISidedBlockModelLoader.getInstance().load(
                modelGenerator,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                false, false
        );
    }

    @Override
    public BlockModel loadModel(BlockModelGenerator modelGenerator, float[] rotation, boolean override) {
        return ISidedBlockModelLoader.getInstance().load(
                modelGenerator,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                false, override
        );
    }

    @Override
    public BlockModel loadModel(boolean rotateTopBottom, String modelName, float[] rotation, boolean override) {
        return ISidedBlockModelLoader.getInstance().load(
                modelName,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                rotateTopBottom,
                override
        );
    }

    @Override
    public BlockModel loadModel(boolean rotateTopBottom, String modelName, String modelJson, float[] rotation, boolean override) {
        return ISidedBlockModelLoader.getInstance().load(
                modelName,
                modelJson,
                (int) rotation[0],
                (int) rotation[1],
                (int) rotation[2],
                rotateTopBottom,
                override
        );
    }
}
