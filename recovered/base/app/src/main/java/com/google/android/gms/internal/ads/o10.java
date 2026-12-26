package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toolbar;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o10 extends WebViewClient implements v7.a, v90 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f11093e0 = 0;
    public q10 C;
    public r10 D;
    public kp E;
    public lp F;
    public v90 G;
    public boolean H;
    public boolean I;
    public int J;
    public String K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public y7.c Q;
    public fu R;
    public u7.a S;
    public cu T;
    public bx U;
    public se0 V;
    public u60 W;
    public boolean X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f10 f11094a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f11095a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pj f11096b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final HashSet f11097b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11098c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final oi0 f11099c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11100d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public v00 f11101d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v7.a f11102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y7.k f11103f;

    public o10(f10 f10Var, pj pjVar, boolean z2, oi0 oi0Var) {
        fu fuVar = new fu(f10Var, f10Var.L(), new rl(f10Var.getContext()));
        this.f11098c = new HashMap();
        this.f11100d = new Object();
        this.J = 0;
        this.K = "";
        this.L = "";
        this.f11096b = pjVar;
        this.f11094a = f10Var;
        this.M = z2;
        this.R = fuVar;
        this.T = null;
        this.f11097b0 = new HashSet(Arrays.asList(((String) v7.r.f34166e.f34169c.a(yl.U6)).split(",")));
        this.f11099c0 = oi0Var;
    }

    public static WebResourceResponse l() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.D1)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    public static final boolean p(f10 f10Var) {
        hq0 hq0Var = f10Var.f7826a.F;
        return hq0Var != null && hq0Var.b();
    }

    public static final boolean s(boolean z2, f10 f10Var) {
        return (!z2 || f10Var.f7826a.zzN().b() || f10Var.f7826a.zzO().equals("interstitial_mb")) ? false : true;
    }

    public final void A() {
        k10 k10Var;
        oa0 oa0Var;
        q10 q10Var = this.C;
        f10 f10Var = this.f11094a;
        if (q10Var != null && ((this.X && this.Z <= 0) || this.Y || this.I)) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue() && (oa0Var = (k10Var = f10Var.f7826a).f9625k0) != null) {
                r41.l((dm) oa0Var.f11259c, k10Var.f9623i0, "awfllc");
            }
            q10 q10Var2 = this.C;
            boolean z2 = false;
            if (!this.Y && !this.I) {
                z2 = true;
            }
            q10Var2.q(this.K, this.J, this.L, z2);
            this.C = null;
        }
        k10 k10Var2 = f10Var.f7826a;
        if (k10Var2.f9624j0 == null) {
            oa0 oa0Var2 = k10Var2.f9625k0;
            oa0Var2.getClass();
            bm bmVarD = dm.d();
            k10Var2.f9624j0 = bmVarD;
            ((HashMap) oa0Var2.f11258b).put("native:view_load", bmVarD);
        }
    }

    public final void C(y7.e eVar, boolean z2, boolean z8, String str) {
        f10 f10Var = this.f11094a;
        boolean zW0 = f10Var.f7826a.w0();
        boolean z10 = false;
        boolean z11 = s(zW0, f10Var) || z8;
        if (z11 || !z2) {
            z10 = true;
        }
        b(new AdOverlayInfoParcel(eVar, z11 ? null : this.f11102e, zW0 ? null : this.f11103f, this.Q, f10Var.f7826a.f9619e, f10Var, z10 ? null : this.G, str));
    }

    public final void b(AdOverlayInfoParcel adOverlayInfoParcel) {
        y7.e eVar;
        cu cuVar = this.T;
        boolean z2 = false;
        if (cuVar != null) {
            synchronized (cuVar.I) {
                z2 = cuVar.P != null;
            }
        }
        x9.a0 a0Var = u7.k.C.f33308b;
        x9.a0.j(this.f11094a.getContext(), adOverlayInfoParcel, !z2, this.V);
        bx bxVar = this.U;
        if (bxVar != null) {
            String str = adOverlayInfoParcel.H;
            if (str == null && (eVar = adOverlayInfoParcel.f5898a) != null) {
                str = eVar.f36533b;
            }
            ((zw) bxVar).a(str);
        }
    }

    public final void c(String str, tp tpVar) {
        synchronized (this.f11100d) {
            try {
                HashMap map = this.f11098c;
                List copyOnWriteArrayList = (List) map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    map.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(tpVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(String str) {
        synchronized (this.f11100d) {
            try {
                List list = (List) this.f11098c.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f() {
        bx bxVar = this.U;
        if (bxVar != null) {
            zw zwVar = (zw) bxVar;
            synchronized (zwVar.f15803h) {
                zwVar.f15797b.keySet();
                na1 na1VarF = r41.f(Collections.EMPTY_MAP);
                mq mqVar = new mq(zwVar, 1);
                jy jyVar = ky.f9970h;
                q91 q91VarT = r41.T(na1VarF, mqVar, jyVar);
                ListenableFuture listenableFutureR = r41.R(q91VarT, 10L, TimeUnit.SECONDS, ky.f9966d);
                q91VarT.a(new ka1(0, q91VarT, new wy0(zwVar, listenableFutureR)), jyVar);
                zw.f15795l.add(listenableFutureR);
            }
            this.U = null;
        }
        v00 v00Var = this.f11101d0;
        if (v00Var != null) {
            this.f11094a.removeOnAttachStateChangeListener(v00Var);
        }
        synchronized (this.f11100d) {
            try {
                this.f11098c.clear();
                this.f11102e = null;
                this.f11103f = null;
                this.C = null;
                this.D = null;
                this.E = null;
                this.F = null;
                this.H = false;
                this.M = false;
                this.N = false;
                this.O = false;
                this.Q = null;
                this.S = null;
                this.R = null;
                cu cuVar = this.T;
                if (cuVar != null) {
                    cuVar.B(true);
                    this.T = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0302 A[Catch: NoClassDefFoundError -> 0x0026, Exception -> 0x0029, TryCatch #16 {Exception -> 0x0029, NoClassDefFoundError -> 0x0026, blocks: (B:3:0x0016, B:5:0x0023, B:10:0x002c, B:12:0x003c, B:14:0x0043, B:16:0x004f, B:18:0x006e, B:20:0x0088, B:22:0x00a1, B:24:0x00a7, B:26:0x00ab, B:28:0x00bd, B:31:0x00c7, B:33:0x00d5, B:35:0x00ea, B:94:0x0237, B:83:0x020a, B:120:0x0302, B:123:0x0314, B:125:0x031a, B:127:0x0328, B:95:0x0270, B:96:0x02a9, B:82:0x01d4, B:52:0x014f, B:34:0x00e0, B:97:0x02aa, B:99:0x02b4, B:101:0x02ba, B:103:0x02bd, B:104:0x02be, B:105:0x02db, B:107:0x02de, B:108:0x02df, B:110:0x02ed, B:114:0x02fa, B:117:0x02fd), top: B:142:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x031a A[Catch: NoClassDefFoundError -> 0x0026, Exception -> 0x0029, TryCatch #16 {Exception -> 0x0029, NoClassDefFoundError -> 0x0026, blocks: (B:3:0x0016, B:5:0x0023, B:10:0x002c, B:12:0x003c, B:14:0x0043, B:16:0x004f, B:18:0x006e, B:20:0x0088, B:22:0x00a1, B:24:0x00a7, B:26:0x00ab, B:28:0x00bd, B:31:0x00c7, B:33:0x00d5, B:35:0x00ea, B:94:0x0237, B:83:0x020a, B:120:0x0302, B:123:0x0314, B:125:0x031a, B:127:0x0328, B:95:0x0270, B:96:0x02a9, B:82:0x01d4, B:52:0x014f, B:34:0x00e0, B:97:0x02aa, B:99:0x02b4, B:101:0x02ba, B:103:0x02bd, B:104:0x02be, B:105:0x02db, B:107:0x02de, B:108:0x02df, B:110:0x02ed, B:114:0x02fa, B:117:0x02fd), top: B:142:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0229 A[Catch: all -> 0x0232, TryCatch #9 {all -> 0x0232, blocks: (B:87:0x0217, B:89:0x0229, B:93:0x0234), top: B:136:0x0217 }] */
    public final WebResourceResponse g(String str, Map map) throws Throwable {
        WebResourceResponse webResourceResponse;
        int i4;
        InputStream qbVar;
        boolean z2;
        long j;
        InputStream inputStreamF;
        Long l10;
        Throwable th2;
        final boolean z8;
        InputStream inputStream;
        boolean z10;
        String string;
        try {
            HashMap map2 = new HashMap();
            f10 f10Var = this.f11094a;
            hq0 hq0Var = f10Var.f7826a.F;
            if (hq0Var != null) {
                map2 = hq0Var.f8771w0;
            }
            String strI = iz.i(str, f10Var.getContext(), this.f11095a0, map2);
            if (!strI.equals(str)) {
                return m(strI, map);
            }
            jj jjVarE = jj.e(Uri.parse(str));
            if (jjVarE != null) {
                HashMap map3 = new HashMap();
                webResourceResponse = null;
                map3.put("Access-Control-Allow-Origin", "*");
                map3.put("Access-Control-Expose-Headers", "*");
                Uri uri = Uri.parse(str);
                if (uri.getQueryParameterNames().contains("range")) {
                    List listO = b1.p.d(new u41('-')).o(uri.getQueryParameter("range"));
                    if (listO.size() == 2) {
                        int i10 = Integer.parseInt((String) listO.get(0));
                        int i11 = Integer.parseInt((String) listO.get(1)) + 1;
                        if (i10 > 0) {
                            jjVarE.D = i10;
                        }
                        i4 = i11 - i10;
                    } else {
                        i4 = -1;
                    }
                } else {
                    i4 = -1;
                }
                ul ulVar = yl.f15312z5;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    String strZzn = f10Var.f7826a.zzn();
                    if (strZzn == null) {
                        strZzn = "";
                    }
                    jjVarE.E = strZzn;
                    jjVarE.F = f10Var.f7826a.zzp();
                    if (jjVarE.C) {
                        l10 = (Long) rVar.f34169c.a(yl.B5);
                    } else {
                        l10 = (Long) rVar.f34169c.a(yl.A5);
                    }
                    long jLongValue = l10.longValue();
                    u7.k kVar = u7.k.C;
                    kVar.f33316k.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    lj ljVarL = bc1.l(f10Var.getContext(), jjVarE);
                    try {
                        nj njVar = (nj) ljVarL.f10714a.get(jLongValue, TimeUnit.MILLISECONDS);
                        try {
                            try {
                                map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(njVar.f10907b));
                                map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(njVar.f10908c));
                                map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(njVar.f10910e));
                                map3.put("X-Afma-Gcache-CachedBytes", Long.toString(njVar.f10909d));
                                inputStreamF = njVar.f10906a;
                                if (i4 != -1) {
                                    long j10 = i4;
                                    try {
                                        int i12 = l81.f10066a;
                                        inputStreamF = new qb(inputStreamF, j10);
                                    } catch (InterruptedException e10) {
                                        e = e10;
                                        inputStream = inputStreamF;
                                        z10 = true;
                                        try {
                                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                                                u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                                            }
                                            ljVarL.cancel(true);
                                            Thread.currentThread().interrupt();
                                            u7.k.C.f33316k.getClass();
                                            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            final int i13 = 1;
                                            final boolean z11 = z10;
                                            z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                public final /* synthetic */ o10 f14689b;

                                                {
                                                    this.f14689b = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    switch (i13) {
                                                        case 0:
                                                            this.f14689b.f11094a.P0(z11, jElapsedRealtime2);
                                                            break;
                                                        case 1:
                                                            this.f14689b.f11094a.P0(z11, jElapsedRealtime2);
                                                            break;
                                                        default:
                                                            this.f14689b.f11094a.P0(z11, jElapsedRealtime2);
                                                            break;
                                                    }
                                                }
                                            });
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime2).length() + 24);
                                            sb2.append("Cache connection took ");
                                            sb2.append(jElapsedRealtime2);
                                            sb2.append("ms");
                                            string = sb2.toString();
                                            z7.z.k(string);
                                            qbVar = inputStream;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z8 = z10;
                                            th2 = th;
                                            u7.k.C.f33316k.getClass();
                                            final long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            final int i14 = 2;
                                            z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                public final /* synthetic */ o10 f14689b;

                                                {
                                                    this.f14689b = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    switch (i14) {
                                                        case 0:
                                                            this.f14689b.f11094a.P0(z8, jElapsedRealtime3);
                                                            break;
                                                        case 1:
                                                            this.f14689b.f11094a.P0(z8, jElapsedRealtime3);
                                                            break;
                                                        default:
                                                            this.f14689b.f11094a.P0(z8, jElapsedRealtime3);
                                                            break;
                                                    }
                                                }
                                            });
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(jElapsedRealtime3).length() + 24);
                                            sb3.append("Cache connection took ");
                                            sb3.append(jElapsedRealtime3);
                                            sb3.append("ms");
                                            z7.z.k(sb3.toString());
                                            throw th2;
                                        }
                                    } catch (ExecutionException e11) {
                                        e = e11;
                                        inputStream = inputStreamF;
                                        z10 = true;
                                        try {
                                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                                                u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                                            }
                                            ljVarL.cancel(true);
                                            u7.k.C.f33316k.getClass();
                                            final long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            final int i15 = 0;
                                            final boolean z12 = z10;
                                            z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                public final /* synthetic */ o10 f14689b;

                                                {
                                                    this.f14689b = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    switch (i15) {
                                                        case 0:
                                                            this.f14689b.f11094a.P0(z12, jElapsedRealtime4);
                                                            break;
                                                        case 1:
                                                            this.f14689b.f11094a.P0(z12, jElapsedRealtime4);
                                                            break;
                                                        default:
                                                            this.f14689b.f11094a.P0(z12, jElapsedRealtime4);
                                                            break;
                                                    }
                                                }
                                            });
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(jElapsedRealtime4).length() + 24);
                                            sb4.append("Cache connection took ");
                                            sb4.append(jElapsedRealtime4);
                                            sb4.append("ms");
                                            string = sb4.toString();
                                            z7.z.k(string);
                                            qbVar = inputStream;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            z8 = z10;
                                            th2 = th;
                                            u7.k.C.f33316k.getClass();
                                            final long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            final int i16 = 2;
                                            z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                public final /* synthetic */ o10 f14689b;

                                                {
                                                    this.f14689b = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    switch (i16) {
                                                        case 0:
                                                            this.f14689b.f11094a.P0(z8, jElapsedRealtime5);
                                                            break;
                                                        case 1:
                                                            this.f14689b.f11094a.P0(z8, jElapsedRealtime5);
                                                            break;
                                                        default:
                                                            this.f14689b.f11094a.P0(z8, jElapsedRealtime5);
                                                            break;
                                                    }
                                                }
                                            });
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(jElapsedRealtime5).length() + 24);
                                            sb5.append("Cache connection took ");
                                            sb5.append(jElapsedRealtime5);
                                            sb5.append("ms");
                                            z7.z.k(sb5.toString());
                                            throw th2;
                                        }
                                    } catch (TimeoutException e12) {
                                        e = e12;
                                        inputStream = inputStreamF;
                                        z10 = true;
                                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                                            u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                                        }
                                        ljVarL.cancel(true);
                                        u7.k.C.f33316k.getClass();
                                        final long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                        final int i17 = 0;
                                        final boolean z13 = z10;
                                        z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                            public final /* synthetic */ o10 f14689b;

                                            {
                                                this.f14689b = this;
                                            }

                                            @Override // java.lang.Runnable
                                            public final /* synthetic */ void run() {
                                                switch (i17) {
                                                    case 0:
                                                        this.f14689b.f11094a.P0(z13, jElapsedRealtime6);
                                                        break;
                                                    case 1:
                                                        this.f14689b.f11094a.P0(z13, jElapsedRealtime6);
                                                        break;
                                                    default:
                                                        this.f14689b.f11094a.P0(z13, jElapsedRealtime6);
                                                        break;
                                                }
                                            }
                                        });
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(jElapsedRealtime6).length() + 24);
                                        sb6.append("Cache connection took ");
                                        sb6.append(jElapsedRealtime6);
                                        sb6.append("ms");
                                        string = sb6.toString();
                                        z7.z.k(string);
                                        qbVar = inputStream;
                                    }
                                }
                                kVar.f33316k.getClass();
                                long jElapsedRealtime7 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                z7.d0.f36977l.post(new x00(this, jElapsedRealtime7));
                                StringBuilder sb7 = new StringBuilder(String.valueOf(jElapsedRealtime7).length() + 24);
                                sb7.append("Cache connection took ");
                                sb7.append(jElapsedRealtime7);
                                sb7.append("ms");
                                z7.z.k(sb7.toString());
                                qbVar = inputStreamF;
                            } catch (Throwable th5) {
                                th2 = th5;
                                z8 = true;
                                u7.k.C.f33316k.getClass();
                                final long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                final int i18 = 2;
                                z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ o10 f14689b;

                                    {
                                        this.f14689b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        switch (i18) {
                                            case 0:
                                                this.f14689b.f11094a.P0(z8, jElapsedRealtime8);
                                                break;
                                            case 1:
                                                this.f14689b.f11094a.P0(z8, jElapsedRealtime8);
                                                break;
                                            default:
                                                this.f14689b.f11094a.P0(z8, jElapsedRealtime8);
                                                break;
                                        }
                                    }
                                });
                                StringBuilder sb8 = new StringBuilder(String.valueOf(jElapsedRealtime8).length() + 24);
                                sb8.append("Cache connection took ");
                                sb8.append(jElapsedRealtime8);
                                sb8.append("ms");
                                z7.z.k(sb8.toString());
                                throw th2;
                            }
                        } catch (InterruptedException e13) {
                            e = e13;
                            inputStream = null;
                        } catch (ExecutionException e14) {
                            e = e14;
                            inputStream = null;
                            z10 = true;
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                                u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                            }
                            ljVarL.cancel(true);
                            u7.k.C.f33316k.getClass();
                            final long jElapsedRealtime9 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            final int i19 = 0;
                            final boolean z14 = z10;
                            z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ o10 f14689b;

                                {
                                    this.f14689b = this;
                                }

                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    switch (i19) {
                                        case 0:
                                            this.f14689b.f11094a.P0(z14, jElapsedRealtime9);
                                            break;
                                        case 1:
                                            this.f14689b.f11094a.P0(z14, jElapsedRealtime9);
                                            break;
                                        default:
                                            this.f14689b.f11094a.P0(z14, jElapsedRealtime9);
                                            break;
                                    }
                                }
                            });
                            StringBuilder sb9 = new StringBuilder(String.valueOf(jElapsedRealtime9).length() + 24);
                            sb9.append("Cache connection took ");
                            sb9.append(jElapsedRealtime9);
                            sb9.append("ms");
                            string = sb9.toString();
                            z7.z.k(string);
                            qbVar = inputStream;
                            if (qbVar != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, qbVar);
                            }
                            if (a8.j.c()) {
                            }
                        } catch (TimeoutException e15) {
                            e = e15;
                            inputStream = null;
                            z10 = true;
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                                u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                            }
                            ljVarL.cancel(true);
                            u7.k.C.f33316k.getClass();
                            final long jElapsedRealtime10 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            final int i110 = 0;
                            final boolean z15 = z10;
                            z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ o10 f14689b;

                                {
                                    this.f14689b = this;
                                }

                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    switch (i110) {
                                        case 0:
                                            this.f14689b.f11094a.P0(z15, jElapsedRealtime10);
                                            break;
                                        case 1:
                                            this.f14689b.f11094a.P0(z15, jElapsedRealtime10);
                                            break;
                                        default:
                                            this.f14689b.f11094a.P0(z15, jElapsedRealtime10);
                                            break;
                                    }
                                }
                            });
                            StringBuilder sb10 = new StringBuilder(String.valueOf(jElapsedRealtime10).length() + 24);
                            sb10.append("Cache connection took ");
                            sb10.append(jElapsedRealtime10);
                            sb10.append("ms");
                            string = sb10.toString();
                            z7.z.k(string);
                            qbVar = inputStream;
                            if (qbVar != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, qbVar);
                            }
                            if (a8.j.c()) {
                            }
                        }
                    } catch (InterruptedException e16) {
                        e = e16;
                        inputStream = null;
                        z10 = false;
                    } catch (ExecutionException e17) {
                        e = e17;
                        inputStream = null;
                        z10 = false;
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                            u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                        }
                        ljVarL.cancel(true);
                        u7.k.C.f33316k.getClass();
                        final long jElapsedRealtime11 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        final int i111 = 0;
                        final boolean z16 = z10;
                        z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ o10 f14689b;

                            {
                                this.f14689b = this;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                switch (i111) {
                                    case 0:
                                        this.f14689b.f11094a.P0(z16, jElapsedRealtime11);
                                        break;
                                    case 1:
                                        this.f14689b.f11094a.P0(z16, jElapsedRealtime11);
                                        break;
                                    default:
                                        this.f14689b.f11094a.P0(z16, jElapsedRealtime11);
                                        break;
                                }
                            }
                        });
                        StringBuilder sb11 = new StringBuilder(String.valueOf(jElapsedRealtime11).length() + 24);
                        sb11.append("Cache connection took ");
                        sb11.append(jElapsedRealtime11);
                        sb11.append("ms");
                        string = sb11.toString();
                        z7.z.k(string);
                        qbVar = inputStream;
                        if (qbVar != null) {
                            return new WebResourceResponse("", "", 200, "OK", map3, qbVar);
                        }
                        if (a8.j.c()) {
                        }
                    } catch (TimeoutException e18) {
                        e = e18;
                        inputStream = null;
                        z10 = false;
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.E5)).booleanValue()) {
                            u7.k.C.f33314h.d("AdWebViewClient.interceptRequest.gcache", e);
                        }
                        ljVarL.cancel(true);
                        u7.k.C.f33316k.getClass();
                        final long jElapsedRealtime12 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        final int i112 = 0;
                        final boolean z17 = z10;
                        z7.d0.f36977l.post(new Runnable(this) { // from class: com.google.android.gms.internal.ads.y00

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ o10 f14689b;

                            {
                                this.f14689b = this;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                switch (i112) {
                                    case 0:
                                        this.f14689b.f11094a.P0(z17, jElapsedRealtime12);
                                        break;
                                    case 1:
                                        this.f14689b.f11094a.P0(z17, jElapsedRealtime12);
                                        break;
                                    default:
                                        this.f14689b.f11094a.P0(z17, jElapsedRealtime12);
                                        break;
                                }
                            }
                        });
                        StringBuilder sb12 = new StringBuilder(String.valueOf(jElapsedRealtime12).length() + 24);
                        sb12.append("Cache connection took ");
                        sb12.append(jElapsedRealtime12);
                        sb12.append("ms");
                        string = sb12.toString();
                        z7.z.k(string);
                        qbVar = inputStream;
                        if (qbVar != null) {
                            return new WebResourceResponse("", "", 200, "OK", map3, qbVar);
                        }
                        if (a8.j.c()) {
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        z8 = false;
                    }
                } else {
                    gj gjVarI = u7.k.C.j.i(jjVarE);
                    if (gjVarI == null || !gjVarI.e()) {
                        qbVar = null;
                    } else {
                        synchronized (gjVarI) {
                            z2 = gjVarI.f8298b;
                        }
                        map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(z2));
                        map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(gjVarI.zzg()));
                        map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(gjVarI.g()));
                        synchronized (gjVarI) {
                            j = gjVarI.f8300d;
                        }
                        map3.put("X-Afma-Gcache-CachedBytes", Long.toString(j));
                        inputStreamF = gjVarI.f();
                        if (i4 != -1) {
                            int i20 = l81.f10066a;
                            qbVar = new qb(inputStreamF, i4);
                        } else {
                            qbVar = inputStreamF;
                        }
                    }
                }
                if (qbVar != null) {
                    return new WebResourceResponse("", "", 200, "OK", map3, qbVar);
                }
            } else {
                webResourceResponse = null;
            }
            return (a8.j.c() || !((Boolean) zm.f15705b.o()).booleanValue()) ? webResourceResponse : m(str, map);
        } catch (Exception e19) {
            e = e19;
            u7.k.C.f33314h.d("AdWebViewClient.interceptRequest", e);
            return l();
        } catch (NoClassDefFoundError e20) {
            e = e20;
            u7.k.C.f33314h.d("AdWebViewClient.interceptRequest", e);
            return l();
        }
    }

    public final void h(Uri uri) {
        z7.z.k("Received GMSG: ".concat(String.valueOf(uri)));
        String path = uri.getPath();
        List list = (List) this.f11098c.get(path);
        if (path == null || list == null) {
            z7.z.k("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.U7)).booleanValue() || u7.k.C.f33314h.a() == null) {
                return;
            }
            ky.f9963a.execute(new g((path == null || path.length() < 2) ? "null" : path.substring(1), 25));
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        ul ulVar = yl.T6;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && this.f11097b0.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) rVar.f34169c.a(yl.V6)).intValue()) {
                z7.z.k("Parsing gmsg query params on BG thread: ".concat(path));
                z7.d0 d0Var = u7.k.C.f33309c;
                d0Var.getClass();
                db1 db1VarF = r41.F(d0Var.f36987k, new h8.n(uri, 4));
                db1VarF.a(new ka1(0, db1VarF, new hx(9, this, list, path, uri, false)), ky.f9968f);
                return;
            }
        }
        z7.d0 d0Var2 = u7.k.C.f33309c;
        n(z7.d0.o(uri), list, path);
    }

    public final void i(int i4, int i10) {
        fu fuVar = this.R;
        if (fuVar != null) {
            fuVar.B(i4, i10);
        }
        cu cuVar = this.T;
        if (cuVar != null) {
            synchronized (cuVar.I) {
                cuVar.C = i4;
                cuVar.D = i10;
            }
        }
    }

    public final void j(v7.a aVar, kp kpVar, y7.k kVar, lp lpVar, y7.c cVar, boolean z2, vp vpVar, u7.a aVar2, dl0 dl0Var, bx bxVar, ji0 ji0Var, wt0 wt0Var, se0 se0Var, up upVar, v90 v90Var, jp jpVar, jp jpVar2, up upVar2, w30 w30Var, df0 df0Var, z60 z60Var, u60 u60Var, t60 t60Var) {
        hq0 hq0Var;
        f10 f10Var = this.f11094a;
        u7.a aVar3 = aVar2 == null ? new u7.a(f10Var.getContext(), bxVar) : aVar2;
        this.T = new cu(f10Var, dl0Var);
        this.U = bxVar;
        ul ulVar = yl.M1;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            c("/adMetadata", new jp(kpVar, 0));
        }
        if (lpVar != null) {
            c("/appEvent", new jp(lpVar, 1));
        }
        c("/backButton", sp.f12876e);
        c("/refresh", sp.f12877f);
        c("/canOpenApp", np.f10956b);
        c("/canOpenURLs", np.f10960f);
        c("/canOpenIntents", np.f10957c);
        c("/close", sp.f12872a);
        c("/customClose", sp.f12873b);
        c("/instrument", sp.f12880i);
        c("/delayPageLoaded", sp.f12881k);
        c("/delayPageClosed", sp.f12882l);
        c("/getLocationInfo", sp.f12883m);
        c("/log", sp.f12874c);
        c("/mraid", new wp(aVar3, this.T, dl0Var));
        fu fuVar = this.R;
        if (fuVar != null) {
            c("/mraidLoaded", fuVar);
        }
        u7.a aVar4 = aVar3;
        c("/open", new bq(aVar4, this.T, ji0Var, se0Var, w30Var, z60Var, t60Var));
        c("/precache", new np(26));
        c("/touch", np.f10959e);
        c("/video", sp.f12878g);
        c("/videoMeta", sp.f12879h);
        if (ji0Var == null || wt0Var == null) {
            c("/click", new qp(0, v90Var, w30Var));
            c("/httpTrack", np.f10958d);
        } else {
            c("/click", new sa0(v90Var, w30Var, wt0Var, ji0Var));
            c("/httpTrack", new qp(6, wt0Var, ji0Var));
        }
        kx kxVar = u7.k.C.f33330y;
        Context context = f10Var.getContext();
        k10 k10Var = f10Var.f7826a;
        if (kxVar.a(context)) {
            HashMap map = new HashMap();
            hq0 hq0Var2 = k10Var.F;
            if (hq0Var2 != null) {
                map = hq0Var2.f8771w0;
            }
            c("/logScionEvent", new qp(1, f10Var.getContext(), map));
        }
        if (vpVar != null) {
            c("/setInterstitialProperties", new jp(vpVar, 2));
        }
        if (upVar != null && ((Boolean) wlVar2.a(yl.Ca)).booleanValue()) {
            c("/inspectorNetworkExtras", upVar);
        }
        if (((Boolean) wlVar2.a(yl.Va)).booleanValue() && jpVar != null) {
            c("/shareSheet", jpVar);
        }
        if (((Boolean) wlVar2.a(yl.X8)).booleanValue() && df0Var != null) {
            c("/onDeviceStorageEvent", new jp(df0Var, 3));
        }
        if (((Boolean) wlVar2.a(yl.f14900ab)).booleanValue() && jpVar2 != null) {
            c("/inspectorOutOfContextTest", jpVar2);
        }
        if (((Boolean) wlVar2.a(yl.f14990fb)).booleanValue() && upVar2 != null) {
            c("/inspectorStorage", upVar2);
        }
        if (((Boolean) wlVar2.a(yl.f15189rd)).booleanValue()) {
            c("/bindPlayStoreOverlay", sp.f12886p);
            c("/presentPlayStoreOverlay", sp.f12887q);
            c("/expandPlayStoreOverlay", sp.f12888r);
            c("/collapsePlayStoreOverlay", sp.f12889s);
            c("/closePlayStoreOverlay", sp.f12890t);
        }
        if (((Boolean) wlVar2.a(yl.f15244v4)).booleanValue()) {
            c("/setPAIDPersonalizationEnabled", sp.f12892v);
            c("/resetPAID", sp.f12891u);
        }
        if (((Boolean) wlVar2.a(yl.Ld)).booleanValue() && (hq0Var = k10Var.F) != null && hq0Var.f8761r0) {
            c("/writeToLocalStorage", sp.f12893w);
            c("/clearLocalStorageKeys", sp.f12894x);
        }
        this.f11102e = aVar;
        this.f11103f = kVar;
        this.E = kpVar;
        this.F = lpVar;
        this.Q = cVar;
        this.S = aVar4;
        this.G = v90Var;
        this.V = se0Var;
        this.W = u60Var;
        this.H = z2;
    }

    public final void k(View view, bx bxVar, int i4) {
        boolean z2;
        Bitmap bitmapCreateBitmap;
        zw zwVar = (zw) bxVar;
        boolean z8 = zwVar.f15802g.f6362c;
        if (!z8 || (z2 = zwVar.j) || i4 <= 0) {
            return;
        }
        if (z8 && !z2) {
            z7.d0 d0Var = u7.k.C.f33309c;
            Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e10) {
                        e = e10;
                        int i10 = z7.z.f37050b;
                        a8.m.d("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e11) {
                    e = e11;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            int i11 = z7.z.f37050b;
                            a8.m.f("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e12) {
                        int i12 = z7.z.f37050b;
                        a8.m.d("Fail to capture the webview", e12);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                tt.k("Failed to capture the webview bitmap.");
            } else {
                zwVar.j = true;
                ka1 ka1Var = new ka1(10, zwVar, bitmap);
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    ka1Var.run();
                } else {
                    ky.f9963a.execute(ka1Var);
                }
            }
        }
        if (!zwVar.f15802g.f6362c || zwVar.j) {
            return;
        }
        z7.d0.f36977l.postDelayed(new vz(this, view, zwVar, i4), 100L);
    }

    public final WebResourceResponse m(String str, Map map) throws Throwable {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i4 = 0;
            while (true) {
                i4++;
                if (i4 > 20) {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                uRLConnectionOpenConnection.setReadTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                z7.d0 d0Var = u7.k.C.f33309c;
                try {
                    f10 f10Var = this.f11094a;
                    d0Var.B(f10Var.getContext(), f10Var.f7826a.f9619e.f274a, httpURLConnection, 60000);
                    a8.j jVar = new a8.j();
                    WebResourceResponse webResourceResponse = null;
                    jVar.a(httpURLConnection, null);
                    int responseCode = httpURLConnection.getResponseCode();
                    jVar.b(httpURLConnection, responseCode);
                    if (responseCode < 300 || responseCode >= 400) {
                        String contentType = httpURLConnection.getContentType();
                        String strTrim = "";
                        String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
                        String contentType2 = httpURLConnection.getContentType();
                        if (!TextUtils.isEmpty(contentType2)) {
                            String[] strArrSplit = contentType2.split(";");
                            if (strArrSplit.length != 1) {
                                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                                    if (strArrSplit[i10].trim().startsWith("charset")) {
                                        String[] strArrSplit2 = strArrSplit[i10].trim().split("=");
                                        if (strArrSplit2.length > 1) {
                                            strTrim = strArrSplit2[1].trim();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        String str2 = strTrim;
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        HashMap map2 = new HashMap(headerFields.size());
                        for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                            if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                                map2.put(entry2.getKey(), entry2.getValue().get(0));
                            }
                        }
                        z7.e0 e0Var = u7.k.C.f33312f;
                        int responseCode2 = httpURLConnection.getResponseCode();
                        String responseMessage = httpURLConnection.getResponseMessage();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        e0Var.getClass();
                        webResourceResponse = new WebResourceResponse(strTrim2, str2, responseCode2, responseMessage, map2, inputStream);
                    } else {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField == null) {
                            throw new IOException("Missing Location header in redirect");
                        }
                        if (!headerField.startsWith("tel:")) {
                            URL url2 = new URL(url, headerField);
                            String protocol = url2.getProtocol();
                            if (protocol == null) {
                                int i11 = z7.z.f37050b;
                                a8.m.f("Protocol is null");
                                webResourceResponse = l();
                            } else if (protocol.equals("http") || protocol.equals(HttpRequest.DEFAULT_SCHEME)) {
                                StringBuilder sb2 = new StringBuilder(headerField.length() + 15);
                                sb2.append("Redirecting to ");
                                sb2.append(headerField);
                                String string = sb2.toString();
                                int i12 = z7.z.f37050b;
                                a8.m.a(string);
                                httpURLConnection.disconnect();
                                url = url2;
                            } else {
                                StringBuilder sb3 = new StringBuilder(protocol.length() + 20);
                                sb3.append("Unsupported scheme: ");
                                sb3.append(protocol);
                                String string2 = sb3.toString();
                                int i13 = z7.z.f37050b;
                                a8.m.f(string2);
                                webResourceResponse = l();
                            }
                        }
                    }
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponse;
                } catch (Throwable th2) {
                    th = th2;
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void n(Map map, List list, String str) {
        if (z7.z.m()) {
            z7.z.k("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(str3);
                z7.z.k(sb2.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((tp) it.next()).e(this.f11094a, map);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        z7.z.k("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            h(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Toolbar toolbar;
        synchronized (this.f11100d) {
            try {
                f10 f10Var = this.f11094a;
                if (f10Var.f7826a.V()) {
                    z7.z.k("Blank page loaded, 1...");
                    f10Var.h();
                    return;
                }
                this.X = true;
                r10 r10Var = this.D;
                if (r10Var != null) {
                    r10Var.mo37zza();
                    this.D = null;
                }
                A();
                f10 f10Var2 = this.f11094a;
                if (f10Var2.f7826a.l0() != null) {
                    if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Md)).booleanValue() || (toolbar = f10Var2.f7826a.l0().S) == null) {
                        return;
                    }
                    toolbar.setSubtitle(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i4, String str, String str2) {
        this.I = true;
        this.J = i4;
        this.K = str;
        this.L = str2;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        final boolean zDidCrash = renderProcessGoneDetail.didCrash();
        final int iRendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
        f10 f10Var = this.f11094a;
        if (f10Var.f7828c.compareAndSet(false, true)) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.F1)).booleanValue()) {
                return false;
            }
            k10 k10Var = f10Var.f7826a;
            if (k10Var.getParent() instanceof ViewGroup) {
                ((ViewGroup) k10Var.getParent()).removeView(k10Var);
            }
            k10Var.destroy();
            oj ojVar = new oj() { // from class: com.google.android.gms.internal.ads.h10
                @Override // com.google.android.gms.internal.ads.oj
                public final void a(ll llVar) {
                    int i4 = k10.f9610z0;
                    al alVarA = bl.A();
                    boolean z2 = ((bl) alVarA.f6964b).z();
                    boolean z8 = zDidCrash;
                    if (z2 != z8) {
                        alVarA.c();
                        ((bl) alVarA.f6964b).B(z8);
                    }
                    alVarA.c();
                    ((bl) alVarA.f6964b).C(iRendererPriorityAtExit);
                    bl blVar = (bl) alVarA.e();
                    llVar.c();
                    ((ml) llVar.f6964b).I(blVar);
                }
            };
            pj pjVar = k10Var.f9637w0;
            pjVar.a(ojVar);
            pjVar.b(10003);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void r() {
        v90 v90Var = this.G;
        if (v90Var != null) {
            v90Var.r();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            String string = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (!(webView instanceof u00)) {
                int i4 = z7.z.f37050b;
                a8.m.f("Tried to intercept request from a WebView that wasn't an AdWebView.");
                return null;
            }
            u00 u00Var = (u00) webView;
            bx bxVar = this.U;
            if (bxVar != null) {
                ((zw) bxVar).b(string, requestHeaders, 1);
            }
            if (!"mraid.js".equalsIgnoreCase(Uri.parse(string).getLastPathSegment())) {
                if (requestHeaders == null) {
                    requestHeaders = Collections.EMPTY_MAP;
                }
                return g(string, requestHeaders);
            }
            if (u00Var.P() != null) {
                o10 o10VarP = u00Var.P();
                synchronized (o10VarP.f11100d) {
                    o10VarP.H = false;
                    o10VarP.M = true;
                    ky.f9968f.execute(new g(o10VarP, 24));
                }
            }
            if (u00Var.zzN().b()) {
                str = (String) v7.r.f34166e.f34169c.a(yl.I0);
            } else if (u00Var.w0()) {
                str = (String) v7.r.f34166e.f34169c.a(yl.H0);
            } else {
                str = (String) v7.r.f34166e.f34169c.a(yl.G0);
            }
            u7.k kVar = u7.k.C;
            z7.d0 d0Var = kVar.f33309c;
            Context context = u00Var.getContext();
            String str2 = u00Var.zzs().f274a;
            try {
                HashMap map = new HashMap();
                map.put("User-Agent", kVar.f33309c.E(context, str2));
                map.put("Cache-Control", "max-stale=3600");
                z7.p pVarA = new z7.r(context).a(0, str, map, null);
                String str3 = (String) pVarA.f10714a.get(60L, TimeUnit.SECONDS);
                if (str3 != null) {
                    return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes(StandardCharsets.UTF_8)));
                }
            } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                int i10 = z7.z.f37050b;
                a8.m.g("Could not fetch MRAID JS.", e10);
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        z7.z.k("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriB = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriB.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriB.getHost())) {
            h(uriB);
            return true;
        }
        boolean z2 = this.H;
        f10 f10Var = this.f11094a;
        if (z2 && webView == f10Var.f7826a) {
            String scheme = uriB.getScheme();
            if ("http".equalsIgnoreCase(scheme) || HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(scheme)) {
                v7.a aVar = this.f11102e;
                if (aVar != null) {
                    aVar.u();
                    bx bxVar = this.U;
                    if (bxVar != null) {
                        ((zw) bxVar).a(str);
                    }
                    this.f11102e = null;
                }
                v90 v90Var = this.G;
                if (v90Var != null) {
                    v90Var.w();
                    this.G = null;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        k10 k10Var = f10Var.f7826a;
        k10 k10Var2 = f10Var.f7826a;
        if (k10Var.willNotDraw()) {
            a8.m.f("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            return true;
        }
        try {
            qf qfVar = k10Var2.f9613b;
            tq0 tq0Var = k10Var2.f9615c;
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Qd)).booleanValue() || tq0Var == null) {
                if (qfVar != null && qfVar.a(uriB)) {
                    uriB = qfVar.b(uriB, f10Var.getContext(), f10Var, f10Var.zzj());
                }
            } else if (qfVar != null && qfVar.a(uriB)) {
                uriB = tq0Var.a(uriB, f10Var.getContext(), f10Var, f10Var.zzj());
            }
        } catch (rf unused) {
            a8.m.f("Unable to append parameter to URL: ".concat(String.valueOf(str)));
        }
        u7.a aVar2 = this.S;
        if (aVar2 == null || aVar2.a()) {
            C(new y7.e("android.intent.action.VIEW", uriB.toString(), null, null, null, null, null, null), true, false, k10Var2.zzn());
        } else {
            aVar2.b(str);
        }
        return true;
    }

    public final void t(w30 w30Var, ji0 ji0Var, wt0 wt0Var) {
        e("/click");
        if (ji0Var != null && wt0Var != null) {
            c("/click", new sa0(this.G, w30Var, wt0Var, ji0Var));
            return;
        }
        v90 v90Var = this.G;
        np npVar = sp.f12872a;
        c("/click", new qp(0, v90Var, w30Var));
    }

    @Override // v7.a
    public final void u() {
        v7.a aVar = this.f11102e;
        if (aVar != null) {
            aVar.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void w() {
        v90 v90Var = this.G;
        if (v90Var != null) {
            v90Var.w();
        }
    }

    public final void x(w30 w30Var, ji0 ji0Var, se0 se0Var) {
        e("/open");
        c("/open", new bq(this.S, this.T, ji0Var, se0Var, w30Var, null, null));
    }

    public final boolean y() {
        boolean z2;
        synchronized (this.f11100d) {
            z2 = this.N;
        }
        return z2;
    }

    public final void z() {
        bx bxVar = this.U;
        if (bxVar != null) {
            f10 f10Var = this.f11094a;
            k10 k10Var = f10Var.f7826a;
            Field field = e3.e0.f20544a;
            if (k10Var.isAttachedToWindow()) {
                k(k10Var, bxVar, 10);
                return;
            }
            v00 v00Var = this.f11101d0;
            if (v00Var != null) {
                f10Var.removeOnAttachStateChangeListener(v00Var);
            }
            v00 v00Var2 = new v00(this, bxVar);
            this.f11101d0 = v00Var2;
            f10Var.addOnAttachStateChangeListener(v00Var2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return g(str, Collections.EMPTY_MAP);
    }
}
