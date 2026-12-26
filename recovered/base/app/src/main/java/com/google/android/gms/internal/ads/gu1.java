package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8391c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8392d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8394f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8395g = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8397i = 1.0f;
    public long j = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8393e = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8396h = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f8398k = -9223372036854775807L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8399l = -9223372036854775807L;

    public /* synthetic */ gu1(long j, long j10) {
        this.f8389a = j;
        this.f8390b = j10;
    }

    public final void a() {
        long j;
        long j10 = this.f8391c;
        if (j10 != -9223372036854775807L) {
            j = this.f8392d;
            if (j == -9223372036854775807L) {
                long j11 = this.f8394f;
                if (j11 != -9223372036854775807L && j10 < j11) {
                    j10 = j11;
                }
                j = this.f8395g;
                if (j == -9223372036854775807L || j10 <= j) {
                    j = j10;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f8393e == j) {
            return;
        }
        this.f8393e = j;
        this.f8396h = j;
        this.f8398k = -9223372036854775807L;
        this.f8399l = -9223372036854775807L;
        this.j = -9223372036854775807L;
    }
}
