package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends o implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8466f;

    public h(int i4, ii iiVar, int i10, k kVar, int i11) {
        int i12;
        super(i4, iiVar, i10);
        this.f8465e = yy1.H(i11, kVar.B) ? 1 : 0;
        jy1 jy1Var = this.f11069d;
        int i13 = jy1Var.f9567v;
        int i14 = -1;
        if (i13 != -1 && (i12 = jy1Var.f9568w) != -1) {
            i14 = i13 * i12;
        }
        this.f8466f = i14;
    }

    @Override // com.google.android.gms.internal.ads.o
    public final /* bridge */ /* synthetic */ boolean a(o oVar) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f8466f, ((h) obj).f8466f);
    }

    @Override // com.google.android.gms.internal.ads.o
    public final int zza() {
        return this.f8465e;
    }
}
