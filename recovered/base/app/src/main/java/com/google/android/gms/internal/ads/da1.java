package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class da1 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final da1 f7227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ da1[] f7228b;

    static {
        da1 da1Var = new da1("INSTANCE", 0);
        f7227a = da1Var;
        f7228b = new da1[]{da1Var};
    }

    public static da1[] values() {
        return (da1[]) f7228b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
