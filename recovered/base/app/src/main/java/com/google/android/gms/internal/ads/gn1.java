package com.google.android.gms.internal.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gn1 f8326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gn1 f8327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gn1 f8328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ gn1[] f8329d;

    /* JADX INFO: Fake field, exist only in values array */
    gn1 EF0;

    static {
        gn1 gn1Var = new gn1("SHA1", 0);
        gn1 gn1Var2 = new gn1("SHA224", 1);
        gn1 gn1Var3 = new gn1("SHA256", 2);
        f8326a = gn1Var3;
        gn1 gn1Var4 = new gn1("SHA384", 3);
        f8327b = gn1Var4;
        gn1 gn1Var5 = new gn1("SHA512", 4);
        f8328c = gn1Var5;
        f8329d = new gn1[]{gn1Var, gn1Var2, gn1Var3, gn1Var4, gn1Var5};
    }

    public static gn1[] values() {
        return (gn1[]) f8329d.clone();
    }
}
