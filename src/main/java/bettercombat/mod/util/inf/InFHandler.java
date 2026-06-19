package bettercombat.mod.util.inf;

import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.Loader;

public abstract class InFHandler {

    private static byte detectedFork = -1;
    private static final byte FORK_NONE = 0;
    private static final byte FORK_MAIN = 1;
    private static final byte FORK_LIGHTNING = 2;
    private static final byte FORK_REDUX = 3;

    public static boolean isMultipart(Entity entity) {
        detectFork();
        switch (detectedFork) {
            case FORK_REDUX:    return InFReduxWrapper.isMultipart(entity);
            case FORK_LIGHTNING: return InFLightningWrapper.isMultipart(entity);
            case FORK_MAIN:      return InFMainWrapper.isMultipart(entity);
            default:             return false;
        }
    }

    public static Entity getMultipartParent(Entity entity) {
        detectFork();
        switch (detectedFork) {
            case FORK_REDUX:    return InFReduxWrapper.getMultipartParent(entity);
            case FORK_LIGHTNING: return InFLightningWrapper.getMultipartParent(entity);
            case FORK_MAIN:      return InFMainWrapper.getMultipartParent(entity);
            default:             return entity;
        }
    }

    private static void detectFork() {
        if (detectedFork >= 0) return;

        if (InFReduxWrapper.isReduxLoaded()) {
            detectedFork = FORK_REDUX;
            return;
        }

        if (isLightningFork()) {
            detectedFork = FORK_LIGHTNING;
        } else {
            detectedFork = FORK_MAIN;
        }
    }

    private static boolean isLightningFork() {
        try {
            String version = Loader.instance().getIndexedModList().get("iceandfire").getVersion();
            String[] arrOfStr = version.split("\\.");
            int i = Integer.parseInt(arrOfStr[0]);
            return i >= 2;
        }
        catch(Exception ignored) { }
        return false;
    }
}