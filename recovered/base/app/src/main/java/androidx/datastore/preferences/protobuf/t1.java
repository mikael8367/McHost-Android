package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 {
    public static final t1 C;
    public static final t1 D;
    public static final t1 E;
    public static final /* synthetic */ t1[] F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t1 f1389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t1 f1390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t1 f1391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t1 f1392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t1 f1393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t1 f1394f;

    static {
        t1 t1Var = new t1("INT", 0);
        f1389a = t1Var;
        t1 t1Var2 = new t1("LONG", 1);
        f1390b = t1Var2;
        t1 t1Var3 = new t1("FLOAT", 2);
        f1391c = t1Var3;
        t1 t1Var4 = new t1("DOUBLE", 3);
        f1392d = t1Var4;
        t1 t1Var5 = new t1("BOOLEAN", 4);
        f1393e = t1Var5;
        t1 t1Var6 = new t1("STRING", 5);
        f1394f = t1Var6;
        g gVar = g.f1292c;
        t1 t1Var7 = new t1("BYTE_STRING", 6);
        C = t1Var7;
        t1 t1Var8 = new t1("ENUM", 7);
        D = t1Var8;
        t1 t1Var9 = new t1("MESSAGE", 8);
        E = t1Var9;
        F = new t1[]{t1Var, t1Var2, t1Var3, t1Var4, t1Var5, t1Var6, t1Var7, t1Var8, t1Var9};
    }

    public static t1 valueOf(String str) {
        return (t1) Enum.valueOf(t1.class, str);
    }

    public static t1[] values() {
        return (t1[]) F.clone();
    }
}
