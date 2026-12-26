package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ib0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v7.a2 f8983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ao f8984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f8985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f8986e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v7.m2 f8988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bundle f8989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u00 f8990i;
    public u00 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u00 f8991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ti0 f8992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ListenableFuture f8993m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public my f8994n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f8995o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f8996p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e9.a f8997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public double f8998r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public go f8999s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public go f9000t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f9001u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f9004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f9005y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final q.u f9002v = new q.u(0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q.u f9003w = new q.u(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f8987f = Collections.EMPTY_LIST;

    public static ib0 l(us usVar) {
        hb0 hb0Var;
        us usVar2;
        try {
            v7.a2 a2VarZzn = usVar.zzn();
            if (a2VarZzn == null) {
                usVar2 = usVar;
                hb0Var = null;
            } else {
                usVar2 = usVar;
                hb0Var = new hb0(a2VarZzn, usVar2);
            }
            return m(hb0Var, usVar2.zzo(), (View) n(usVar2.zzp()), usVar2.zze(), usVar2.zzf(), usVar2.zzg(), usVar2.x3(), usVar2.zzi(), (View) n(usVar2.a()), usVar2.zzr(), usVar2.zzl(), usVar2.zzm(), usVar2.zzk(), usVar2.zzh(), usVar2.zzj(), usVar2.d());
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Failed to get native ad assets from unified ad mapper", e10);
            return null;
        }
    }

    public static ib0 m(hb0 hb0Var, ao aoVar, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, e9.a aVar, String str4, String str5, double d10, go goVar, String str6, float f10) {
        ib0 ib0Var = new ib0();
        ib0Var.f8982a = 6;
        ib0Var.f8983b = hb0Var;
        ib0Var.f8984c = aoVar;
        ib0Var.f8985d = view;
        ib0Var.o("headline", str);
        ib0Var.f8986e = list;
        ib0Var.o("body", str2);
        ib0Var.f8989h = bundle;
        ib0Var.o("call_to_action", str3);
        ib0Var.f8995o = view2;
        ib0Var.f8997q = aVar;
        ib0Var.o("store", str4);
        ib0Var.o(InAppPurchaseMetaData.KEY_PRICE, str5);
        ib0Var.f8998r = d10;
        ib0Var.f8999s = goVar;
        ib0Var.o("advertiser", str6);
        synchronized (ib0Var) {
            ib0Var.f9004x = f10;
        }
        return ib0Var;
    }

    public static Object n(e9.a aVar) {
        if (aVar == null) {
            return null;
        }
        return e9.b.G1(aVar);
    }

    public final synchronized String a() {
        return p("headline");
    }

    public final go b() {
        List list = this.f8986e;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.f8986e.get(0);
        if (obj instanceof IBinder) {
            return vn.i4((IBinder) obj);
        }
        return null;
    }

    public final synchronized String c() {
        return p("body");
    }

    public final synchronized Bundle d() {
        try {
            if (this.f8989h == null) {
                this.f8989h = new Bundle();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f8989h;
    }

    public final synchronized String e() {
        return p("call_to_action");
    }

    public final synchronized String f() {
        return p("advertiser");
    }

    public final synchronized String g() {
        return this.f9001u;
    }

    public final synchronized u00 h() {
        return this.f8990i;
    }

    public final synchronized u00 i() {
        return this.j;
    }

    public final synchronized u00 j() {
        return this.f8991k;
    }

    public final synchronized ti0 k() {
        return this.f8992l;
    }

    public final synchronized void o(String str, String str2) {
        try {
            if (str2 == null) {
                this.f9003w.remove(str);
            } else {
                this.f9003w.put(str, str2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized String p(String str) {
        return (String) this.f9003w.get(str);
    }

    public final synchronized int q() {
        return this.f8982a;
    }

    public final synchronized v7.a2 r() {
        return this.f8983b;
    }

    public final synchronized ao s() {
        return this.f8984c;
    }
}
