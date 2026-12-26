package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import cf.j3;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.ads.f10;
import com.google.android.gms.internal.ads.ga0;
import com.google.android.gms.internal.ads.ig0;
import com.google.android.gms.internal.ads.iu;
import com.google.android.gms.internal.ads.kp;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.lp;
import com.google.android.gms.internal.ads.oi0;
import com.google.android.gms.internal.ads.q70;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.v90;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.z00;
import e9.b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import u7.f;
import v7.r;
import x8.a;
import x9.v;
import y7.c;
import y7.e;
import y7.i;
import y7.j;
import y7.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AdOverlayInfoParcel extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new v(8);
    public static final AtomicLong U = new AtomicLong(0);
    public static final ConcurrentHashMap V = new ConcurrentHashMap();
    public final boolean C;
    public final String D;
    public final c E;
    public final int F;
    public final int G;
    public final String H;
    public final a8.a I;
    public final String J;
    public final f K;
    public final kp L;
    public final String M;
    public final String N;
    public final String O;
    public final q70 P;
    public final v90 Q;
    public final iu R;
    public final boolean S;
    public final long T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v7.a f5899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f5900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u00 f5901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lp f5902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5903f;

    public AdOverlayInfoParcel(f10 f10Var, a8.a aVar, String str, String str2, iu iuVar) {
        this.f5898a = null;
        this.f5899b = null;
        this.f5900c = null;
        this.f5901d = f10Var;
        this.L = null;
        this.f5902e = null;
        this.f5903f = null;
        this.C = false;
        this.D = null;
        this.E = null;
        this.F = 14;
        this.G = 5;
        this.H = null;
        this.I = aVar;
        this.J = null;
        this.K = null;
        this.M = str;
        this.N = str2;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = iuVar;
        this.S = false;
        this.T = U.getAndIncrement();
    }

    public static AdOverlayInfoParcel e(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) j3.n(bundleExtra, "com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", AdOverlayInfoParcel.class);
        } catch (Exception e10) {
            if (!((Boolean) r.f34166e.f34169c.a(yl.Xe)).booleanValue()) {
                return null;
            }
            u7.k.C.f33314h.d("AdOverlayInfoParcel.getFromIntent", e10);
            return null;
        }
    }

    public static final b f(Object obj) {
        if (((Boolean) r.f34166e.f34169c.a(yl.Xe)).booleanValue()) {
            return null;
        }
        return new b(obj);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 2, this.f5898a, i4);
        v7.a aVar = this.f5899b;
        g1.y(parcel, 3, f(aVar));
        k kVar = this.f5900c;
        g1.y(parcel, 4, f(kVar));
        u00 u00Var = this.f5901d;
        g1.y(parcel, 5, f(u00Var));
        lp lpVar = this.f5902e;
        g1.y(parcel, 6, f(lpVar));
        g1.D(parcel, 7, this.f5903f);
        g1.J(parcel, 8, 4);
        parcel.writeInt(this.C ? 1 : 0);
        g1.D(parcel, 9, this.D);
        c cVar = this.E;
        g1.y(parcel, 10, f(cVar));
        g1.J(parcel, 11, 4);
        parcel.writeInt(this.F);
        g1.J(parcel, 12, 4);
        parcel.writeInt(this.G);
        g1.D(parcel, 13, this.H);
        g1.C(parcel, 14, this.I, i4);
        g1.D(parcel, 16, this.J);
        g1.C(parcel, 17, this.K, i4);
        kp kpVar = this.L;
        g1.y(parcel, 18, f(kpVar));
        g1.D(parcel, 19, this.M);
        g1.D(parcel, 24, this.N);
        g1.D(parcel, 25, this.O);
        q70 q70Var = this.P;
        g1.y(parcel, 26, f(q70Var));
        v90 v90Var = this.Q;
        g1.y(parcel, 27, f(v90Var));
        iu iuVar = this.R;
        g1.y(parcel, 28, f(iuVar));
        g1.J(parcel, 29, 4);
        parcel.writeInt(this.S ? 1 : 0);
        g1.J(parcel, 30, 8);
        long j = this.T;
        parcel.writeLong(j);
        g1.L(parcel, iK);
        ul ulVar = yl.Xe;
        r rVar = r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            V.put(Long.valueOf(j), new i(aVar, kVar, u00Var, kpVar, lpVar, cVar, q70Var, v90Var, iuVar, ky.f9966d.schedule(new j(j), ((Integer) rVar.f34169c.a(yl.Ze)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(ga0 ga0Var, u00 u00Var, int i4, a8.a aVar, String str, f fVar, String str2, String str3, String str4, q70 q70Var, oi0 oi0Var, String str5) {
        this.f5898a = null;
        this.f5899b = null;
        this.f5900c = ga0Var;
        this.f5901d = u00Var;
        this.L = null;
        this.f5902e = null;
        this.C = false;
        if (((Boolean) r.f34166e.f34169c.a(yl.B1)).booleanValue()) {
            this.f5903f = null;
            this.D = null;
        } else {
            this.f5903f = str2;
            this.D = str3;
        }
        this.E = null;
        this.F = i4;
        this.G = 1;
        this.H = null;
        this.I = aVar;
        this.J = str;
        this.K = fVar;
        this.M = str5;
        this.N = null;
        this.O = str4;
        this.P = q70Var;
        this.Q = null;
        this.R = oi0Var;
        this.S = false;
        this.T = U.getAndIncrement();
    }

    public AdOverlayInfoParcel(ig0 ig0Var, u00 u00Var, a8.a aVar) {
        this.f5900c = ig0Var;
        this.f5901d = u00Var;
        this.F = 1;
        this.I = aVar;
        this.f5898a = null;
        this.f5899b = null;
        this.L = null;
        this.f5902e = null;
        this.f5903f = null;
        this.C = false;
        this.D = null;
        this.E = null;
        this.G = 1;
        this.H = null;
        this.J = null;
        this.K = null;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = false;
        this.T = U.getAndIncrement();
    }

    public AdOverlayInfoParcel(v7.a aVar, z00 z00Var, kp kpVar, lp lpVar, c cVar, f10 f10Var, boolean z2, int i4, String str, a8.a aVar2, v90 v90Var, oi0 oi0Var, boolean z8) {
        this.f5898a = null;
        this.f5899b = aVar;
        this.f5900c = z00Var;
        this.f5901d = f10Var;
        this.L = kpVar;
        this.f5902e = lpVar;
        this.f5903f = null;
        this.C = z2;
        this.D = null;
        this.E = cVar;
        this.F = i4;
        this.G = 3;
        this.H = str;
        this.I = aVar2;
        this.J = null;
        this.K = null;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = v90Var;
        this.R = oi0Var;
        this.S = z8;
        this.T = U.getAndIncrement();
    }

    public AdOverlayInfoParcel(v7.a aVar, z00 z00Var, kp kpVar, lp lpVar, c cVar, f10 f10Var, boolean z2, int i4, String str, String str2, a8.a aVar2, v90 v90Var, oi0 oi0Var) {
        this.f5898a = null;
        this.f5899b = aVar;
        this.f5900c = z00Var;
        this.f5901d = f10Var;
        this.L = kpVar;
        this.f5902e = lpVar;
        this.f5903f = str2;
        this.C = z2;
        this.D = str;
        this.E = cVar;
        this.F = i4;
        this.G = 3;
        this.H = null;
        this.I = aVar2;
        this.J = null;
        this.K = null;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = v90Var;
        this.R = oi0Var;
        this.S = false;
        this.T = U.getAndIncrement();
    }

    public AdOverlayInfoParcel(v7.a aVar, k kVar, c cVar, f10 f10Var, boolean z2, int i4, a8.a aVar2, v90 v90Var, oi0 oi0Var) {
        this.f5898a = null;
        this.f5899b = aVar;
        this.f5900c = kVar;
        this.f5901d = f10Var;
        this.L = null;
        this.f5902e = null;
        this.f5903f = null;
        this.C = z2;
        this.D = null;
        this.E = cVar;
        this.F = i4;
        this.G = 2;
        this.H = null;
        this.I = aVar2;
        this.J = null;
        this.K = null;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = v90Var;
        this.R = oi0Var;
        this.S = false;
        this.T = U.getAndIncrement();
    }

    public AdOverlayInfoParcel(e eVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z2, String str2, IBinder iBinder5, int i4, int i10, String str3, a8.a aVar, String str4, f fVar, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z8, long j) {
        this.f5898a = eVar;
        this.f5903f = str;
        this.C = z2;
        this.D = str2;
        this.F = i4;
        this.G = i10;
        this.H = str3;
        this.I = aVar;
        this.J = str4;
        this.K = fVar;
        this.M = str5;
        this.N = str6;
        this.O = str7;
        this.S = z8;
        this.T = j;
        if (((Boolean) r.f34166e.f34169c.a(yl.Xe)).booleanValue()) {
            i iVar = (i) V.remove(Long.valueOf(j));
            if (iVar != null) {
                this.f5899b = iVar.f36541a;
                this.f5900c = iVar.f36542b;
                this.f5901d = iVar.f36543c;
                this.L = iVar.f36544d;
                this.f5902e = iVar.f36545e;
                this.P = iVar.f36547g;
                this.Q = iVar.f36548h;
                this.R = iVar.f36549i;
                this.E = iVar.f36546f;
                iVar.j.cancel(false);
                return;
            }
            throw new NullPointerException("AdOverlayObjects is null");
        }
        this.f5899b = (v7.a) b.G1(b.z1(iBinder));
        this.f5900c = (k) b.G1(b.z1(iBinder2));
        this.f5901d = (u00) b.G1(b.z1(iBinder3));
        this.L = (kp) b.G1(b.z1(iBinder6));
        this.f5902e = (lp) b.G1(b.z1(iBinder4));
        this.E = (c) b.G1(b.z1(iBinder5));
        this.P = (q70) b.G1(b.z1(iBinder7));
        this.Q = (v90) b.G1(b.z1(iBinder8));
        this.R = (iu) b.G1(b.z1(iBinder9));
    }

    public AdOverlayInfoParcel(e eVar, v7.a aVar, k kVar, c cVar, a8.a aVar2, f10 f10Var, v90 v90Var, String str) {
        this.f5898a = eVar;
        this.f5899b = aVar;
        this.f5900c = kVar;
        this.f5901d = f10Var;
        this.L = null;
        this.f5902e = null;
        this.f5903f = null;
        this.C = false;
        this.D = null;
        this.E = cVar;
        this.F = -1;
        this.G = 4;
        this.H = null;
        this.I = aVar2;
        this.J = null;
        this.K = null;
        this.M = str;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = v90Var;
        this.R = null;
        this.S = false;
        this.T = U.getAndIncrement();
    }
}
