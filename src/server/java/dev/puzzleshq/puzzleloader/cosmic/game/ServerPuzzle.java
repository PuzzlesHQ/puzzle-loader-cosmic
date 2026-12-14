package dev.puzzleshq.puzzleloader.cosmic.game;

import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.connected.ISidedBlockConnector;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.connected.ServerSidedBlockConnector;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading.ISidedBlockModelLoader;
import dev.puzzleshq.puzzleloader.cosmic.game.blockloader.loading.ServerBlockModelLoader;
import dev.puzzleshq.puzzleloader.loader.mod.entrypoint.server.ServerModInit;
import dev.puzzleshq.puzzleloader.loader.mod.entrypoint.server.ServerPostModInit;
import dev.puzzleshq.puzzleloader.loader.mod.entrypoint.server.ServerPreModInit;

public class ServerPuzzle implements ServerPreModInit, ServerModInit, ServerPostModInit {
    @Override
    public void onServerInit() {
    }

    @Override
    public void onServerPostInit() {
    }

    @Override
    public void onServerPreInit() {
        ISidedBlockModelLoader.INTERNAL.set(new ServerBlockModelLoader());
        ISidedBlockConnector.INTERNAL.set(new ServerSidedBlockConnector());
    }
}
