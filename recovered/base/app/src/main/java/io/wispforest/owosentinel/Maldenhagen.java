package io.wispforest.owosentinel;

import net.fabricmc.loader.api.LanguageAdapter;
import net.fabricmc.loader.api.ModContainer;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/owo-sentinel-0.11.0+1.20.jar:io/wispforest/owosentinel/Maldenhagen.class */
public class Maldenhagen implements LanguageAdapter {
    public <T> T create(ModContainer mod, String value, Class<T> type) {
        throw new UnsupportedOperationException();
    }

    static {
        OwoSentinel.launch();
    }
}
