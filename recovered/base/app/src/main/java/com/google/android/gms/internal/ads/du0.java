package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class du0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClientApi f7381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zq0 f7384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f7385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final au0 f7386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f7387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v7.p0 f7388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v7.q0 f7389i;
    public final Queue j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final eu0 f7390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7391l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f7392m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ScheduledExecutorService f7393n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final yr0 f7394o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f7395p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public fl0 f7396q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b9.a f7397r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ku0 f7398s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7399t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public du0(ClientApi clientApi, Context context, int i4, zq0 zq0Var, v7.v2 v2Var, v7.p0 p0Var, ScheduledExecutorService scheduledExecutorService, yr0 yr0Var, eu0 eu0Var, b9.a aVar, int i10) {
        this("none", clientApi, context, i4, zq0Var, v2Var, scheduledExecutorService, yr0Var, eu0Var, aVar, (au0) null);
        this.f7399t = i10;
        this.f7388h = p0Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    public final void a(final int i4) {
        int size;
        au0 au0Var;
        boolean z2 = true;
        int size2 = 0;
        w8.z.b(i4 > 0);
        v7.v2 v2Var = (v7.v2) this.f7385e.getAndUpdate(new UnaryOperator() { // from class: com.google.android.gms.internal.ads.ou0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                v7.v2 v2Var2 = (v7.v2) obj;
                int i10 = i4;
                if (i10 <= 0) {
                    i10 = v2Var2.f34177d;
                }
                int i11 = i10;
                v7.b3 b3Var = v2Var2.f34176c;
                return new v7.v2(v2Var2.f34174a, v2Var2.f34175b, b3Var, i11, v2Var2.f34178e);
            }
        });
        p7.a aVarA = p7.a.a(v2Var.f34175b);
        int i10 = v2Var.f34177d;
        Queue queue = this.j;
        synchronized (queue) {
            try {
                size = queue.size();
                if (queue.size() <= i4) {
                    z2 = false;
                } else if (((Boolean) v7.r.f34166e.f34169c.a(yl.B)).booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    while (size2 < i4) {
                        lu0 lu0Var = (lu0) queue.poll();
                        if (lu0Var != null) {
                            arrayList.add(lu0Var);
                        }
                        size2++;
                    }
                    queue.clear();
                    queue.addAll(arrayList);
                    size2 = arrayList.size();
                } else {
                    z2 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z2 && size > size2 && (au0Var = this.f7386f) != null) {
            int i11 = size - size2;
            if (size2 == 0) {
                i11--;
            }
            au0Var.d(this, i11);
        }
        fl0 fl0Var = this.f7396q;
        if (fl0Var == null || aVarA == null) {
            return;
        }
        this.f7397r.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = ((v7.v2) this.f7385e.get()).f34174a;
        bc0 bc0VarA = ((se0) fl0Var.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "cache_resize");
        bc0VarA.v("cs_ts", Long.toString(jCurrentTimeMillis));
        bc0VarA.v("orig_ma", Integer.toString(i10));
        bc0VarA.v("max_ads", Integer.toString(i4));
        bc0VarA.v("ad_format", aVarA.name().toLowerCase(Locale.ENGLISH));
        bc0VarA.v("ad_unit_id", str);
        bc0VarA.v("pid", null);
        bc0VarA.v("pv", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        bc0VarA.w();
    }

    public final void b(v7.b3 b3Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.G)).booleanValue()) {
            Bundle bundle = b3Var.Y;
            bundle.putInt("plcs", t());
            bundle.putInt("plbs", s());
            bundle.putString("plid", this.f7391l);
        }
    }

    public final void c(v7.z1 z1Var) {
        if (this.f7395p.get()) {
            z7.d0.f36977l.post(new cr0(this, z1Var));
        }
        this.f7392m.set(false);
        int i4 = z1Var.f34185a;
        if (i4 != 1 && i4 != 8 && i4 != 10 && i4 != 11) {
            d(true);
            return;
        }
        AtomicReference atomicReference = this.f7385e;
        int i10 = ((v7.v2) atomicReference.get()).f34175b;
        String str = ((v7.v2) atomicReference.get()).f34174a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + String.valueOf(i10).length() + 26 + 61);
        sb2.append("Preloading ");
        sb2.append(i10);
        sb2.append(", for adUnitId:");
        sb2.append(str);
        sb2.append(", Ad load failed. Stop preloading due to non-retriable error:");
        String string = sb2.toString();
        int i11 = z7.z.f37050b;
        a8.m.e(string);
        this.f7387g.set(false);
        au0 au0Var = this.f7386f;
        if (au0Var != null) {
            au0Var.a(this);
        }
        String str2 = ((v7.v2) atomicReference.get()).f34174a;
        p7.a aVarQ = q();
        fl0 fl0Var = this.f7396q;
        this.f7397r.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iS = s();
        int iT = t();
        String strG = g();
        bc0 bc0VarA = ((se0) fl0Var.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "pftla");
        bc0VarA.v("pftlat_ts", Long.toString(jCurrentTimeMillis));
        bc0VarA.v("pftlaec", Integer.toString(z1Var.f34185a));
        bc0VarA.v("ad_format", aVarQ == null ? "unknown" : aVarQ.name().toLowerCase(Locale.ENGLISH));
        bc0VarA.v("max_ads", Integer.toString(iS));
        bc0VarA.v("cache_size", Integer.toString(iT));
        bc0VarA.v("ad_unit_id", str2);
        bc0VarA.v("pid", this.f7391l);
        bc0VarA.v("pv", strG);
        bc0VarA.w();
    }

    public final void d(boolean z2) {
        eu0 eu0Var = this.f7390k;
        au0 au0Var = this.f7386f;
        if (au0Var != null) {
            if (z2) {
                eu0Var.c();
            }
            au0Var.a(this);
        } else {
            if (eu0Var.d()) {
                return;
            }
            if (z2) {
                eu0Var.c();
            }
            this.f7393n.schedule(new mu0(this), eu0Var.b(), TimeUnit.MILLISECONDS);
        }
    }

    public final void e() {
        boolean z2;
        int i4;
        int i10;
        Queue queue = this.j;
        synchronized (queue) {
            try {
                Iterator it = queue.iterator();
                z2 = false;
                i4 = 0;
                while (true) {
                    boolean z8 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    lu0 lu0Var = (lu0) it.next();
                    long j = lu0Var.f10315b;
                    long j10 = lu0Var.f10317d;
                    lu0Var.f10316c.getClass();
                    if (System.currentTimeMillis() < j + j10) {
                        z8 = false;
                    }
                    if (z8) {
                        it.remove();
                        i4++;
                    }
                }
                if (i4 > 0 && queue.isEmpty()) {
                    z2 = true;
                }
                i10 = (i4 <= 0 || !queue.isEmpty()) ? i4 : i4 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        au0 au0Var = this.f7386f;
        if (au0Var != null && i4 > 0) {
            au0Var.d(this, i10);
        }
        if (z2) {
            f();
        }
    }

    public final void f() {
        if (this.f7395p.get()) {
            z7.d0.f36977l.post(new mu0(this, 1));
        }
        this.f7393n.execute(new mu0(this, 2));
    }

    public final String g() {
        return true != "none".equals(this.f7391l) ? CommonGetHeaderBiddingToken.HB_TOKEN_VERSION : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    public final f91 h(Context context) {
        ma1 ma1VarZ;
        switch (this.f7399t) {
            case 0:
                ks ksVar = (ks) ((AtomicReference) this.f7384d.f15754d).get();
                if (ksVar == null) {
                    return r41.z(new bu0());
                }
                e9.b bVar = new e9.b(context);
                v7.e3 e3VarF = v7.e3.f();
                AtomicReference atomicReference = this.f7385e;
                fp0 fp0Var = (fp0) this.f7381a.I1(bVar, e3VarF, ((v7.v2) atomicReference.get()).f34174a, ksVar, this.f7383c);
                if (fp0Var == null) {
                    return r41.z(new bu0());
                }
                za1 za1Var = new za1();
                try {
                    b(((v7.v2) atomicReference.get()).f34176c);
                    au0 au0Var = this.f7386f;
                    if (au0Var != null) {
                        ul ulVar = yl.Y;
                        v7.r rVar = v7.r.f34166e;
                        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                            fp0Var.f8066f.D.set(new fu0(au0Var, this.f7393n, ((Long) rVar.f34169c.a(yl.f14925c0)).longValue(), this));
                        }
                    }
                    v7.v2 v2Var = (v7.v2) atomicReference.get();
                    bc0 bc0Var = new bc0(12, this, za1Var, false);
                    String str = v2Var.f34174a;
                    vi viVar = new vi();
                    viVar.f13898c = bc0Var;
                    viVar.f13897b = str;
                    fp0Var.g2(viVar);
                    fp0Var.P1(((v7.v2) atomicReference.get()).f34176c);
                    return za1Var;
                } catch (RemoteException e10) {
                    a8.m.g("Failed to load app open ad.", e10);
                    return r41.z(new bu0());
                }
            case 1:
                ks ksVar2 = (ks) ((AtomicReference) this.f7384d.f15754d).get();
                if (ksVar2 == null) {
                    return r41.z(new bu0());
                }
                e9.b bVar2 = new e9.b(context);
                v7.e3 e3Var = new v7.e3();
                AtomicReference atomicReference2 = this.f7385e;
                ul0 ul0Var = (ul0) this.f7381a.o0(bVar2, e3Var, ((v7.v2) atomicReference2.get()).f34174a, ksVar2, this.f7383c);
                if (ul0Var == null) {
                    return r41.z(new bu0());
                }
                za1 za1Var2 = new za1();
                try {
                    b(((v7.v2) atomicReference2.get()).f34176c);
                    au0 au0Var2 = this.f7386f;
                    if (au0Var2 != null) {
                        ul ulVar2 = yl.Y;
                        v7.r rVar2 = v7.r.f34166e;
                        if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                            ul0Var.f13618f.E.set(new fu0(au0Var2, this.f7393n, ((Long) rVar2.f34169c.a(yl.f14889a0)).longValue(), this));
                        }
                    }
                    v7.b3 b3Var = ((v7.v2) atomicReference2.get()).f34176c;
                    bc0 bc0Var2 = new bc0(12, this, za1Var2, false);
                    String str2 = ((v7.v2) atomicReference2.get()).f34174a;
                    gu0 gu0Var = new gu0();
                    gu0Var.f8386a = ul0Var;
                    gu0Var.f8387b = bc0Var2;
                    gu0Var.f8388c = str2;
                    ul0Var.R3(b3Var, gu0Var);
                    return za1Var2;
                } catch (RemoteException e11) {
                    a8.m.g("Failed to load interstitial ad.", e11);
                    return r41.z(new bu0());
                }
            default:
                ks ksVar3 = (ks) ((AtomicReference) this.f7384d.f15754d).get();
                if (ksVar3 == null) {
                    ma1VarZ = r41.z(new bu0());
                } else {
                    e9.b bVar3 = new e9.b(context);
                    AtomicReference atomicReference3 = this.f7385e;
                    eq0 eq0Var = (eq0) this.f7381a.N3(bVar3, ((v7.v2) atomicReference3.get()).f34174a, ksVar3, this.f7383c);
                    if (eq0Var == null) {
                        ma1VarZ = r41.z(new bu0());
                    } else {
                        za1 za1Var3 = new za1();
                        try {
                            b(((v7.v2) atomicReference3.get()).f34176c);
                            au0 au0Var3 = this.f7386f;
                            if (au0Var3 != null) {
                                ul ulVar3 = yl.Y;
                                v7.r rVar3 = v7.r.f34166e;
                                if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                                    try {
                                        try {
                                            eq0Var.f7695c.E.set(new fu0(au0Var3, this.f7393n, ((Long) rVar3.f34169c.a(yl.f14907b0)).longValue(), this));
                                        } catch (RemoteException unused) {
                                            a8.m.f("Failed to load rewarded ad.");
                                            return r41.z(new bu0());
                                        }
                                    } catch (RemoteException unused2) {
                                        a8.m.f("Failed to load rewarded ad.");
                                        return r41.z(new bu0());
                                    }
                                }
                            }
                            v7.b3 b3Var2 = ((v7.v2) atomicReference3.get()).f34176c;
                            bc0 bc0Var3 = new bc0(12, this, za1Var3, false);
                            String str3 = ((v7.v2) atomicReference3.get()).f34174a;
                            su0 su0Var = new su0();
                            su0Var.f12927a = eq0Var;
                            su0Var.f12928b = bc0Var3;
                            su0Var.f12929c = str3;
                            eq0Var.c2(b3Var2, su0Var);
                            return za1Var3;
                        } catch (RemoteException unused3) {
                        }
                    }
                }
                return ma1VarZ;
        }
    }

    public final long i() {
        switch (this.f7399t) {
            case 0:
                return ((Long) v7.r.f34166e.f34169c.a(yl.X)).longValue();
            case 1:
                return ((Long) v7.r.f34166e.f34169c.a(yl.V)).longValue();
            default:
                return ((Long) v7.r.f34166e.f34169c.a(yl.W)).longValue();
        }
    }

    public final /* bridge */ v7.w1 j(Object obj) {
        switch (this.f7399t) {
            case 0:
                try {
                    return ((zi) obj).zzg();
                } catch (RemoteException e10) {
                    int i4 = z7.z.f37050b;
                    a8.m.b("Failed to get response info for the app open ad.", e10);
                    return null;
                }
            case 1:
                try {
                    return ((v7.k0) obj).zzs();
                } catch (RemoteException e11) {
                    int i10 = z7.z.f37050b;
                    a8.m.b("Failed to get response info for  the interstitial ad.", e11);
                    return null;
                }
            default:
                try {
                    return ((jw) obj).zzl();
                } catch (RemoteException e12) {
                    int i11 = z7.z.f37050b;
                    a8.m.b("Failed to get response info for the rewarded ad.", e12);
                    return null;
                }
        }
    }

    public final void k() {
        AtomicBoolean atomicBoolean = this.f7392m;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!this.f7387g.get() || t() >= ((v7.v2) this.f7385e.get()).f34177d) {
                atomicBoolean.set(false);
            } else {
                this.f7393n.submit(new mu0(this, 5));
            }
        }
    }

    public final boolean l() {
        boolean zIsEmpty;
        ul ulVar = yl.O;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            this.f7390k.a();
        }
        if (((Boolean) rVar.f34169c.a(yl.H)).booleanValue() && this.f7386f == null) {
            v();
        } else {
            e();
        }
        Queue queue = this.j;
        synchronized (queue) {
            zIsEmpty = queue.isEmpty();
        }
        return !zIsEmpty;
    }

    public final Object m() {
        final lu0 lu0Var;
        final boolean z2;
        final lu0 lu0Var2;
        au0 au0Var;
        final int iT = t();
        Queue queue = this.j;
        synchronized (queue) {
            try {
                lu0Var = (lu0) queue.poll();
                boolean z8 = false;
                if (lu0Var != null && queue.isEmpty()) {
                    z8 = true;
                }
                z2 = z8;
                lu0Var2 = (lu0Var == null || queue.isEmpty()) ? null : (lu0) queue.peek();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Z)).booleanValue() && (au0Var = this.f7386f) != null) {
            au0Var.b(this);
        }
        this.f7397r.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int iS = s();
        final int iT2 = t();
        this.f7393n.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.nu0
            @Override // java.lang.Runnable
            public final void run() {
                lu0 lu0Var3;
                du0 du0Var = this.f10996a;
                eu0 eu0Var = du0Var.f7390k;
                ul ulVar = yl.Q;
                v7.r rVar = v7.r.f34166e;
                wl wlVar = rVar.f34169c;
                if (((Boolean) wlVar.a(ulVar)).booleanValue() && (!((Boolean) wlVar.a(yl.P)).booleanValue() || iT == 1)) {
                    eu0Var.a();
                }
                lu0 lu0Var4 = lu0Var;
                if (lu0Var4 != null && (lu0Var3 = lu0Var2) != null) {
                    p7.a aVarA = p7.a.a(((v7.v2) du0Var.f7385e.get()).f34175b);
                    v7.w1 w1VarJ = du0Var.j(lu0Var4.f10314a);
                    String str = !(w1VarJ instanceof h70) ? null : ((h70) w1VarJ).f8584d;
                    if (aVarA != null && str != null && lu0Var3.f10315b < lu0Var4.f10315b) {
                        du0Var.f7396q.t("poll_ad", "psvroc_ts", jCurrentTimeMillis, iS, iT2, str, du0Var.f7398s, du0Var.g());
                    }
                }
                au0 au0Var2 = du0Var.f7386f;
                if (au0Var2 == null) {
                    long jI = du0Var.i();
                    if (jI < 0) {
                        jI = ((Long) rVar.f34169c.a(yl.U)).longValue();
                    }
                    if (jI > 0) {
                        du0Var.f7393n.schedule(new mu0(du0Var), jI, TimeUnit.MILLISECONDS);
                    } else {
                        du0Var.v();
                    }
                } else if (!((Boolean) wlVar.a(yl.Z)).booleanValue()) {
                    au0Var2.b(du0Var);
                }
                if (z2) {
                    du0Var.f();
                }
            }
        });
        if (lu0Var == null) {
            return null;
        }
        return lu0Var.f10314a;
    }

    public final void n() {
        this.f7387g.set(true);
        this.f7395p.set(true);
        au0 au0Var = this.f7386f;
        if (au0Var != null) {
            au0Var.d(this, 0);
        } else {
            this.f7393n.submit(new mu0(this));
        }
    }

    public final String o() {
        lu0 lu0Var;
        Queue queue = this.j;
        synchronized (queue) {
            lu0Var = (lu0) queue.peek();
        }
        Object obj = lu0Var == null ? null : lu0Var.f10314a;
        v7.w1 w1VarJ = obj == null ? null : j(obj);
        if (w1VarJ instanceof h70) {
            return ((h70) w1VarJ).f8584d;
        }
        return null;
    }

    public final void p(int i4) {
        w8.z.b(i4 >= 5);
        eu0 eu0Var = this.f7390k;
        synchronized (eu0Var) {
            w8.z.b(i4 > 0);
            eu0Var.f7723d = i4;
        }
    }

    public final p7.a q() {
        return p7.a.a(((v7.v2) this.f7385e.get()).f34175b);
    }

    public final String r() {
        return ((v7.v2) this.f7385e.get()).f34174a;
    }

    public final int s() {
        return ((v7.v2) this.f7385e.get()).f34177d;
    }

    public final int t() {
        int size;
        Queue queue = this.j;
        synchronized (queue) {
            size = queue.size();
        }
        return size;
    }

    public final boolean u() {
        long jCurrentTimeMillis;
        long j;
        if (!this.f7387g.get() || this.f7392m.get() || t() >= s()) {
            return false;
        }
        eu0 eu0Var = this.f7390k;
        synchronized (eu0Var) {
            eu0Var.f7725f.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
            j = eu0Var.f7724e;
        }
        return jCurrentTimeMillis >= j && !eu0Var.d();
    }

    public final void v() {
        e();
        AtomicBoolean atomicBoolean = this.f7392m;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!this.f7387g.get() || t() >= ((v7.v2) this.f7385e.get()).f34177d) {
                atomicBoolean.set(false);
            } else {
                w();
            }
        }
    }

    public final void w() {
        f91 f91VarH;
        Activity activityK = u7.k.C.f33313g.k();
        if (activityK == null) {
            String strValueOf = String.valueOf(((v7.v2) this.f7385e.get()).f34174a);
            int i4 = z7.z.f37050b;
            a8.m.f("Empty activity context at preloading: ".concat(strValueOf));
            f91VarH = h(this.f7382b);
        } else {
            f91VarH = h(activityK);
        }
        f91VarH.a(new ka1(0, f91VarH, new sq0(this, 2)), this.f7393n);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public du0(String str, ClientApi clientApi, Context context, int i4, zq0 zq0Var, v7.v2 v2Var, v7.q0 q0Var, ScheduledExecutorService scheduledExecutorService, yr0 yr0Var, eu0 eu0Var, b9.a aVar, au0 au0Var, int i10) {
        this(str, clientApi, context, i4, zq0Var, v2Var, scheduledExecutorService, yr0Var, eu0Var, aVar, au0Var);
        this.f7399t = i10;
        this.f7389i = q0Var;
    }

    public du0(String str, ClientApi clientApi, Context context, int i4, zq0 zq0Var, v7.v2 v2Var, ScheduledExecutorService scheduledExecutorService, yr0 yr0Var, eu0 eu0Var, b9.a aVar, au0 au0Var) {
        Queue priorityQueue;
        this.f7391l = str;
        this.f7381a = clientApi;
        this.f7382b = context;
        this.f7383c = i4;
        this.f7384d = zq0Var;
        AtomicReference atomicReference = new AtomicReference(v2Var);
        this.f7385e = atomicReference;
        int iMax = Math.max(1, v2Var.f34177d);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.h0)).booleanValue()) {
            priorityQueue = new qu0();
        } else {
            priorityQueue = new PriorityQueue(iMax, d.M);
        }
        this.j = priorityQueue;
        this.f7387g = new AtomicBoolean(true);
        this.f7392m = new AtomicBoolean(false);
        this.f7393n = scheduledExecutorService;
        this.f7394o = yr0Var;
        this.f7390k = eu0Var;
        this.f7395p = new AtomicBoolean(true);
        this.f7397r = aVar;
        ju0 ju0Var = new ju0(v2Var.f34174a, p7.a.a(((v7.v2) atomicReference.get()).f34175b));
        ju0Var.f9495c = str;
        this.f7398s = new ku0(ju0Var);
        this.f7386f = au0Var;
    }
}
