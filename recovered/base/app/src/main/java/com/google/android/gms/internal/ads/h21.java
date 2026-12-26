package com.google.android.gms.internal.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h21 {
    public static final /* synthetic */ h21[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h21 f8513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h21 f8514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h21 f8515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h21 f8516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h21 f8517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h21 f8518f;

    static {
        h21 h21Var = new h21("RESULT_UNKNOWN", 0);
        f8513a = h21Var;
        h21 h21Var2 = new h21("RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID", 1);
        f8514b = h21Var2;
        h21 h21Var3 = new h21("RESULT_UPDATED", 2);
        f8515c = h21Var3;
        h21 h21Var4 = new h21("RESULT_NOOP_NO_NEW_PROGRAM", 3);
        f8516d = h21Var4;
        h21 h21Var5 = new h21("RESULT_FAILURE_INVALID_RESPONSE", 4);
        f8517e = h21Var5;
        h21 h21Var6 = new h21("RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION", 5);
        f8518f = h21Var6;
        C = new h21[]{h21Var, h21Var2, h21Var3, h21Var4, h21Var5, h21Var6};
    }

    public static h21[] values() {
        return (h21[]) C.clone();
    }
}
