package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iu1 implements fv1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final r71 f9166p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zg f9167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final og f9168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.k f9169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f9175i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f9176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f9177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w71 f9178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap f9179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9180o;

    static {
        s61 s61Var = v61.f13811b;
        Object[] objArr = {"file", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "data", "android.resource", "rawresource", "asset"};
        r41.o(objArr, 6);
        f9166p = v61.p(objArr, 6);
    }

    public iu1() {
        androidx.datastore.preferences.protobuf.k kVar = new androidx.datastore.preferences.protobuf.k(1);
        this.f9167a = new zg();
        this.f9168b = new og();
        this.f9169c = kVar;
        long jU = zr0.u(50000L);
        this.f9170d = jU;
        long jU2 = zr0.u(1000L);
        this.f9171e = jU2;
        this.f9172f = jU;
        this.f9173g = jU;
        this.f9174h = jU2;
        this.f9175i = jU2;
        this.j = zr0.u(WebViewScreenCapture.CACHE_TTL_MS);
        this.f9176k = jU2;
        this.f9177l = zr0.u(0L);
        this.f9179n = new ConcurrentHashMap();
        this.f9178m = w71.a(w71.f14129d);
        this.f9180o = -1L;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final w a(qw1 qw1Var) {
        return new ju0(this, qw1Var);
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final boolean b(ev1 ev1Var) {
        long jMin;
        boolean z2;
        int i4;
        boolean z8 = ev1Var.f7747f;
        long jRound = ev1Var.f7745d;
        float f10 = ev1Var.f7746e;
        boolean zI = i(ev1Var);
        String str = zr0.f15760a;
        if (f10 != 1.0f) {
            jRound = Math.round(jRound / ((double) f10));
        }
        if (z8) {
            if (zI) {
                jMin = this.f9176k;
                z2 = true;
            } else {
                jMin = this.j;
                z2 = false;
            }
        } else if (zI) {
            jMin = this.f9175i;
            z2 = true;
        } else {
            jMin = this.f9174h;
            z2 = false;
        }
        long j = ev1Var.f7748g;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        if (jMin > 0 && jRound < jMin) {
            if (!z2) {
                qw1 qw1Var = ev1Var.f7742a;
                hu1 hu1Var = (hu1) this.f9179n.get(qw1Var);
                hu1Var.getClass();
                synchronized (hu1Var) {
                    i4 = hu1Var.f8798d;
                }
                int i10 = i4 * 65536;
                hu1 hu1Var2 = (hu1) this.f9179n.get(qw1Var);
                hu1Var2.getClass();
                if (i10 >= hu1Var2.f8797c) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void c(ev1 ev1Var, s[] sVarArr) {
        qw1 qw1Var = ev1Var.f7742a;
        Integer num = (Integer) this.f9178m.get(qw1Var.f12185a);
        int iIntValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        hu1 hu1Var = (hu1) this.f9179n.get(qw1Var);
        hu1Var.getClass();
        if (iIntValue == -1) {
            boolean zI = i(ev1Var);
            int length = sVarArr.length;
            int i4 = 0;
            int i10 = 0;
            while (true) {
                int i11 = 13107200;
                if (i4 >= length) {
                    break;
                }
                s sVar = sVarArr[i4];
                if (sVar != null) {
                    int i12 = sVar.zza().f9063c;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            i11 = 144310272;
                        } else if (i12 != 1) {
                            if (i12 != 2) {
                                i11 = i12 != 4 ? 131072 : 26214400;
                            } else {
                                i11 = zI ? 19660800 : 131072000;
                            }
                        }
                    }
                    i10 += i11;
                }
                i4++;
            }
            String str = zr0.f15760a;
            iIntValue = Math.max(13107200, Math.min(i10, 210239488));
        }
        hu1Var.f8797c = iIntValue;
        h();
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void d(qw1 qw1Var) {
        long id2 = Thread.currentThread().getId();
        long j = this.f9180o;
        iz.P("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id2);
        this.f9180o = id2;
        ConcurrentHashMap concurrentHashMap = this.f9179n;
        hu1 hu1Var = (hu1) concurrentHashMap.get(qw1Var);
        if (hu1Var == null) {
            hu1 hu1Var2 = new hu1();
            hu1Var2.f8795a = 1;
            concurrentHashMap.put(qw1Var, hu1Var2);
        } else {
            hu1Var.f8795a++;
        }
        hu1 hu1Var3 = (hu1) concurrentHashMap.get(qw1Var);
        hu1Var3.getClass();
        Integer num = (Integer) this.f9178m.get(qw1Var.f12185a);
        int iIntValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        hu1Var3.f8797c = iIntValue;
        hu1Var3.f8796b = false;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void e(qw1 qw1Var) {
        ConcurrentHashMap concurrentHashMap = this.f9179n;
        hu1 hu1Var = (hu1) concurrentHashMap.get(qw1Var);
        if (hu1Var != null) {
            int i4 = hu1Var.f8795a - 1;
            hu1Var.f8795a = i4;
            if (i4 == 0) {
                concurrentHashMap.remove(qw1Var);
                h();
            }
        }
        if (concurrentHashMap.isEmpty()) {
            this.f9180o = -1L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    @Override // com.google.android.gms.internal.ads.fv1
    public final boolean f(ev1 ev1Var) {
        int i4;
        boolean z2;
        int i10;
        ConcurrentHashMap concurrentHashMap = this.f9179n;
        qw1 qw1Var = ev1Var.f7742a;
        hu1 hu1Var = (hu1) concurrentHashMap.get(qw1Var);
        hu1Var.getClass();
        hu1 hu1Var2 = (hu1) this.f9179n.get(qw1Var);
        hu1Var2.getClass();
        synchronized (hu1Var2) {
            i4 = hu1Var2.f8798d;
        }
        int i11 = i4 * 65536;
        hu1 hu1Var3 = (hu1) this.f9179n.get(qw1Var);
        hu1Var3.getClass();
        int i12 = hu1Var3.f8797c;
        if (qw1Var.equals(qw1.f12184c)) {
            return i11 < i12;
        }
        boolean zI = i(ev1Var);
        long jMin = zI ? this.f9171e : this.f9170d;
        long j = zI ? this.f9173g : this.f9172f;
        float f10 = ev1Var.f7746e;
        if (f10 > 1.0f) {
            jMin = Math.min(zr0.y(f10, jMin), j);
        }
        long j10 = ev1Var.f7745d;
        if (j10 < Math.max(jMin, 500000L)) {
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            if (runtime.totalMemory() >= jMaxMemory) {
                long jFreeMemory = runtime.freeMemory();
                androidx.datastore.preferences.protobuf.k kVar = this.f9169c;
                synchronized (kVar) {
                    i10 = kVar.f1325d * 65536;
                }
                if (jFreeMemory + ((long) i10) >= jMaxMemory / 25) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            boolean z8 = !zI ? i11 >= i12 : !z2 && i11 >= i12;
            hu1Var.f8796b = z8;
            if (!z8 && zI && !z2) {
                yv0.y("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!hu1Var.f8796b && j10 < 500000) {
                yv0.A("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= j || i11 >= i12) {
            hu1Var.f8796b = false;
        }
        return hu1Var.f8796b;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final void g(qw1 qw1Var) {
        ConcurrentHashMap concurrentHashMap = this.f9179n;
        hu1 hu1Var = (hu1) concurrentHashMap.get(qw1Var);
        if (hu1Var != null) {
            int i4 = hu1Var.f8795a - 1;
            hu1Var.f8795a = i4;
            if (i4 == 0) {
                concurrentHashMap.remove(qw1Var);
                h();
            }
        }
    }

    public final void h() {
        androidx.datastore.preferences.protobuf.k kVar = this.f9169c;
        ConcurrentHashMap concurrentHashMap = this.f9179n;
        int i4 = 0;
        if (concurrentHashMap.isEmpty()) {
            synchronized (kVar) {
                kVar.J0(0);
            }
        } else {
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                i4 += ((hu1) it.next()).f8797c;
            }
            kVar.J0(i4);
        }
    }

    public final boolean i(ev1 ev1Var) {
        oh ohVar = ev1Var.f7743b;
        i2 i2Var = ohVar.b(ohVar.o(ev1Var.f7744c.f14018a, this.f9168b).f11311c, this.f9167a, 0L).f15657b.f14424b;
        if (i2Var == null) {
            return false;
        }
        String scheme = i2Var.f8879a.getScheme();
        return TextUtils.isEmpty(scheme) || f9166p.contains(scheme);
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final long zzf() {
        return this.f9177l;
    }

    @Override // com.google.android.gms.internal.ads.fv1
    public final boolean zzj() {
        Iterator it = this.f9179n.values().iterator();
        while (it.hasNext()) {
            if (((hu1) it.next()).f8796b) {
                return false;
            }
        }
        return true;
    }
}
