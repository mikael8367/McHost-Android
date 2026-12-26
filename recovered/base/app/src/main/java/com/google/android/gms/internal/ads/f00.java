package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f00 implements fv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.k f7817a = new androidx.datastore.preferences.protobuf.k(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7818b = 15000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7819c = 30000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7820d = 2500000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7821e = 5000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7823g;

    @Override // com.google.android.gms.internal.ads.fv1
    public final w a(qw1 qw1Var) {
        return this.f7817a;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final boolean b(ev1 ev1Var) {
        long j = ev1Var.f7747f ? this.f7821e : this.f7820d;
        return j <= 0 || ev1Var.f7745d >= j;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void c(ev1 ev1Var, s[] sVarArr) {
        int i4;
        this.f7822f = 0;
        for (s sVar : sVarArr) {
            if (sVar != null) {
                int i10 = this.f7822f;
                int i11 = sVar.zza().f9063c;
                if (i11 == 0) {
                    i4 = 144310272;
                } else if (i11 == 1) {
                    i4 = 13107200;
                } else if (i11 != 2) {
                    i4 = 131072;
                    if (i11 != 3 && i11 != 5 && i11 != 6) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    i4 = 131072000;
                }
                this.f7822f = i10 + i4;
            }
        }
        this.f7817a.J0(this.f7822f);
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void d(qw1 qw1Var) {
        this.f7822f = 0;
        this.f7823g = false;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void e(qw1 qw1Var) {
        this.f7822f = 0;
        this.f7823g = false;
        androidx.datastore.preferences.protobuf.k kVar = this.f7817a;
        synchronized (kVar) {
            kVar.J0(0);
        }
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final boolean f(ev1 ev1Var) {
        char c10;
        int i4;
        long j = ev1Var.f7745d;
        boolean z2 = true;
        if (j > this.f7819c) {
            c10 = 0;
        } else {
            c10 = j < this.f7818b ? (char) 2 : (char) 1;
        }
        androidx.datastore.preferences.protobuf.k kVar = this.f7817a;
        synchronized (kVar) {
            i4 = kVar.f1324c * 65536;
        }
        int i10 = this.f7822f;
        if (c10 != 2 && (c10 != 1 || !this.f7823g || i4 >= i10)) {
            z2 = false;
        }
        this.f7823g = z2;
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void g(qw1 qw1Var) {
        this.f7822f = 0;
        this.f7823g = false;
        androidx.datastore.preferences.protobuf.k kVar = this.f7817a;
        synchronized (kVar) {
            kVar.J0(0);
        }
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final long zzf() {
        return 0L;
    }
}
