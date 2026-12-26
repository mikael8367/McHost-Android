package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f31013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0 f31014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0 f31015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ t0[] f31016d;

    static {
        t0 t0Var = new t0("NONE", 0);
        f31013a = t0Var;
        t0 t0Var2 = new t0("WARN", 1);
        f31014b = t0Var2;
        t0 t0Var3 = new t0("RECOVERED", 2);
        f31015c = t0Var3;
        t0[] t0VarArr = {t0Var, t0Var2, t0Var3};
        f31016d = t0VarArr;
        cf.j3.h(t0VarArr);
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) f31016d.clone();
    }
}
