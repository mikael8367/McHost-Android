package af;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q3 {
    public static final q3 C;
    public static final q3 D;
    public static final /* synthetic */ q3[] E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q3 f778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q3 f779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q3 f780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q3 f781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q3 f782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q3 f783f;

    static {
        q3 q3Var = new q3("DISABLED", 0);
        f778a = q3Var;
        q3 q3Var2 = new q3("INITIALIZING", 1);
        f779b = q3Var2;
        q3 q3Var3 = new q3("BUILDING_MAP", 2);
        f780c = q3Var3;
        q3 q3Var4 = new q3("LIVE", 3);
        f781d = q3Var4;
        q3 q3Var5 = new q3("SERVER_OFFLINE", 4);
        f782e = q3Var5;
        q3 q3Var6 = new q3("STALE", 5);
        f783f = q3Var6;
        q3 q3Var7 = new q3("BRIDGE_ERROR", 6);
        C = q3Var7;
        q3 q3Var8 = new q3("CACHE_ERROR", 7);
        D = q3Var8;
        q3[] q3VarArr = {q3Var, q3Var2, q3Var3, q3Var4, q3Var5, q3Var6, q3Var7, q3Var8};
        E = q3VarArr;
        cf.j3.h(q3VarArr);
    }

    public static q3 valueOf(String str) {
        return (q3) Enum.valueOf(q3.class, str);
    }

    public static q3[] values() {
        return (q3[]) E.clone();
    }
}
