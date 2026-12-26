package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gq1 extends e81 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hq1 f8348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e81 f8349c;

    public gq1(iq1 iq1Var) {
        super(1);
        this.f8348b = new hq1(iq1Var);
        this.f8349c = a();
    }

    public final lo1 a() {
        hq1 hq1Var = this.f8348b;
        if (hq1Var.hasNext()) {
            return new lo1(hq1Var.b());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8349c != null;
    }

    @Override // com.google.android.gms.internal.ads.e81
    public final byte zza() {
        e81 e81Var = this.f8349c;
        if (e81Var == null) {
            throw new NoSuchElementException();
        }
        byte bZza = e81Var.zza();
        if (!this.f8349c.hasNext()) {
            this.f8349c = a();
        }
        return bZza;
    }
}
