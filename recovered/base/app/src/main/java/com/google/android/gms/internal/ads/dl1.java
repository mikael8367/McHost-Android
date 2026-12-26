package com.google.android.gms.internal.ads;

import java.security.spec.ECParameterSpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dl1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final dl1 f7315c = new dl1("NIST_P256", te1.f13214a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final dl1 f7316d = new dl1("NIST_P384", te1.f13215b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final dl1 f7317e = new dl1("NIST_P521", te1.f13216c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ECParameterSpec f7319b;

    public dl1(String str, ECParameterSpec eCParameterSpec) {
        this.f7318a = str;
        this.f7319b = eCParameterSpec;
    }

    public final String toString() {
        return this.f7318a;
    }
}
