package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sq0 f12966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc1 f12967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f12968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioTrack f12969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kx1 f12973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f12974i;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Method f12977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f12978n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f12979o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f12980p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f12981q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f12982r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12983s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12984t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f12985u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f12986v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f12987w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f12988x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f12989y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f12990z;

    public sx1(sq0 sq0Var, bc1 bc1Var, AudioTrack audioTrack, int i4, int i10, int i11) {
        this.f12966a = sq0Var;
        this.f12967b = bc1Var;
        this.f12969d = audioTrack;
        try {
            this.f12977m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f12968c = new long[10];
        this.f12990z = -9223372036854775807L;
        this.f12989y = -9223372036854775807L;
        this.f12973h = new kx1(audioTrack, sq0Var);
        int sampleRate = audioTrack.getSampleRate();
        this.f12970e = sampleRate;
        boolean zD = zr0.d(i4);
        this.f12972g = zD;
        this.f12971f = zD ? zr0.v(sampleRate, i11 / i10) : -9223372036854775807L;
        this.f12981q = 0L;
        this.f12982r = 0L;
        this.f12985u = -9223372036854775807L;
        this.f12986v = -9223372036854775807L;
        this.f12979o = 0L;
        this.f12978n = 0L;
        this.f12974i = 1.0f;
        this.j = -9223372036854775807L;
    }

    public final void a(long j) {
        long j10 = this.j;
        if (j10 == -9223372036854775807L || j < j10) {
            return;
        }
        long jRound = j - j10;
        String str = zr0.f15760a;
        float f10 = this.f12974i;
        if (f10 != 1.0f) {
            jRound = Math.round(jRound / ((double) f10));
        }
        long jT = zr0.t(jRound);
        this.f12967b.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - jT;
        this.j = -9223372036854775807L;
        px1 px1Var = (px1) this.f12966a.f12909b;
        zg0 zg0Var = px1Var.f11776i;
        zg0Var.getClass();
        if (Thread.currentThread() == zg0Var.f15667a) {
            zg0 zg0Var2 = px1Var.f11776i;
            cf.e4 e4Var = new cf.e4();
            e4Var.f3573a = jCurrentTimeMillis;
            zg0Var2.c(-1, e4Var);
            zg0Var2.d();
        }
    }

    public final long b(long j) {
        long jY;
        int i4 = this.f12984t;
        int i10 = this.f12970e;
        if (i4 == 0) {
            jY = this.f12985u != -9223372036854775807L ? zr0.v(i10, d()) : zr0.v(i10, c());
        } else {
            jY = zr0.y(this.f12974i, j + this.f12975k);
        }
        long jMax = Math.max(0L, jY - this.f12978n);
        return this.f12985u != -9223372036854775807L ? Math.min(zr0.v(i10, this.f12988x), jMax) : jMax;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    public final long c() {
        if (this.f12985u != -9223372036854775807L) {
            return Math.min(this.f12988x, d());
        }
        this.f12967b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f12980p >= 5) {
            AudioTrack audioTrack = this.f12969d;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    if (this.f12981q > playbackHeadPosition) {
                        this.f12982r++;
                    }
                    this.f12981q = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || this.f12981q <= 0 || playState != 3) {
                    this.f12986v = -9223372036854775807L;
                    if (this.f12981q > playbackHeadPosition) {
                        this.f12982r++;
                    }
                    this.f12981q = playbackHeadPosition;
                } else if (this.f12986v == -9223372036854775807L) {
                    this.f12986v = jElapsedRealtime;
                }
            }
            this.f12980p = jElapsedRealtime;
        }
        return this.f12981q + (this.f12982r << 32);
    }

    public final long d() {
        if (this.f12969d.getPlayState() == 2) {
            return this.f12987w;
        }
        this.f12967b.getClass();
        return this.f12987w + zr0.w(zr0.y(this.f12974i, zr0.u(SystemClock.elapsedRealtime()) - this.f12985u), this.f12970e, 1000000L, RoundingMode.UP);
    }
}
