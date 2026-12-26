package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ef1 extends ub1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wb1 f7642b;

    public ef1(String str, wb1 wb1Var) {
        this.f7641a = str;
        this.f7642b = wb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f7642b != wb1.f14156f;
    }

    public final String toString() {
        return l.c.j("(typeUrl=", this.f7641a, ", outputPrefixType=", this.f7642b.f14158b, ")");
    }
}
