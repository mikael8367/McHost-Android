package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ua f9954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sq0 f9956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9962i;

    public kx1(AudioTrack audioTrack, sq0 sq0Var) {
        this.f9954a = new ua(audioTrack);
        this.f9955b = audioTrack.getSampleRate();
        this.f9956c = sq0Var;
        a(0);
    }

    public final void a(int i4) {
        this.f9957d = i4;
        long j = 10000;
        if (i4 == 0) {
            this.f9960g = 0L;
            this.f9961h = -1L;
            this.f9962i = -9223372036854775807L;
            this.f9958e = System.nanoTime() / 1000;
        } else {
            if (i4 == 1) {
                this.f9959f = 10000L;
                return;
            }
            j = (i4 == 2 || i4 == 3) ? 10000000L : 500000L;
        }
        this.f9959f = j;
    }
}
