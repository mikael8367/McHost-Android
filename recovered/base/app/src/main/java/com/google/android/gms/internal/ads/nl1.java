package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nl1 implements cg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nl1 f10933a = new nl1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wf1 f10934b = new wf1(ff1.class, zb1.class, he1.X);

    @Override // com.google.android.gms.internal.ads.cg1
    public final Object a(rb1 rb1Var, u50 u50Var) throws GeneralSecurityException {
        if (!fg1.b(rb1Var)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        if (rb1Var.f12372c.get(hf1.class) != null) {
            throw new ClassCastException();
        }
        rb1Var.n();
        return new km1();
    }

    @Override // com.google.android.gms.internal.ads.cg1
    public final Class zza() {
        return zb1.class;
    }

    @Override // com.google.android.gms.internal.ads.cg1
    public final Class zzb() {
        return zb1.class;
    }
}
