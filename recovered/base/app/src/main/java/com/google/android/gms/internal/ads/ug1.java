package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ug1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f13586a = new rf1(ig1.class, he1.O);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f13587b = new pf1("type.googleapis.com/google.crypto.tink.AesCmacKey", he1.L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f13588c = new af1(gg1.class, he1.M);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f13589d = new ye1("type.googleapis.com/google.crypto.tink.AesCmacKey", he1.N);

    public static wb1 a(wb1 wb1Var) {
        if (wb1Var.equals(wb1.N)) {
            return wb1.f14154d;
        }
        if (wb1Var.equals(wb1.O)) {
            return wb1.C;
        }
        if (wb1Var.equals(wb1.Q)) {
            return wb1.f14156f;
        }
        if (wb1Var.equals(wb1.P)) {
            return wb1.f14155e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(wb1Var)));
    }

    public static wb1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return wb1.N;
        }
        if (wb1Var == wb1.C) {
            return wb1.O;
        }
        if (wb1Var == wb1.f14155e) {
            return wb1.P;
        }
        if (wb1Var == wb1.f14156f) {
            return wb1.Q;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
