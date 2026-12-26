package com.google.android.gms.internal.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ym1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ym1 f15333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ym1 f15334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ym1 f15335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ym1[] f15336d;

    static {
        ym1 ym1Var = new ym1("NIST_P256", 0);
        f15333a = ym1Var;
        ym1 ym1Var2 = new ym1("NIST_P384", 1);
        f15334b = ym1Var2;
        ym1 ym1Var3 = new ym1("NIST_P521", 2);
        f15335c = ym1Var3;
        f15336d = new ym1[]{ym1Var, ym1Var2, ym1Var3};
    }

    public static ym1[] values() {
        return (ym1[]) f15336d.clone();
    }
}
