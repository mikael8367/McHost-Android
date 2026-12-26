package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u5 {
    public static final u5 C;
    public static final u5 D;
    public static final u5 E;
    public static final u5 F;
    public static final u5 G;
    public static final u5 H;
    public static final u5 I;
    public static final /* synthetic */ u5[] J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u5 f31043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u5 f31044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u5 f31045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u5 f31046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u5 f31047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u5 f31048f;

    static {
        u5 u5Var = new u5("WRONG_LOGIN", 0);
        f31043a = u5Var;
        u5 u5Var2 = new u5("BAD_EMAIL", 1);
        f31044b = u5Var2;
        u5 u5Var3 = new u5("WEAK_PASSWORD", 2);
        f31045c = u5Var3;
        u5 u5Var4 = new u5("EMAIL_TAKEN", 3);
        f31046d = u5Var4;
        u5 u5Var5 = new u5("OTHER_METHOD", 4);
        f31047e = u5Var5;
        u5 u5Var6 = new u5("ALREADY_LINKED", 5);
        f31048f = u5Var6;
        u5 u5Var7 = new u5("TOO_MANY", 6);
        C = u5Var7;
        u5 u5Var8 = new u5("NETWORK", 7);
        D = u5Var8;
        u5 u5Var9 = new u5("CANCELLED", 8);
        E = u5Var9;
        u5 u5Var10 = new u5("NOT_AVAILABLE", 9);
        F = u5Var10;
        u5 u5Var11 = new u5("DISABLED", 10);
        G = u5Var11;
        u5 u5Var12 = new u5("RECENT_LOGIN", 11);
        H = u5Var12;
        u5 u5Var13 = new u5("UNKNOWN", 12);
        I = u5Var13;
        u5[] u5VarArr = {u5Var, u5Var2, u5Var3, u5Var4, u5Var5, u5Var6, u5Var7, u5Var8, u5Var9, u5Var10, u5Var11, u5Var12, u5Var13};
        J = u5VarArr;
        cf.j3.h(u5VarArr);
    }

    public static u5 valueOf(String str) {
        return (u5) Enum.valueOf(u5.class, str);
    }

    public static u5[] values() {
        return (u5[]) J.clone();
    }
}
