package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 implements ja0 {
    public final Object C;
    public final Object D;
    public final Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8032f;

    public fj0() {
        this.f8028b = new HashMap();
        this.f8029c = new HashMap();
        this.f8030d = new HashMap();
        this.f8031e = new HashSet();
        this.f8032f = new HashSet();
        this.C = new HashSet();
        this.D = new HashMap();
        this.E = new WeakHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) {
        boolean z8;
        float f10;
        boolean z10;
        rq0 rq0Var = (rq0) this.f8032f;
        vp vpVar = (vp) this.C;
        r20 r20Var = (r20) r41.d0((my) this.f8029c);
        u00 u00Var = (u00) this.f8031e;
        u00Var.T0(true);
        boolean z11 = this.f8027a;
        boolean zA = z11 ? vpVar.a(true) : true;
        boolean z12 = false;
        if (z11) {
            synchronized (vpVar) {
                z10 = vpVar.f13961b;
            }
            if (z10) {
                z12 = true;
                z8 = z12;
            } else {
                z8 = false;
                z12 = true;
            }
        } else {
            z8 = z12;
        }
        if (z12) {
            synchronized (vpVar) {
                f10 = vpVar.f13962c;
            }
        } else {
            f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f11 = f10;
        hq0 hq0Var = (hq0) this.f8030d;
        u7.f fVar = new u7.f(zA, true, z8, f11, z2, hq0Var.O, false);
        if (q70Var != null) {
            q70Var.A1();
        }
        x9.a0 a0Var = u7.k.C.f33308b;
        ga0 ga0Var = (ga0) r20Var.L0.zzb();
        int i4 = hq0Var.Q;
        if (i4 == -1) {
            v7.h3 h3Var = rq0Var.f12496k;
            if (h3Var == null) {
                int i10 = z7.z.f37050b;
                a8.m.a("Error setting app open orientation; no targeting orientation available.");
            } else {
                int i11 = h3Var.f34107a;
                if (i11 == 1) {
                    i4 = 7;
                } else if (i11 == 2) {
                    i4 = 6;
                } else {
                    int i12 = z7.z.f37050b;
                    a8.m.a("Error setting app open orientation; no targeting orientation available.");
                }
            }
        }
        a8.a aVar = (a8.a) this.f8028b;
        String str = hq0Var.B;
        lq0 lq0Var = hq0Var.f8762s;
        x9.a0.j(context, new AdOverlayInfoParcel(ga0Var, u00Var, i4, aVar, str, fVar, lq0Var.f10302b, lq0Var.f10301a, rq0Var.f12493g, q70Var, hq0Var.b() ? (oi0) this.D : null, u00Var.zzn()), true, (se0) this.E);
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        return (hq0) this.f8030d;
    }

    public fj0(a8.a aVar, my myVar, hq0 hq0Var, u00 u00Var, rq0 rq0Var, boolean z2, vp vpVar, oi0 oi0Var, se0 se0Var) {
        this.f8028b = aVar;
        this.f8029c = myVar;
        this.f8030d = hq0Var;
        this.f8031e = u00Var;
        this.f8032f = rq0Var;
        this.f8027a = z2;
        this.C = vpVar;
        this.D = oi0Var;
        this.E = se0Var;
    }
}
