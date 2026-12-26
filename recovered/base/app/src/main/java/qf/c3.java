package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c3 {
    public static final c3 C;
    public static final /* synthetic */ c3[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c3 f30563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c3 f30564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c3 f30565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c3 f30566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c3 f30567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c3 f30568f;

    static {
        c3 c3Var = new c3("NONE", 0);
        f30563a = c3Var;
        c3 c3Var2 = new c3("OK", 1);
        f30564b = c3Var2;
        c3 c3Var3 = new c3("GRACE_PERIOD", 2);
        f30565c = c3Var3;
        c3 c3Var4 = new c3("ON_HOLD", 3);
        f30566d = c3Var4;
        c3 c3Var5 = new c3("SUSPENDED", 4);
        f30567e = c3Var5;
        c3 c3Var6 = new c3("PENDING", 5);
        f30568f = c3Var6;
        c3 c3Var7 = new c3("NOT_ACTIVE", 6);
        C = c3Var7;
        c3[] c3VarArr = {c3Var, c3Var2, c3Var3, c3Var4, c3Var5, c3Var6, c3Var7};
        D = c3VarArr;
        cf.j3.h(c3VarArr);
    }

    public static c3 valueOf(String str) {
        return (c3) Enum.valueOf(c3.class, str);
    }

    public static c3[] values() {
        return (c3[]) D.clone();
    }
}
