package com.google.android.gms.internal.ads;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jn1 implements tb1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f9448e = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ah1 f9449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f9451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f9452d;

    public jn1(gg1 gg1Var) {
        this.f9449a = hn1.c(yg1.H(zg1.b(gg1Var.N.f9056a), gg1Var.O));
        ig1 ig1Var = gg1Var.N;
        this.f9450b = ig1Var.f9057b;
        this.f9451c = gg1Var.P.b();
        if (ig1Var.f9058c.equals(wb1.P)) {
            this.f9452d = Arrays.copyOf(f9448e, 1);
        } else {
            this.f9452d = new byte[0];
        }
    }

    public jn1(lg1 lg1Var) {
        String strValueOf = String.valueOf(lg1Var.N.f11324d);
        this.f9449a = new wc("HMAC".concat(strValueOf), new SecretKeySpec(((pn1) lg1Var.O.f11737b).b(), "HMAC"));
        og1 og1Var = lg1Var.N;
        this.f9450b = og1Var.f11322b;
        this.f9451c = lg1Var.P.b();
        if (og1Var.f11323c.equals(mc1.K)) {
            this.f9452d = Arrays.copyOf(f9448e, 1);
        } else {
            this.f9452d = new byte[0];
        }
    }

    public jn1(wc wcVar, int i4) throws InvalidAlgorithmParameterException {
        this.f9449a = wcVar;
        this.f9450b = i4;
        this.f9451c = new byte[0];
        this.f9452d = new byte[0];
        wcVar.a(i4, new byte[0]);
    }
}
