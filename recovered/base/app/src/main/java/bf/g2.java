package bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g2 {
    public static final /* synthetic */ dg.b C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2 f2449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f2450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g2 f2451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g2 f2452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g2 f2453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g2[] f2454f;

    static {
        g2 g2Var = new g2("START", 0);
        f2449a = g2Var;
        g2 g2Var2 = new g2("STOP", 1);
        f2450b = g2Var2;
        g2 g2Var3 = new g2("RESTART", 2);
        f2451c = g2Var3;
        g2 g2Var4 = new g2("VIEW_CONSOLE", 3);
        f2452d = g2Var4;
        g2 g2Var5 = new g2("WRITE_CONSOLE", 4);
        f2453e = g2Var5;
        g2[] g2VarArr = {g2Var, g2Var2, g2Var3, g2Var4, g2Var5};
        f2454f = g2VarArr;
        C = cf.j3.h(g2VarArr);
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) f2454f.clone();
    }
}
