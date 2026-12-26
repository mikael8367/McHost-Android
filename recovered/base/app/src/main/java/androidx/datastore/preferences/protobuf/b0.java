package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public static final b0 C;
    public static final b0 D;
    public static final b0 E;
    public static final b0 F;
    public static final /* synthetic */ b0[] G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f1261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f1262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f1263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f1264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f1265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b0 f1266f;

    static {
        b0 b0Var = new b0("VOID", 0);
        f1261a = b0Var;
        b0 b0Var2 = new b0("INT", 1);
        f1262b = b0Var2;
        b0 b0Var3 = new b0("LONG", 2);
        f1263c = b0Var3;
        b0 b0Var4 = new b0("FLOAT", 3);
        f1264d = b0Var4;
        b0 b0Var5 = new b0("DOUBLE", 4);
        f1265e = b0Var5;
        b0 b0Var6 = new b0("BOOLEAN", 5);
        f1266f = b0Var6;
        b0 b0Var7 = new b0("STRING", 6);
        C = b0Var7;
        g gVar = g.f1292c;
        b0 b0Var8 = new b0("BYTE_STRING", 7);
        D = b0Var8;
        b0 b0Var9 = new b0("ENUM", 8);
        E = b0Var9;
        b0 b0Var10 = new b0("MESSAGE", 9);
        F = b0Var10;
        G = new b0[]{b0Var, b0Var2, b0Var3, b0Var4, b0Var5, b0Var6, b0Var7, b0Var8, b0Var9, b0Var10};
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) G.clone();
    }
}
