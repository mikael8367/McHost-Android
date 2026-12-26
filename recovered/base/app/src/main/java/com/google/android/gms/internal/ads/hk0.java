package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.android.gms.ads.MobileAds;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hk0 implements ja1 {
    public final /* synthetic */ jk0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f8671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jq0 f8672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hq0 f8673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vt0 f8675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nq0 f8676f;

    public hk0(jk0 jk0Var, long j, jq0 jq0Var, hq0 hq0Var, String str, vt0 vt0Var, nq0 nq0Var) {
        this.f8671a = j;
        this.f8672b = jq0Var;
        this.f8673c = hq0Var;
        this.f8674d = str;
        this.f8675e = vt0Var;
        this.f8676f = nq0Var;
        Objects.requireNonNull(jk0Var);
        this.C = jk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0069 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:30:0x0065, B:32:0x0069, B:34:0x0074, B:38:0x007e, B:40:0x0085, B:42:0x0097, B:43:0x00b6, B:45:0x00ba, B:47:0x00bc, B:55:0x00f2, B:56:0x00fb, B:50:0x00d7, B:52:0x00db, B:54:0x00e5), top: B:60:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:30:0x0065, B:32:0x0069, B:34:0x0074, B:38:0x007e, B:40:0x0085, B:42:0x0097, B:43:0x00b6, B:45:0x00ba, B:47:0x00bc, B:55:0x00f2, B:56:0x00fb, B:50:0x00d7, B:52:0x00db, B:54:0x00e5), top: B:60:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:30:0x0065, B:32:0x0069, B:34:0x0074, B:38:0x007e, B:40:0x0085, B:42:0x0097, B:43:0x00b6, B:45:0x00ba, B:47:0x00bc, B:55:0x00f2, B:56:0x00fb, B:50:0x00d7, B:52:0x00db, B:54:0x00e5), top: B:60:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba A[Catch: all -> 0x007b, DONT_GENERATE, TryCatch #0 {all -> 0x007b, blocks: (B:30:0x0065, B:32:0x0069, B:34:0x0074, B:38:0x007e, B:40:0x0085, B:42:0x0097, B:43:0x00b6, B:45:0x00ba, B:47:0x00bc, B:55:0x00f2, B:56:0x00fb, B:50:0x00d7, B:52:0x00db, B:54:0x00e5), top: B:60:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:30:0x0065, B:32:0x0069, B:34:0x0074, B:38:0x007e, B:40:0x0085, B:42:0x0097, B:43:0x00b6, B:45:0x00ba, B:47:0x00bc, B:55:0x00f2, B:56:0x00fb, B:50:0x00d7, B:52:0x00db, B:54:0x00e5), top: B:60:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.ja1
    public final void g(Throwable th2) {
        int i4;
        v7.z1 z1Var;
        Integer numValueOf;
        long j;
        int i10;
        v7.z1 z1VarK;
        int i11;
        v7.z1 z1Var2;
        jk0 jk0Var = this.C;
        jk0Var.f9412a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f8671a;
        if (th2 instanceof TimeoutException) {
            i4 = 2;
        } else if (th2 instanceof bk0) {
            i4 = 3;
        } else if (th2 instanceof CancellationException) {
            i4 = 4;
        } else if (th2 instanceof uq0) {
            i4 = 5;
        } else {
            if (th2 instanceof ug0) {
                i4 = s80.k(th2).f34185a == 3 ? 1 : 6;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.v2)).booleanValue() && (th2 instanceof zi0) && (z1Var = ((zi0) th2).f15679b) != null) {
                    numValueOf = Integer.valueOf(z1Var.f34185a);
                }
                synchronized (jk0Var) {
                    try {
                        if (jk0Var.f9416e) {
                            i10 = i4;
                            jk0Var.f9413b.p(this.f8672b, this.f8673c, i10, th2 instanceof zi0 ? (zi0) th2 : null, jElapsedRealtime);
                            j = jElapsedRealtime;
                        } else {
                            j = jElapsedRealtime;
                            i10 = i4;
                        }
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.R9)).booleanValue()) {
                            wt0 wt0Var = jk0Var.f9414c;
                            vt0 vt0Var = this.f8675e;
                            nq0 nq0Var = this.f8676f;
                            hq0 hq0Var = this.f8673c;
                            wt0Var.a(vt0Var.a(nq0Var, hq0Var, false, "", "", hq0Var.f8752n, null, null), hq0Var.f8773x0);
                        }
                        if (jk0Var.f9418g) {
                            return;
                        }
                        LinkedHashMap linkedHashMap = jk0Var.f9415d;
                        hq0 hq0Var2 = this.f8673c;
                        linkedHashMap.put(hq0Var2, new ik0(this.f8674d, hq0Var2.f8740f0, i10, j, numValueOf));
                        z1VarK = s80.k(th2);
                        i11 = z1VarK.f34185a;
                        if ((i11 != 3 || i11 == 0) && (z1Var2 = z1VarK.f34188d) != null && !z1Var2.f34187c.equals(MobileAds.ERROR_DOMAIN)) {
                        }
                        jk0Var.f9417f.c(hq0Var2, j, z1VarK, false);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            i4 = 6;
        }
        numValueOf = null;
        synchronized (jk0Var) {
            if (jk0Var.f9416e) {
                i10 = i4;
                jk0Var.f9413b.p(this.f8672b, this.f8673c, i10, th2 instanceof zi0 ? (zi0) th2 : null, jElapsedRealtime);
                j = jElapsedRealtime;
            } else {
                j = jElapsedRealtime;
                i10 = i4;
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.R9)).booleanValue()) {
                wt0 wt0Var2 = jk0Var.f9414c;
                vt0 vt0Var2 = this.f8675e;
                nq0 nq0Var2 = this.f8676f;
                hq0 hq0Var3 = this.f8673c;
                wt0Var2.a(vt0Var2.a(nq0Var2, hq0Var3, false, "", "", hq0Var3.f8752n, null, null), hq0Var3.f8773x0);
            }
            if (jk0Var.f9418g) {
                return;
            }
            LinkedHashMap linkedHashMap2 = jk0Var.f9415d;
            hq0 hq0Var4 = this.f8673c;
            linkedHashMap2.put(hq0Var4, new ik0(this.f8674d, hq0Var4.f8740f0, i10, j, numValueOf));
            z1VarK = s80.k(th2);
            i11 = z1VarK.f34185a;
            z1VarK = i11 != 3 ? s80.k(new zi0(13, z1VarK.f34188d)) : s80.k(new zi0(13, z1VarK.f34188d));
            jk0Var.f9417f.c(hq0Var4, j, z1VarK, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public final void mo41zzb(Object obj) {
        long j;
        jk0 jk0Var = this.C;
        jk0Var.f9412a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f8671a;
        synchronized (jk0Var) {
            try {
                if (jk0Var.f9416e) {
                    jk0Var.f9413b.p(this.f8672b, this.f8673c, 0, null, jElapsedRealtime);
                    j = jElapsedRealtime;
                } else {
                    j = jElapsedRealtime;
                }
                if (jk0Var.f9418g) {
                    return;
                }
                hq0 hq0Var = this.f8673c;
                synchronized (jk0Var) {
                    ik0 ik0Var = (ik0) jk0Var.f9415d.get(hq0Var);
                    if (ik0Var != null && ik0Var.f9074c == 8) {
                        ((ik0) jk0Var.f9415d.get(hq0Var)).f9075d = j;
                    } else {
                        jk0Var.f9415d.put(hq0Var, new ik0(this.f8674d, hq0Var.f8740f0, 0, j, null));
                    }
                    jk0Var.f9417f.c(hq0Var, j, null, true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
