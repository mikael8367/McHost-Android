package l0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    public static final /* synthetic */ j1[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f26303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j1 f26304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j1 f26305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j1 f26306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j1 f26307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j1 f26308f;

    static {
        j1 j1Var = new j1("ShutDown", 0);
        f26303a = j1Var;
        j1 j1Var2 = new j1("ShuttingDown", 1);
        f26304b = j1Var2;
        j1 j1Var3 = new j1("Inactive", 2);
        f26305c = j1Var3;
        j1 j1Var4 = new j1("InactivePendingWork", 3);
        f26306d = j1Var4;
        j1 j1Var5 = new j1("Idle", 4);
        f26307e = j1Var5;
        j1 j1Var6 = new j1("PendingWork", 5);
        f26308f = j1Var6;
        C = new j1[]{j1Var, j1Var2, j1Var3, j1Var4, j1Var5, j1Var6};
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) C.clone();
    }
}
