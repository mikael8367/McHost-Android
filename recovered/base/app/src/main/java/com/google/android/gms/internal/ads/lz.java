package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lz implements yj1 {
    public boolean C;
    public Uri D;
    public volatile jj E;
    public boolean F = false;
    public boolean G = false;
    public cm1 H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ep1 f10392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InputStream f10396f;

    public lz(Context context, ep1 ep1Var, String str, int i4) {
        this.f10391a = context;
        this.f10392b = ep1Var;
        this.f10393c = str;
        this.f10394d = i4;
        new AtomicLong(-1L);
        this.f10395e = ((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue();
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final long a(cm1 cm1Var) throws IOException {
        Long l10;
        if (this.C) {
            throw new IOException("Attempt to open an already open CacheDataSource.");
        }
        this.C = true;
        Uri uri = cm1Var.f6921a;
        this.D = uri;
        this.H = cm1Var;
        this.E = jj.e(uri);
        ul ulVar = yl.f15312z5;
        v7.r rVar = v7.r.f34166e;
        gj gjVarI = null;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (this.E != null) {
                this.E.D = cm1Var.f6923c;
                this.E.E = this.f10393c;
                this.E.F = this.f10394d;
                gjVarI = u7.k.C.j.i(this.E);
            }
            if (gjVarI != null && gjVarI.e()) {
                this.F = gjVarI.zzg();
                this.G = gjVarI.g();
                if (!b()) {
                    this.f10396f = gjVarI.f();
                    return -1L;
                }
            }
        } else if (this.E != null) {
            this.E.D = cm1Var.f6923c;
            this.E.E = this.f10393c;
            this.E.F = this.f10394d;
            if (this.E.C) {
                l10 = (Long) rVar.f34169c.a(yl.B5);
            } else {
                l10 = (Long) rVar.f34169c.a(yl.A5);
            }
            long jLongValue = l10.longValue();
            u7.k.C.f33316k.getClass();
            SystemClock.elapsedRealtime();
            lj ljVarL = bc1.l(this.f10391a, this.E);
            try {
                try {
                    nj njVar = (nj) ljVarL.f10714a.get(jLongValue, TimeUnit.MILLISECONDS);
                    njVar.getClass();
                    this.F = njVar.f10908c;
                    this.G = njVar.f10910e;
                    if (!b()) {
                        this.f10396f = njVar.f10906a;
                    }
                } catch (InterruptedException unused) {
                    ljVarL.cancel(false);
                    Thread.currentThread().interrupt();
                } catch (ExecutionException | TimeoutException unused2) {
                    ljVarL.cancel(false);
                }
            } catch (Throwable unused3) {
            }
            u7.k.C.f33316k.getClass();
            SystemClock.elapsedRealtime();
            throw null;
        }
        if (this.E != null) {
            Map map = cm1Var.f6922b;
            long j = cm1Var.f6923c;
            long j10 = cm1Var.f6924d;
            int i4 = cm1Var.f6925e;
            Uri uri2 = Uri.parse(this.E.f9403a);
            iz.Q(uri2, "The uri must be set.");
            this.H = new cm1(uri2, map, j, j10, i4);
        }
        return this.f10392b.a(this.H);
    }

    public final boolean b() {
        if (!this.f10395e) {
            return false;
        }
        ul ulVar = yl.C5;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || this.F) {
            return ((Boolean) rVar.f34169c.a(yl.D5)).booleanValue() && !this.G;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) throws IOException {
        if (!this.C) {
            throw new IOException("Attempt to read closed CacheDataSource.");
        }
        InputStream inputStream = this.f10396f;
        return inputStream != null ? inputStream.read(bArr, i4, i10) : this.f10392b.f(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final Uri zzc() {
        return this.D;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void zzd() throws IOException {
        if (!this.C) {
            throw new IOException("Attempt to close an already closed CacheDataSource.");
        }
        this.C = false;
        this.D = null;
        InputStream inputStream = this.f10396f;
        if (inputStream == null) {
            this.f10392b.zzd();
        } else {
            b9.b.d(inputStream);
            this.f10396f = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void m(wt1 wt1Var) {
    }
}
