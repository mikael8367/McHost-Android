package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f18096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ t0[] f18097b;

    static {
        t0 t0Var = new t0("INSTANCE", 0);
        f18096a = t0Var;
        f18097b = new t0[]{t0Var};
    }

    public static t0[] values() {
        return (t0[]) f18097b.clone();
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
