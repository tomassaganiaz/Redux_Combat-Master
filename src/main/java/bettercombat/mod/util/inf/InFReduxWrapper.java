package bettercombat.mod.util.inf;

import net.minecraft.entity.Entity;

import java.lang.reflect.Method;

public abstract class InFReduxWrapper {

    private static final String MULTIPART_CLASS = "com.github.Redux.iceandfire.entity.util.EntityMultipartPart";

    private static Boolean isReduxAvailable = null;
    private static Class<?> multipartClass = null;
    private static Method getParentMethod = null;

    public static boolean isReduxLoaded() {
        if (isReduxAvailable == null) {
            try {
                multipartClass = Class.forName(MULTIPART_CLASS);
                getParentMethod = multipartClass.getMethod("getParent");
                isReduxAvailable = true;
            }
            catch (Exception e) {
                isReduxAvailable = false;
            }
        }
        return isReduxAvailable;
    }

    public static boolean isMultipart(Entity entity) {
        if (!isReduxLoaded()) return false;
        return multipartClass != null && multipartClass.isInstance(entity);
    }

    public static Entity getMultipartParent(Entity entity) {
        if (!isReduxLoaded() || multipartClass == null || !multipartClass.isInstance(entity)) return entity;
        try {
            return (Entity) getParentMethod.invoke(entity);
        }
        catch (Exception e) {
            return entity;
        }
    }
}
