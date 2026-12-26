package com.google.android.gms.internal.p000firebaseauthapi;

import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y7 extends l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m3 f16987b;

    public y7(String str, m3 m3Var) {
        this.f16986a = str;
        this.f16987b = m3Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16987b != m3.f16644e;
    }

    public final String toString() {
        return c.j("(typeUrl=", this.f16986a, ", outputPrefixType=", this.f16987b.f16647a, ")");
    }
}
