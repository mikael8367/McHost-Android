package ze;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public static final i0 C;
    public static final i0 D;
    public static final i0 E;
    public static final i0 F;
    public static final i0 G;
    public static final i0 H;
    public static final i0 I;
    public static final i0 J;
    public static final i0 K;
    public static final i0 L;
    public static final i0 M;
    public static final /* synthetic */ i0[] N;
    public static final /* synthetic */ dg.b O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x9.b0 f37325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f37326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0 f37327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i0 f37328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i0 f37329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i0 f37330f;

    static {
        i0 i0Var = new i0("USER_STOP", 0);
        f37326b = i0Var;
        i0 i0Var2 = new i0("REMOTE_STOP", 1);
        f37327c = i0Var2;
        i0 i0Var3 = new i0("TIME_UP", 2);
        f37328d = i0Var3;
        i0 i0Var4 = new i0("AD_NOT_CONFIRMED", 3);
        f37329e = i0Var4;
        i0 i0Var5 = new i0("BATTERY_LOW", 4);
        f37330f = i0Var5;
        i0 i0Var6 = new i0("BATTERY_EMPTY", 5);
        C = i0Var6;
        i0 i0Var7 = new i0("EMPTY_STOP", 6);
        D = i0Var7;
        i0 i0Var8 = new i0("CRASH", 7);
        E = i0Var8;
        i0 i0Var9 = new i0("START_FAILED", 8);
        F = i0Var9;
        i0 i0Var10 = new i0("START_CANCELLED", 9);
        G = i0Var10;
        i0 i0Var11 = new i0("APP_KILLED_LOW_MEMORY", 10);
        H = i0Var11;
        i0 i0Var12 = new i0("APP_KILLED_BY_USER", 11);
        I = i0Var12;
        i0 i0Var13 = new i0("APP_KILLED_BY_SYSTEM", 12);
        J = i0Var13;
        i0 i0Var14 = new i0("APP_UPDATED", 13);
        K = i0Var14;
        i0 i0Var15 = new i0("PHONE_RESTARTED", 14);
        L = i0Var15;
        i0 i0Var16 = new i0("UNKNOWN", 15);
        M = i0Var16;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3, i0Var4, i0Var5, i0Var6, i0Var7, i0Var8, i0Var9, i0Var10, i0Var11, i0Var12, i0Var13, i0Var14, i0Var15, i0Var16};
        N = i0VarArr;
        O = j3.h(i0VarArr);
        f37325a = new x9.b0(27);
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) N.clone();
    }
}
