package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g40 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8177b;

    public /* synthetic */ g40(Object obj, int i4) {
        this.f8176a = i4;
        this.f8177b = obj;
    }

    private final void a() {
        q70 q70Var = (q70) this.f8177b;
        synchronized (q70Var) {
            int i4 = z7.z.f37050b;
            a8.m.c("Timeout waiting for show call succeed to be called.");
            q70Var.i(new ia0("Timeout for show call succeed."));
            q70Var.f11947d = true;
        }
    }

    private final void b() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ig0 ig0Var = (ig0) this.f8177b;
        u00 u00Var = ig0Var.f9053d;
        gg0 gg0Var = ig0Var.f9052c;
        synchronized (gg0Var) {
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("platform", "ANDROID");
                    String str = gg0Var.f8280k;
                    if (!TextUtils.isEmpty(str)) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12);
                        sb2.append("afma-sdk-a-v");
                        sb2.append(str);
                        jSONObject.put("sdkVersion", sb2.toString());
                    }
                    jSONObject.put("internalSdkVersion", gg0Var.f8279i);
                    jSONObject.put("osVersion", Build.VERSION.RELEASE);
                    jSONObject.put("adapters", gg0Var.f8274d.a());
                    ul ulVar = yl.f14954db;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        String str2 = u7.k.C.f33314h.f7770g;
                        if (!TextUtils.isEmpty(str2)) {
                            jSONObject.put("plugin", str2);
                        }
                    }
                    long j = gg0Var.f8286q;
                    u7.k kVar = u7.k.C;
                    kVar.f33316k.getClass();
                    if (j < System.currentTimeMillis() / 1000) {
                        gg0Var.f8284o = "{}";
                    }
                    jSONObject.put("networkExtras", gg0Var.f8284o);
                    jSONObject.put("adSlots", gg0Var.i());
                    jSONObject.put("appInfo", gg0Var.f8275e.w());
                    String str3 = kVar.f33314h.g().n().f6375e;
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("cld", new JSONObject(str3));
                    }
                    if (((Boolean) rVar.f34169c.a(yl.Sa)).booleanValue() && (jSONObject2 = gg0Var.f8285p) != null) {
                        String string = jSONObject2.toString();
                        StringBuilder sb3 = new StringBuilder(string.length() + 13);
                        sb3.append("Server data: ");
                        sb3.append(string);
                        String string2 = sb3.toString();
                        int i4 = z7.z.f37050b;
                        a8.m.a(string2);
                        jSONObject.put("serverData", gg0Var.f8285p);
                    }
                    if (((Boolean) rVar.f34169c.a(yl.Ra)).booleanValue()) {
                        jSONObject.put("openAction", gg0Var.f8291v);
                        jSONObject.put("gesture", gg0Var.f8287r);
                    }
                    jSONObject.put("isGamRegisteredTestDevice", kVar.f33320o.g());
                    a8.f fVar = v7.p.f34156g.f34157a;
                    jSONObject.put("isSimulator", a8.f.t());
                    if (((Boolean) rVar.f34169c.a(yl.f14990fb)).booleanValue()) {
                        jSONObject.put("uiStorage", new JSONObject(gg0Var.f8293x));
                    }
                    if (!TextUtils.isEmpty((CharSequence) rVar.f34169c.a(yl.f15021hb))) {
                        jSONObject.put("gmaDisk", (JSONObject) gg0Var.f8278h.f10374b);
                    }
                    if (!TextUtils.isEmpty((CharSequence) rVar.f34169c.a(yl.f15005gb))) {
                        jSONObject.put("userDisk", (JSONObject) gg0Var.f8277g.f10374b);
                    }
                } catch (JSONException e10) {
                    u7.k.C.f33314h.e("Inspector.toJson", e10);
                    int i10 = z7.z.f37050b;
                    a8.m.g("Ad inspector encountered an error", e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        u00Var.zzc("window.inspectorInfo", jSONObject.toString());
    }

    private final /* synthetic */ void c() {
        tg0 tg0Var = (tg0) this.f8177b;
        AtomicReference atomicReference = tg0Var.f13250d;
        synchronized (atomicReference) {
            try {
                if (((String) atomicReference.get()).isEmpty()) {
                    atomicReference.set(tg0Var.b());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void d() {
        eh0 eh0Var = (eh0) this.f8177b;
        synchronized (eh0Var.f8657b) {
            try {
                if (eh0Var.f8658c) {
                    return;
                }
                eh0Var.f8658c = true;
                ij ijVar = new ij(eh0Var.C, u7.k.C.f33325t.n(), eh0Var, eh0Var, 2);
                eh0Var.f8661f = ijVar;
                ijVar.c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x0017, B:8:0x001b, B:13:0x0024, B:18:0x002f, B:20:0x0033, B:22:0x0039, B:24:0x0043, B:26:0x004d, B:28:0x005e, B:27:0x0052, B:29:0x0060, B:31:0x006f, B:33:0x0076, B:37:0x0082, B:43:0x0090, B:44:0x0097), top: B:52:0x0017 }] */
    private final void e() {
        int i4;
        long j;
        String strU;
        TelephonyManager telephonyManager;
        lj0 lj0Var = (lj0) this.f8177b;
        b0 b0Var = (b0) lj0Var.f10239a.get();
        if (b0Var != null) {
            int iB = lj0Var.f10241c.b();
            c0 c0Var = b0Var.f6387a;
            synchronized (c0Var) {
                try {
                    if (c0Var.H != iB || c0Var.I == null) {
                        c0Var.H = iB;
                        if (iB != 1 && iB != 0 && iB != 8) {
                            if (c0Var.I == null) {
                                Context context = c0Var.f6724a;
                                String str = zr0.f15760a;
                                if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                                    strU = r41.u(Locale.getDefault().getCountry());
                                } else {
                                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                    if (TextUtils.isEmpty(networkCountryIso)) {
                                        strU = r41.u(Locale.getDefault().getCountry());
                                    } else {
                                        strU = r41.u(networkCountryIso);
                                    }
                                }
                                c0Var.I = strU;
                            }
                            c0Var.F = c0Var.a(iB);
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            int i10 = c0Var.f6728e > 0 ? (int) (jElapsedRealtime - c0Var.f6729f) : 0;
                            long j10 = c0Var.C;
                            long j11 = c0Var.F;
                            if (i10 == 0) {
                                if (j10 != 0) {
                                    i4 = 0;
                                } else if (j11 != c0Var.G) {
                                    i4 = 0;
                                    j = 0;
                                    c0Var.G = j11;
                                    c0Var.f6726c.n(i4, j, j11);
                                }
                                c0Var.f6729f = jElapsedRealtime;
                                c0Var.C = 0L;
                                c0Var.E = 0L;
                                c0Var.D = 0L;
                                i0 i0Var = c0Var.f6727d;
                                ((ArrayList) i0Var.f8856f).clear();
                                i0Var.f8852b = -1;
                                i0Var.f8853c = 0;
                                i0Var.f8854d = 0;
                            }
                            i4 = i10;
                            j = j10;
                            c0Var.G = j11;
                            c0Var.f6726c.n(i4, j, j11);
                            c0Var.f6729f = jElapsedRealtime;
                            c0Var.C = 0L;
                            c0Var.E = 0L;
                            c0Var.D = 0L;
                            i0 i0Var2 = c0Var.f6727d;
                            ((ArrayList) i0Var2.f8856f).clear();
                            i0Var2.f8852b = -1;
                            i0Var2.f8853c = 0;
                            i0Var2.f8854d = 0;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private final void f() {
        jk0 jk0Var = (jk0) this.f8177b;
        synchronized (jk0Var) {
            jk0Var.f9412a.getClass();
            jk0Var.f9419h = SystemClock.elapsedRealtime() - jk0Var.f9420i;
        }
    }

    private final void g() {
        ll0 ll0Var = (ll0) this.f8177b;
        synchronized (ll0Var) {
            ll0Var.i4(3, "Signal collection timeout.");
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        xr0 xr0Var;
        switch (this.f8176a) {
            case 0:
                ((h40) this.f8177b).f8531b.f8912d.zzl();
                return;
            case 1:
                n40 n40Var = ((h40) this.f8177b).f8531b.f8912d;
                synchronized (n40Var) {
                    n40Var.c();
                    n40Var.E = true;
                }
                return;
            case 2:
                w40 w40Var = (w40) this.f8177b;
                zo zoVar = w40Var.f14076q.f10539d;
                if (zoVar == null) {
                    return;
                }
                try {
                    v7.k0 k0Var = (v7.k0) w40Var.f14078s.zzb();
                    e9.b bVar = new e9.b(w40Var.f14071l);
                    Parcel parcelG1 = zoVar.g1();
                    vh.e(parcelG1, k0Var);
                    vh.e(parcelG1, bVar);
                    zoVar.G1(parcelG1, 1);
                    return;
                } catch (RemoteException e10) {
                    int i4 = z7.z.f37050b;
                    a8.m.d("RemoteException when notifyAdLoad is called", e10);
                    return;
                }
            case 3:
                ((x50) this.f8177b).f14445c = false;
                return;
            case 4:
                k60 k60Var = (k60) this.f8177b;
                iz.H(k60Var.f9723c);
                k60Var.D = true;
                return;
            case 5:
                s60 s60Var = (s60) this.f8177b;
                synchronized (s60Var) {
                    try {
                        za1 za1Var = s60Var.f12696f;
                        if (za1Var.isDone()) {
                            return;
                        }
                        za1Var.d(Boolean.TRUE);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 6:
                z60 z60Var = (z60) this.f8177b;
                synchronized (z60Var.f15573a) {
                    try {
                        if (z60Var.F) {
                            return;
                        }
                        z60Var.F = true;
                        z60Var.a();
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 7:
                a();
                return;
            case 8:
                ((lb0) this.f8177b).i();
                return;
            case 9:
                pb0 pb0Var = (pb0) this.f8177b;
                if (pb0Var.C == null) {
                    View view = new View(pb0Var.f11588d.getContext());
                    pb0Var.C = view;
                    view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                }
                if (pb0Var.f11588d != pb0Var.C.getParent()) {
                    pb0Var.f11588d.addView(pb0Var.C);
                    return;
                }
                return;
            case 10:
                zc0 zc0Var = (zc0) this.f8177b;
                try {
                    zc0Var.getClass();
                    w8.z.d("#008 Must be called on the main UI thread.");
                    zc0Var.j4();
                    db0 db0Var = zc0Var.f15622c;
                    if (db0Var != null) {
                        db0Var.n();
                    }
                    zc0Var.f15622c = null;
                    zc0Var.f15620a = null;
                    zc0Var.f15621b = null;
                    zc0Var.f15623d = true;
                    return;
                } catch (RemoteException e11) {
                    int i10 = z7.z.f37050b;
                    a8.m.i("#007 Could not call remote method.", e11);
                    return;
                }
            case 11:
                String str = u7.k.C.f33314h.g().n().f6375e;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                my myVar = (my) this.f8177b;
                if (zIsEmpty) {
                    myVar.c(new Exception());
                    return;
                } else {
                    myVar.b(str);
                    return;
                }
            case 12:
                b();
                return;
            case 13:
                c();
                return;
            case 14:
                ((dh0) this.f8177b).a();
                return;
            case 15:
                ((dh0) this.f8177b).a();
                return;
            case 16:
                zq0 zq0Var = (zq0) this.f8177b;
                q20 q20Var = ((q20) zq0Var.f15753c).f11837b;
                nn1.d((Context) zq0Var.f15752b, Context.class);
                vf vfVar = new vf(q20Var);
                mt1 mt1Var = q20Var.f11856m;
                a20 a20Var = q20Var.f11835a;
                x30 x30Var = (x30) vfVar.f13881b;
                Context context = a20Var.f6100b;
                nn1.c(context);
                jy jyVar = ky.f9964b;
                nn1.c(jyVar);
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                jt1 jt1VarB = mt1.b(x30Var);
                a8.a aVar = a20Var.f6099a;
                nn1.c(aVar);
                zq0 zq0Var2 = new zq0(context, jyVar, jyVar2, jt1VarB, aVar, vfVar, (se0) mt1Var.zzb());
                z7.d0 d0Var = u7.k.C.f33309c;
                if (z7.d0.e(context.getPackageName())) {
                    jyVar2.execute(new g40(zq0Var2, 17));
                    return;
                }
                vf vfVar2 = new vf(zq0Var2, 25);
                nn1.c(context);
                nn1.c(aVar);
                jyVar.execute(new g40(new eh0(context, aVar, vfVar2), 18));
                return;
            case 17:
                ((zq0) this.f8177b).x();
                return;
            case 18:
                d();
                return;
            case 19:
                e();
                return;
            case 20:
                f();
                return;
            case 21:
                g();
                return;
            case 22:
                boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15022hc)).booleanValue();
                Throwable th4 = (Throwable) this.f8177b;
                if (zBooleanValue) {
                    u7.k.C.f33314h.f("TopicsSignalUnsampled.fetchTopicsSignal", th4);
                    return;
                } else {
                    u7.k.C.f33314h.e("TopicsSignal.fetchTopicsSignal", th4);
                    return;
                }
            case 23:
                ((cp0) this.f8177b).f6957d.m(s80.M(6, null, null));
                return;
            case 24:
                ((hp0) this.f8177b).f8718d.m(s80.M(6, null, null));
                return;
            case 25:
                ((rl0) this.f8177b).zzg();
                return;
            case 26:
                ((wp0) this.f8177b).f14281d.m(s80.M(6, null, null));
                return;
            case 27:
                ((yp0) this.f8177b).zzg();
                return;
            case 28:
                ((cq0) this.f8177b).f6970d.m(s80.M(6, null, null));
                return;
            default:
                xr0 xr0Var2 = (xr0) this.f8177b;
                yr0 yr0Var = xr0Var2.f14633d;
                synchronized (yr0Var) {
                    try {
                        ScheduledFuture scheduledFuture = xr0Var2.f14632c;
                        xr0Var = scheduledFuture != null ? (xr0) yr0Var.f15369c.remove(scheduledFuture) : null;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                if (xr0Var != null) {
                    xr0Var2.f14633d.f15368b.execute(xr0Var2.f14630a);
                    return;
                }
                return;
        }
    }
}
