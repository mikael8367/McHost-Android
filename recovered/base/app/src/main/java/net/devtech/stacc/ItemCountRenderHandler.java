package net.devtech.stacc;

import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/ItemCountRenderHandler.class */
public class ItemCountRenderHandler {
    private static ItemCountRenderHandler instance = new ItemCountRenderHandler();
    private static final char[] POWER = {'K', 'M', 'B', 'T'};

    public String toConsiseString(int count) {
        int index = 0;
        if (count > 9999) {
            while (count / 1000 != 0) {
                count /= 1000;
                index++;
            }
        }
        if (index > 0) {
            return count + String.valueOf(POWER[index - 1]);
        }
        return String.valueOf(count);
    }

    public float scale(String string) {
        if (string.length() > 3) {
            return 0.5f;
        }
        if (string.length() == 3) {
            return 0.75f;
        }
        return 1.0f;
    }

    public static ItemCountRenderHandler getInstance() {
        return instance;
    }

    public static void setInstance(ItemCountRenderHandler instance2) {
        Validate.notNull(instance2, "instance cannot be null", new Object[0]);
        instance = instance2;
    }
}
