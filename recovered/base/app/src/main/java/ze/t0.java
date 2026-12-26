package ze;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f37462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0 f37463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0 f37464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0 f37465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0 f37466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t0[] f37467f;

    static {
        t0 t0Var = new t0("NONE", 0);
        f37462a = t0Var;
        t0 t0Var2 = new t0("BATTERY_SETTINGS", 1);
        f37463b = t0Var2;
        t0 t0Var3 = new t0("LIGHTER_START", 2);
        f37464c = t0Var3;
        t0 t0Var4 = new t0("TIME_OFFER", 3);
        f37465d = t0Var4;
        t0 t0Var5 = new t0("SEND_REPORT", 4);
        f37466e = t0Var5;
        t0[] t0VarArr = {t0Var, t0Var2, t0Var3, t0Var4, t0Var5};
        f37467f = t0VarArr;
        j3.h(t0VarArr);
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) f37467f.clone();
    }
}
