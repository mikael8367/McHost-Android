package pa;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f29830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d0[] f29831b;

    static {
        d0 d0Var = new d0("INSTANCE", 0);
        f29830a = d0Var;
        f29831b = new d0[]{d0Var};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f29831b.clone();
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
