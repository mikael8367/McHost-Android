package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t3 implements p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13084f;

    public t3(int i4, int i10, int i11, int i12, int i13, int i14) {
        this.f13079a = i4;
        this.f13080b = i10;
        this.f13081c = i11;
        this.f13082d = i12;
        this.f13083e = i13;
        this.f13084f = i14;
    }

    public final int a() {
        int i4 = this.f13079a;
        if (i4 == 1935960438) {
            return 2;
        }
        if (i4 == 1935963489) {
            return 1;
        }
        if (i4 == 1937012852) {
            return 3;
        }
        yv0.A("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i4))));
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.p3
    public final int zza() {
        return 1752331379;
    }
}
