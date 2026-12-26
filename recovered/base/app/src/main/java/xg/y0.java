package xg;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f36214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y0 f36215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y0 f36216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y0[] f36217d;

    static {
        y0 y0Var = new y0("START", 0);
        f36214a = y0Var;
        y0 y0Var2 = new y0("STOP", 1);
        f36215b = y0Var2;
        y0 y0Var3 = new y0("STOP_AND_RESET_REPLAY_CACHE", 2);
        f36216c = y0Var3;
        y0[] y0VarArr = {y0Var, y0Var2, y0Var3};
        f36217d = y0VarArr;
        j3.h(y0VarArr);
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) f36217d.clone();
    }
}
