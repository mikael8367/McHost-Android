package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.webkit.ProfileStore;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.fid.Constants;
import dalvik.system.DexClassLoader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8143b;

    public /* synthetic */ g(Object obj, int i4) {
        this.f8142a = i4;
        this.f8143b = obj;
    }

    private final void a() {
        li liVar = (li) this.f8143b;
        synchronized (liVar.f10230c) {
            if (liVar.f10231d.get() && liVar.f10232e) {
                liVar.f10231d.set(false);
                int i4 = z7.z.f37050b;
                a8.m.a("App went background");
                ArrayList arrayList = liVar.f10233f;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    try {
                        ((mi) obj).M(false);
                    } catch (Exception e10) {
                        a8.m.d("", e10);
                    }
                }
            } else {
                int i11 = z7.z.f37050b;
                a8.m.a("App is still foreground");
            }
        }
    }

    private final void b() {
        ob obVar = (ob) this.f8143b;
        synchronized (obVar) {
            try {
                b1.p pVar = (b1.p) obVar.f11264c;
                if (pVar.f1846a) {
                    bi biVar = (bi) pVar.f1847b;
                    byte[] bArr = (byte[]) obVar.f11263b;
                    zh zhVar = (zh) biVar;
                    Parcel parcelG1 = zhVar.g1();
                    parcelG1.writeByteArray(bArr);
                    zhVar.G1(parcelG1, 5);
                    zh zhVar2 = (zh) ((bi) pVar.f1847b);
                    Parcel parcelG2 = zhVar2.g1();
                    parcelG2.writeInt(0);
                    zhVar2.G1(parcelG2, 6);
                    bi biVar2 = (bi) pVar.f1847b;
                    int i4 = obVar.f11262a;
                    zh zhVar3 = (zh) biVar2;
                    Parcel parcelG3 = zhVar3.g1();
                    parcelG3.writeInt(i4);
                    zhVar3.G1(parcelG3, 7);
                    zh zhVar4 = (zh) ((bi) pVar.f1847b);
                    Parcel parcelG4 = zhVar4.g1();
                    parcelG4.writeIntArray(null);
                    zhVar4.G1(parcelG4, 4);
                    zh zhVar5 = (zh) ((bi) pVar.f1847b);
                    zhVar5.G1(zhVar5.g1(), 3);
                }
            } catch (RemoteException e10) {
                a8.m.b("Clearcut log failed", e10);
            }
        }
    }

    private final void c() throws Throwable {
        LinkedHashMap linkedHashMap;
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f8143b;
        dVar.getClass();
        while (true) {
            try {
                dm dmVar = (dm) ((ArrayBlockingQueue) dVar.f15907a).take();
                cm cmVarB = dmVar.b();
                if (!TextUtils.isEmpty(cmVarB.f6917a)) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) dVar.f15908b;
                    synchronized (dmVar.f7322c) {
                        u7.k.C.f33314h.a();
                        linkedHashMap = dmVar.f7321b;
                    }
                    dVar.i(dVar.g(linkedHashMap2, linkedHashMap), cmVarB);
                }
            } catch (InterruptedException e10) {
                int i4 = z7.z.f37050b;
                a8.m.g("CsiReporter:reporter interrupted", e10);
                return;
            }
        }
    }

    private final void d() {
        v7.r rVar;
        long j;
        long j10;
        long j11;
        long j12;
        c00 c00Var = (c00) this.f8143b;
        String strS = c00.s(c00Var.f6731e);
        try {
            ul ulVar = yl.f15177r0;
            v7.r rVar2 = v7.r.f34166e;
            long jLongValue = ((Long) rVar2.f34169c.a(ulVar)).longValue() * 1000;
            long jIntValue = ((Integer) rVar2.f34169c.a(yl.A)).intValue();
            boolean zBooleanValue = ((Boolean) rVar2.f34169c.a(yl.J2)).booleanValue();
            synchronized (c00Var) {
                u7.k.C.f33316k.getClass();
                if (System.currentTimeMillis() - c00Var.E > jLongValue) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(jLongValue).length() + 27);
                    sb2.append("Timeout reached. Limit: ");
                    sb2.append(jLongValue);
                    sb2.append(" ms");
                    throw new IOException(sb2.toString());
                }
                if (c00Var.f6732f) {
                    throw new IOException("Abort requested before buffering finished. ");
                }
                if (!c00Var.C) {
                    dw1 dw1Var = c00Var.f6730d.C;
                    if (!(dw1Var != null)) {
                        throw new IOException("ExoPlayer was released during preloading.");
                    }
                    long jB1 = dw1Var.B1();
                    if (jB1 > 0) {
                        long jD1 = c00Var.f6730d.C.D1();
                        if (jD1 != c00Var.F) {
                            boolean z2 = jD1 > 0;
                            String str = c00Var.f6731e;
                            if (zBooleanValue) {
                                k00 k00Var = c00Var.f6730d;
                                j12 = (k00Var.O == null || !k00Var.O.L) ? k00Var.G : 0L;
                            } else {
                                j12 = -1;
                            }
                            long jP = zBooleanValue ? c00Var.f6730d.p() : -1L;
                            j = jIntValue;
                            rVar = rVar2;
                            j11 = jD1;
                            j10 = jB1;
                            a8.f.f287b.post(new sz(c00Var, str, strS, jD1, jB1, j12, jP, zBooleanValue ? c00Var.f6730d.q() : -1L, z2, k00.Q.get(), k00.R.get()));
                            c00Var.F = j11;
                        } else {
                            rVar = rVar2;
                            j = jIntValue;
                            j10 = jB1;
                            j11 = jD1;
                        }
                        if (j11 >= j10) {
                            a8.f.f287b.post(new wz(c00Var, c00Var.f6731e, strS, j10));
                        } else if (c00Var.f6730d.G >= j && j11 > 0) {
                        }
                    } else {
                        rVar = rVar2;
                    }
                    z7.d0.f36977l.postDelayed(new g(c00Var, 23), ((Long) rVar.f34169c.a(yl.f15193s0)).longValue());
                    return;
                }
                u7.k.C.A.f12196a.remove(c00Var.D);
            }
        } catch (Exception e10) {
            String str2 = c00Var.f6731e;
            String message = e10.getMessage();
            String strQ = s.f0.q(new StringBuilder(String.valueOf(str2).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str2, " Exception: ", message);
            int i4 = z7.z.f37050b;
            a8.m.f(strQ);
            u7.k.C.f33314h.e("VideoStreamExoPlayerCache.preload", e10);
            c00Var.a();
            c00Var.q(c00Var.f6731e, strS, "error", c00.t("error", e10));
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        com.google.android.gms.common.api.internal.z zVar;
        dv1 dv1Var;
        boolean zBooleanValue;
        String strA;
        se0 se0Var;
        ActivityManager.MemoryInfo memoryInfoI;
        boolean z2;
        ProfileStore profileStore = null;
        boolean z8 = false;
        int i4 = 1;
        switch (this.f8142a) {
            case 0:
                q qVar = (q) this.f8143b;
                if (!qVar.f11809e.A || Build.VERSION.SDK_INT < 32 || (zVar = qVar.f11811g) == null || !zVar.f6056a || (dv1Var = qVar.f11805a) == null) {
                    return;
                }
                dv1Var.C.c(10, null).a();
                return;
            case 1:
                m02 m02Var = (m02) ((f0) this.f8143b);
                for (r02 r02Var : m02Var.Q) {
                    r02Var.m(true);
                    if (r02Var.f12225g != null) {
                        r02Var.f12225g = null;
                        r02Var.f12224f = null;
                    }
                }
                ju0 ju0Var = m02Var.G;
                p2 p2Var = (p2) ju0Var.f9495c;
                if (p2Var != null) {
                    p2Var.zzf();
                    ju0Var.f9495c = null;
                }
                ju0Var.f9496d = null;
                return;
            case 2:
                ((r0) this.f8143b).f12210i.zza();
                return;
            case 3:
                ((h1) this.f8143b).f8499m--;
                return;
            case 4:
                o1 o1Var = (o1) this.f8143b;
                o1Var.f10425a.postVsyncCallback(o1Var);
                return;
            case 5:
                mf mfVar = (mf) this.f8143b;
                synchronized (mfVar.K) {
                    if (mfVar.L) {
                        return;
                    }
                    mfVar.L = true;
                    try {
                        mfVar.l();
                        break;
                    } catch (Exception e10) {
                        ((mf) this.f8143b).f10592f.c(2023, -1L, e10);
                    }
                    mf mfVar2 = (mf) this.f8143b;
                    synchronized (mfVar2.K) {
                        mfVar2.L = false;
                        break;
                    }
                    return;
                }
            case 6:
                nf nfVar = (nf) this.f8143b;
                if (nfVar.f10882b != null) {
                    return;
                }
                synchronized (nf.f10878c) {
                    if (nfVar.f10882b != null) {
                        return;
                    }
                    try {
                        zBooleanValue = ((Boolean) yl.C3.o()).booleanValue();
                        break;
                    } catch (IllegalStateException unused) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        try {
                            nf.f10879d = lx0.a(((nf) this.f8143b).f10881a.f8636a, "ADSHIELD");
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    z8 = zBooleanValue;
                    ((nf) this.f8143b).f10882b = Boolean.valueOf(z8);
                    nf.f10878c.open();
                    return;
                }
            case 7:
                ((mg) this.f8143b).c();
                return;
            case 8:
                ah ahVar = (ah) this.f8143b;
                ahVar.getClass();
                try {
                    hg hgVar = ahVar.f6225a;
                    DexClassLoader dexClassLoader = hgVar.f8638c;
                    byte[] bArr = hgVar.f8640e;
                    String str = ahVar.f6226b;
                    hgVar.f8639d.getClass();
                    byte[] bArrB = xf.b(str, bArr);
                    Charset charset = xf.f14561a;
                    Class<?> clsLoadClass = dexClassLoader.loadClass(new String(bArrB, charset));
                    if (clsLoadClass != null) {
                        byte[] bArr2 = hgVar.f8640e;
                        String str2 = ahVar.f6227c;
                        ahVar.f6225a.f8639d.getClass();
                        ahVar.f6228d = clsLoadClass.getMethod(new String(xf.b(str2, bArr2), charset), ahVar.f6229e);
                    }
                    break;
                } catch (wf | ClassNotFoundException | NoSuchMethodException | NullPointerException unused3) {
                } finally {
                    ahVar.f6230f.countDown();
                }
                return;
            case 9:
                ((fi) this.f8143b).d(3);
                return;
            case 10:
                a();
                return;
            case 11:
                ((fj) this.f8143b).o();
                return;
            case 12:
                b();
                return;
            case 13:
                c();
                return;
            case 14:
                hm hmVar = (hm) this.f8143b;
                Context context = hmVar.f8686c;
                if (hmVar.f8689f != null || context == null || (strA = p.g.a(context)) == null || strA.equals(context.getPackageName())) {
                    return;
                }
                hmVar.f29539a = context.getApplicationContext();
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(strA)) {
                    intent.setPackage(strA);
                }
                context.bindService(intent, hmVar, 33);
                return;
            case 15:
                ((lm) this.f8143b).d();
                return;
            case 16:
                v8.j jVar = (v8.j) this.f8143b;
                if (((ij) jVar.f34218b) == null) {
                    return;
                }
                ((ij) jVar.f34218b).e();
                Binder.flushPendingCommands();
                return;
            case 17:
                ((AtomicBoolean) ((y7) this.f8143b).f14789f).set(false);
                return;
            case 18:
                ((AtomicBoolean) this.f8143b).getAndSet(true);
                return;
            case 19:
                hy hyVar = (hy) this.f8143b;
                while (hyVar.f8836e.get()) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    z7.d0.f36977l.post(new g(atomicBoolean, 18));
                    try {
                        Thread.sleep(hyVar.f8837f);
                        if (!atomicBoolean.get()) {
                            ul ulVar = yl.Rf;
                            wl wlVar = v7.r.f34166e.f34169c;
                            if (((Boolean) wlVar.a(ulVar)).booleanValue() && (se0Var = hyVar.f8833b) != null) {
                                bc0 bc0VarA = se0Var.a();
                                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "panr");
                                if (((Boolean) wlVar.a(yl.f15224tg)).booleanValue() && (memoryInfoI = a8.f.i(hyVar.f8834c)) != null) {
                                    bc0VarA.v("mem_avl", String.valueOf(memoryInfoI.availMem));
                                    bc0VarA.v("mem_tt", String.valueOf(memoryInfoI.totalMem));
                                    bc0VarA.v("low_m", true != memoryInfoI.lowMemory ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                }
                                bc0VarA.y();
                            }
                            if (((Boolean) wlVar.a(yl.Sf)).booleanValue()) {
                                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                                ur urVar = new ur("Potential ANR detected", 2);
                                urVar.setStackTrace(stackTrace);
                                if (((Boolean) wlVar.a(yl.Tf)).booleanValue()) {
                                    dv.e(hyVar.f8834c).c(urVar, "AnrWatchdog", ((Integer) wlVar.a(yl.Uf)).intValue() / 100.0f);
                                } else {
                                    u7.k.C.f33314h.d("AnrWatchdog", urVar);
                                }
                            }
                        }
                        do {
                            try {
                                Thread.sleep(hyVar.f8838g);
                            } catch (InterruptedException unused4) {
                                Thread.currentThread().interrupt();
                            }
                        } while (!atomicBoolean.get());
                    } catch (InterruptedException unused5) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                return;
            case 20:
                ((vy) this.f8143b).l();
                return;
            case 21:
                yy yyVar = (yy) ((uy) this.f8143b);
                boolean z10 = yyVar.D;
                ImageView imageView = yyVar.M;
                if (z10 && imageView.getParent() != null) {
                    yyVar.f15434b.removeView(imageView);
                }
                vy vyVar = yyVar.C;
                if (vyVar == null || yyVar.L == null) {
                    return;
                }
                u7.k kVar = u7.k.C;
                kVar.f33316k.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (vyVar.getBitmap(yyVar.L) != null) {
                    yyVar.N = true;
                }
                kVar.f33316k.getClass();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (z7.z.m()) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime2).length() + 26);
                    sb2.append("Spinner frame grab took ");
                    sb2.append(jElapsedRealtime2);
                    sb2.append("ms");
                    z7.z.k(sb2.toString());
                }
                if (jElapsedRealtime2 > yyVar.f15438f) {
                    a8.m.f("Spinner frame grab crossed jank threshold! Suspending spinner.");
                    yyVar.G = false;
                    yyVar.L = null;
                    dm dmVar = yyVar.f15436d;
                    if (dmVar != null) {
                        dmVar.c("spinner_jank", Long.toString(jElapsedRealtime2));
                        return;
                    }
                    return;
                }
                return;
            case 22:
                u7.k.C.A.f12196a.remove((pz) this.f8143b);
                return;
            case 23:
                d();
                return;
            case 24:
                f10 f10Var = ((o10) this.f8143b).f11094a;
                z7.y yVar = f10Var.f7826a.f9629o0;
                yVar.f37048e = true;
                if (yVar.f37047d) {
                    yVar.a();
                }
                y7.d dVarL0 = f10Var.f7826a.l0();
                if (dVarL0 != null) {
                    dVarL0.H.removeView(dVarL0.f36531f);
                    dVarL0.l4(true);
                    return;
                }
                return;
            case 25:
                int i10 = o10.f11093e0;
                com.google.android.gms.internal.consent_sdk.d dVarA = u7.k.C.f33314h.a();
                String str3 = (String) this.f8143b;
                if (((HashSet) dVarA.f15913g).contains(str3)) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("sdkVersion", (String) dVarA.f15912f);
                linkedHashMap.put("ue", str3);
                dVarA.i(dVarA.g((LinkedHashMap) dVarA.f15908b, linkedHashMap), null);
                return;
            case 26:
                o90 o90Var = u7.k.C.f33329x;
                uu0 uu0Var = ((ti0) this.f8143b).f13264a;
                o90Var.getClass();
                o90.p(new pi0(uu0Var, i4));
                return;
            case 27:
                w10 w10Var = (w10) this.f8143b;
                se0 se0Var2 = w10Var.f14030b;
                u7.k.C.f33316k.getClass();
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                s10 s10Var = w10Var.f14029a;
                s10Var.getClass();
                if (!z7.e0.l("MULTI_PROFILE")) {
                    int i11 = z7.z.f37050b;
                    a8.m.a("WebViewFeature.MULTI_PROFILE is not supported");
                    return;
                }
                try {
                    profileStore = (ProfileStore) ProfileStore.class.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e11) {
                    String strValueOf = String.valueOf(e11.getMessage());
                    int i12 = z7.z.f37050b;
                    a8.m.a("Unable to get ProfileStore instance: ".concat(strValueOf));
                    try {
                        profileStore = (ProfileStore) Class.forName("androidx.webkit.ProfileStore$-CC").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                    } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e12) {
                        a8.m.a("Unable to get ProfileStore instance: ".concat(String.valueOf(e12.getMessage())));
                    }
                }
                if (profileStore == null) {
                    int i13 = z7.z.f37050b;
                    a8.m.f("WebViewCompat failure: No instance");
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14905ag)).booleanValue()) {
                        bc0 bc0VarA2 = se0Var2.a();
                        bc0VarA2.v(HandleInvocationsFromAdViewer.KEY_ACTION, "webview_p_f");
                        bc0VarA2.v("webview_p_f", "No instance");
                        bc0VarA2.w();
                        return;
                    }
                    return;
                }
                s10Var.f12591a = profileStore.getOrCreateProfile("GMA_WEBVIEW_PROFILE");
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14905ag)).booleanValue()) {
                    u7.k.C.f33316k.getClass();
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                    bc0 bc0VarA3 = se0Var2.a();
                    bc0VarA3.v(HandleInvocationsFromAdViewer.KEY_ACTION, "webview_p_l");
                    bc0VarA3.v("webview_p_l", Long.toString(jElapsedRealtime4));
                    bc0VarA3.w();
                    return;
                }
                return;
            case 28:
                ((y10) this.f8143b).b();
                return;
            default:
                sg0 sg0Var = (sg0) this.f8143b;
                sg0Var.getClass();
                try {
                    z7.b0 b0Var = sg0Var.f12839d;
                    b0Var.i();
                    synchronized (b0Var.f36945a) {
                        z2 = b0Var.E;
                        break;
                    }
                    if (z2) {
                        return;
                    }
                    rg0 rg0Var = sg0Var.f12837b;
                    rg0Var.f12423b = new u(rg0Var.f12422a);
                    rg0Var.a(new wy0(sg0Var));
                    return;
                } catch (Exception e13) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15000g6)).booleanValue()) {
                        if (sg0Var.f12841f == null) {
                            sg0Var.f12841f = dv.e(sg0Var.f12836a);
                        }
                        sg0Var.f12841f.b("InstallReferrerUnsampled.initializeAndReport", e13);
                        return;
                    } else {
                        if (sg0Var.f12840e == null) {
                            sg0Var.f12840e = dv.a(sg0Var.f12836a);
                        }
                        sg0Var.f12840e.b("InstallReferrer.initializeAndReport", e13);
                        return;
                    }
                }
        }
    }
}
