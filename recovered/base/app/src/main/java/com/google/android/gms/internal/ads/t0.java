package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f13018g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13019h;

    public final void a() {
        this.f13015d = 0L;
        this.f13016e = 0L;
        this.f13017f = 0L;
        this.f13019h = 0;
        Arrays.fill(this.f13018g, false);
    }

    public final boolean b() {
        return this.f13015d > 15 && this.f13019h == 0;
    }

    public final void c(long j) {
        long j10 = this.f13015d;
        if (j10 == 0) {
            this.f13012a = j;
        } else if (j10 == 1) {
            long j11 = j - this.f13012a;
            this.f13013b = j11;
            this.f13017f = j11;
            this.f13016e = 1L;
        } else {
            long j12 = j - this.f13014c;
            long jAbs = Math.abs(j12 - this.f13013b);
            int i4 = (int) (j10 % 15);
            boolean[] zArr = this.f13018g;
            if (jAbs <= 1000000) {
                this.f13016e++;
                this.f13017f += j12;
                if (zArr[i4]) {
                    zArr[i4] = false;
                    this.f13019h--;
                }
            } else if (!zArr[i4]) {
                zArr[i4] = true;
                this.f13019h++;
            }
        }
        this.f13015d++;
        this.f13014c = j;
    }
}
