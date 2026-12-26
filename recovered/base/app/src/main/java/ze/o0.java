package ze;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {
    public static final /* synthetic */ o0[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f37407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f37408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f37409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o0 f37410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o0 f37411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o0 f37412f;

    static {
        o0 o0Var = new o0("MEMORY", 0);
        f37407a = o0Var;
        o0 o0Var2 = new o0("PORT", 1);
        f37408b = o0Var2;
        o0 o0Var3 = new o0("PLUGIN", 2);
        f37409c = o0Var3;
        o0 o0Var4 = new o0("MODS", 3);
        f37410d = o0Var4;
        o0 o0Var5 = new o0("NETWORK", 4);
        f37411e = o0Var5;
        o0 o0Var6 = new o0("UNKNOWN", 5);
        f37412f = o0Var6;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3, o0Var4, o0Var5, o0Var6};
        C = o0VarArr;
        j3.h(o0VarArr);
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) C.clone();
    }
}
