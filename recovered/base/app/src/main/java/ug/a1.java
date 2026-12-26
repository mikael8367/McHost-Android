package ug;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a1 extends y implements Closeable, AutoCloseable {
    static {
        x baseKey = y.f33621a;
        kotlin.jvm.internal.m.f(baseKey, "baseKey");
    }

    public abstract Executor p0();
}
