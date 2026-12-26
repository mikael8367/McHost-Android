package r5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final /* synthetic */ e0[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f31434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f31435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f31436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f31437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e0 f31438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e0 f31439f;

    static {
        e0 e0Var = new e0("ENQUEUED", 0);
        f31434a = e0Var;
        e0 e0Var2 = new e0("RUNNING", 1);
        f31435b = e0Var2;
        e0 e0Var3 = new e0("SUCCEEDED", 2);
        f31436c = e0Var3;
        e0 e0Var4 = new e0("FAILED", 3);
        f31437d = e0Var4;
        e0 e0Var5 = new e0("BLOCKED", 4);
        f31438e = e0Var5;
        e0 e0Var6 = new e0("CANCELLED", 5);
        f31439f = e0Var6;
        C = new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6};
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) C.clone();
    }

    public final boolean a() {
        return this == f31436c || this == f31437d || this == f31439f;
    }
}
