package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tf f16847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final tf f16848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final tf f16849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ tf[] f16850d;

    static {
        tf tfVar = new tf("NIST_P256", 0);
        f16847a = tfVar;
        tf tfVar2 = new tf("NIST_P384", 1);
        f16848b = tfVar2;
        tf tfVar3 = new tf("NIST_P521", 2);
        f16849c = tfVar3;
        f16850d = new tf[]{tfVar, tfVar2, tfVar3};
    }

    public static tf[] values() {
        return (tf[]) f16850d.clone();
    }
}
