package h8;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import androidx.datastore.preferences.protobuf.l1;
import com.google.android.gms.internal.ads.av;
import com.google.android.gms.internal.ads.br0;
import com.google.android.gms.internal.ads.c30;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.d70;
import com.google.android.gms.internal.ads.ga1;
import com.google.android.gms.internal.ads.hn;
import com.google.android.gms.internal.ads.jm;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.kd0;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.lm;
import com.google.android.gms.internal.ads.ma1;
import com.google.android.gms.internal.ads.ms0;
import com.google.android.gms.internal.ads.na1;
import com.google.android.gms.internal.ads.q20;
import com.google.android.gms.internal.ads.q91;
import com.google.android.gms.internal.ads.qf;
import com.google.android.gms.internal.ads.qq0;
import com.google.android.gms.internal.ads.qs0;
import com.google.android.gms.internal.ads.qx;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.ra1;
import com.google.android.gms.internal.ads.rs0;
import com.google.android.gms.internal.ads.sx;
import com.google.android.gms.internal.ads.tq0;
import com.google.android.gms.internal.ads.tt;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.vu;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.wt0;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.xm;
import com.google.android.gms.internal.ads.xu;
import com.google.android.gms.internal.ads.xx;
import com.google.android.gms.internal.ads.y91;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.z91;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import v7.b3;
import v7.e3;
import z7.e0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends sx {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ArrayList f23158d0 = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ArrayList f23159e0 = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ArrayList f23160f0 = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    public static final ArrayList g0 = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public final ra1 C;
    public final ScheduledExecutorService D;
    public av E;
    public Point F;
    public Point G;
    public final xe0 H;
    public final wt0 I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final String N;
    public final String O;
    public final AtomicInteger P;
    public final a8.a Q;
    public String R;
    public final String S;
    public final ArrayList T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final AtomicBoolean X;
    public final AtomicBoolean Y;
    public final AtomicInteger Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final lm f23161a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q20 f23162b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final q f23163b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f23164c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final b f23165c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qf f23166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tq0 f23167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final br0 f23168f;

    public i(q20 q20Var, Context context, qf qfVar, br0 br0Var, ra1 ra1Var, ScheduledExecutorService scheduledExecutorService, xe0 xe0Var, wt0 wt0Var, a8.a aVar, lm lmVar, tq0 tq0Var, q qVar, b bVar) {
        ArrayList arrayListQ4;
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        this.F = new Point();
        this.G = new Point();
        this.P = new AtomicInteger(0);
        this.X = new AtomicBoolean(false);
        this.Y = new AtomicBoolean(false);
        this.Z = new AtomicInteger(0);
        this.f23162b = q20Var;
        this.f23164c = context;
        this.f23166d = qfVar;
        this.f23167e = tq0Var;
        this.f23168f = br0Var;
        this.C = ra1Var;
        this.D = scheduledExecutorService;
        this.H = xe0Var;
        this.I = wt0Var;
        this.Q = aVar;
        this.f23161a0 = lmVar;
        ul ulVar = yl.f15281x8;
        v7.r rVar = v7.r.f34166e;
        this.J = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
        ul ulVar2 = yl.f15266w8;
        wl wlVar = rVar.f34169c;
        this.K = ((Boolean) wlVar.a(ulVar2)).booleanValue();
        this.L = ((Boolean) wlVar.a(yl.z8)).booleanValue();
        this.M = ((Boolean) wlVar.a(yl.B8)).booleanValue();
        this.N = (String) wlVar.a(yl.A8);
        this.O = (String) wlVar.a(yl.C8);
        this.S = (String) wlVar.a(yl.D8);
        this.f23163b0 = qVar;
        this.f23165c0 = bVar;
        if (((Boolean) wlVar.a(yl.E8)).booleanValue()) {
            this.T = q4((String) wlVar.a(yl.F8));
            this.U = q4((String) wlVar.a(yl.G8));
            this.V = q4((String) wlVar.a(yl.H8));
            arrayListQ4 = q4((String) wlVar.a(yl.I8));
        } else {
            this.T = f23158d0;
            this.U = f23159e0;
            this.V = f23160f0;
            arrayListQ4 = g0;
        }
        this.W = arrayListQ4;
    }

    public static boolean m4(Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final Uri p4(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i4 = iIndexOf + 1;
        StringBuilder sb2 = new StringBuilder(string.substring(0, i4));
        a4.a.u(sb2, str, "=", str2, "&");
        sb2.append(string.substring(i4));
        return Uri.parse(sb2.toString());
    }

    public static final ArrayList q4(String str) {
        String[] strArrSplit = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!tt.n(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static qs0 r4(ListenableFuture listenableFuture, xx xxVar) {
        if (rs0.a() && ((Boolean) xm.f14595e.o()).booleanValue()) {
            try {
                qs0 qs0Var = (qs0) ((c30) r41.c0(listenableFuture)).f6764a.zzb();
                qs0Var.b(new ArrayList(Collections.singletonList(xxVar.f14658b)));
                b3 b3Var = xxVar.f14660d;
                qs0Var.c(b3Var == null ? "" : b3Var.L);
                qs0Var.d(b3Var.I);
                return qs0Var;
            } catch (ExecutionException e10) {
                u7.k.C.f33314h.d("SignalGeneratorImpl.getConfiguredCriticalUserJourney", e10);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.tx
    public final e9.a F2(e9.a aVar, e9.a aVar2, String str, e9.a aVar3) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Cb)).booleanValue()) {
            return new e9.b(null);
        }
        Context context = (Context) e9.b.G1(aVar);
        p.g gVar = (p.g) e9.b.G1(aVar2);
        p.a aVar4 = (p.a) e9.b.G1(aVar3);
        lm lmVar = this.f23161a0;
        lmVar.getClass();
        if (context == null) {
            throw new IllegalArgumentException("App Context parameter is null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Origin parameter is empty or null");
        }
        if (gVar == null) {
            throw new IllegalArgumentException("CustomTabsClient parameter is null");
        }
        lmVar.f10261l = context;
        lmVar.f10258h = str;
        xe0 xe0Var = lmVar.f10254d;
        jm jmVar = new jm(lmVar, aVar4, xe0Var);
        lmVar.f10256f = jmVar;
        p.m mVarB = gVar.b(jmVar);
        lmVar.f10257g = mVarB;
        if (mVarB == null) {
            int i4 = z.f37050b;
            a8.m.c("CustomTabsClient failed to create new session.");
        }
        e0.u(xe0Var, "pact_action", new Pair("pe", "pact_init"));
        if (((Boolean) hn.f8703e.o()).booleanValue()) {
            q qVar = this.f23163b0;
            synchronized (qVar) {
                qVar.c(true);
                qVar.c(false);
            }
        }
        if (((Boolean) hn.f8701c.o()).booleanValue()) {
            this.f23165c0.a(null);
        }
        return new e9.b(lmVar.f10257g);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    @Override // com.google.android.gms.internal.ads.tx
    public final void X3(e9.a aVar, xx xxVar, qx qxVar) {
        ListenableFuture listenableFutureZ;
        ListenableFuture listenableFutureZ2;
        ListenableFuture listenableFutureI;
        ListenableFuture listenableFutureZ3;
        Bundle bundle = new Bundle();
        ul ulVar = yl.V2;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            bundle.putLong("api-call", xxVar.f14660d.V);
            u7.k.C.f33316k.getClass();
            bundle.putLong("dynamite-enter", System.currentTimeMillis());
        }
        this.f23164c = (Context) e9.b.G1(aVar);
        if (((Boolean) wlVar2.a(yl.f15162q3)).booleanValue()) {
            v7.p.a();
        }
        ms0 ms0VarC = ms0.c(this.f23164c, 22);
        ms0VarC.zza();
        if ("UNKNOWN".equals(xxVar.f14658b)) {
            List arrayList = new ArrayList();
            ul ulVar2 = yl.M8;
            if (!((String) wlVar2.a(ulVar2)).isEmpty()) {
                arrayList = Arrays.asList(((String) wlVar2.a(ulVar2)).split(","));
            }
            if (arrayList.contains(e0.s(xxVar.f14660d))) {
                ma1 ma1VarZ = r41.z(new IllegalArgumentException("Unknown format is no longer supported."));
                listenableFutureZ2 = r41.z(new IllegalArgumentException("Unknown format is no longer supported."));
                listenableFutureI = ma1VarZ;
            } else if (((Boolean) wlVar2.a(yl.Sc)).booleanValue()) {
                jy jyVar = ky.f9963a;
                listenableFutureI = jyVar.I(new com.google.android.gms.internal.consent_sdk.i(3, this, xxVar, bundle));
                try {
                    listenableFutureZ3 = r41.T(listenableFutureI, d.f23148a, jyVar);
                } catch (NullPointerException e10) {
                    listenableFutureZ3 = r41.z(e10);
                }
                listenableFutureZ2 = listenableFutureZ3;
            } else {
                c30 c30VarN4 = n4(this.f23164c, xxVar.f14657a, xxVar.f14658b, xxVar.f14659c, xxVar.f14660d, bundle);
                na1 na1VarF = r41.f(c30VarN4);
                try {
                    listenableFutureZ = (ListenableFuture) c30VarN4.f6765b.zzb();
                } catch (NullPointerException e11) {
                    listenableFutureZ = r41.z(e11);
                }
                listenableFutureZ2 = listenableFutureZ;
                listenableFutureI = na1VarF;
            }
        } else if (((Boolean) wlVar2.a(yl.Sc)).booleanValue()) {
            jy jyVar2 = ky.f9963a;
            listenableFutureI = jyVar2.I(new com.google.android.gms.internal.consent_sdk.i(3, this, xxVar, bundle));
            listenableFutureZ3 = r41.T(listenableFutureI, d.f23148a, jyVar2);
            listenableFutureZ2 = listenableFutureZ3;
        } else {
            c30 c30VarN5 = n4(this.f23164c, xxVar.f14657a, xxVar.f14658b, xxVar.f14659c, xxVar.f14660d, bundle);
            na1 na1VarF2 = r41.f(c30VarN5);
            listenableFutureZ = (ListenableFuture) c30VarN5.f6765b.zzb();
            listenableFutureZ2 = listenableFutureZ;
            listenableFutureI = na1VarF2;
        }
        we.d dVar = new we.d(this, listenableFutureI, xxVar, qxVar, ms0VarC);
        listenableFutureZ2.a(new ka1(0, listenableFutureZ2, dVar), this.f23162b.b());
    }

    public final void i4(ArrayList arrayList, e9.a aVar, xu xuVar, boolean z2) {
        Map map;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.N8)).booleanValue()) {
            try {
                vu vuVar = (vu) xuVar;
                Parcel parcelG1 = vuVar.g1();
                parcelG1.writeString("The updating URL feature is not enabled.");
                vuVar.G1(parcelG1, 2);
                return;
            } catch (RemoteException e10) {
                int i4 = z.f37050b;
                a8.m.d("", e10);
                return;
            }
        }
        int i10 = 1;
        com.google.android.gms.internal.consent_sdk.i iVar = new com.google.android.gms.internal.consent_sdk.i(i10, this, arrayList, aVar);
        jy jyVar = (jy) this.C;
        ListenableFuture listenableFutureI = jyVar.I(iVar);
        av avVar = this.E;
        int i11 = 0;
        if (avVar == null || (map = avVar.f6335b) == null || map.isEmpty()) {
            int i12 = z.f37050b;
            a8.m.e("Asset view map is empty.");
        } else {
            listenableFutureI = r41.T(listenableFutureI, new e(this, i11), jyVar);
        }
        listenableFutureI.a(new ka1(i11, listenableFutureI, new c(this, xuVar, z2, i10)), this.f23162b.b());
    }

    public final void j4(ArrayList arrayList, e9.a aVar, xu xuVar, boolean z2) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        ListenableFuture listenableFutureT;
        Map map;
        int i4 = 2;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.N8)).booleanValue()) {
            int i10 = z.f37050b;
            a8.m.f("The updating URL feature is not enabled.");
            try {
                vu vuVar = (vu) xuVar;
                Parcel parcelG1 = vuVar.g1();
                parcelG1.writeString("The updating URL feature is not enabled.");
                vuVar.G1(parcelG1, 2);
                return;
            } catch (RemoteException e10) {
                a8.m.d("", e10);
                return;
            }
        }
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            arrayList2 = this.U;
            arrayList3 = this.T;
            if (i13 >= size) {
                break;
            }
            Object obj = arrayList.get(i13);
            i13++;
            if (m4((Uri) obj, arrayList3, arrayList2)) {
                i12++;
            }
        }
        int i14 = 1;
        if (i12 > 1) {
            String strValueOf = String.valueOf(arrayList);
            int i15 = z.f37050b;
            a8.m.f("Multiple google urls found: ".concat(strValueOf));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i16 = 0;
        while (i16 < size2) {
            Object obj2 = arrayList.get(i16);
            i16++;
            Uri uri = (Uri) obj2;
            if (m4(uri, arrayList3, arrayList2)) {
                com.google.android.gms.internal.consent_sdk.i iVar = new com.google.android.gms.internal.consent_sdk.i(i4, this, uri, aVar);
                jy jyVar = (jy) this.C;
                ListenableFuture listenableFutureI = jyVar.I(iVar);
                av avVar = this.E;
                if (avVar == null || (map = avVar.f6335b) == null || map.isEmpty()) {
                    int i17 = z.f37050b;
                    a8.m.e("Asset view map is empty.");
                    listenableFutureT = listenableFutureI;
                } else {
                    listenableFutureT = r41.T(listenableFutureI, new e(this, i14), jyVar);
                }
            } else {
                String strValueOf2 = String.valueOf(uri);
                int i18 = z.f37050b;
                a8.m.f("Not a Google URL: ".concat(strValueOf2));
                listenableFutureT = r41.f(uri);
            }
            arrayList4.add(listenableFutureT);
        }
        z91 z91VarY = r41.Y(arrayList4);
        z91VarY.a(new ka1(i11, z91VarY, new c(this, xuVar, z2, i11)), this.f23162b.b());
    }

    public final void k4() {
        ul ulVar = yl.f15154pb;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (!((Boolean) wlVar.a(ulVar)).booleanValue() || ((Boolean) wlVar2.a(yl.f15203sb)).booleanValue()) {
            return;
        }
        if (((Boolean) wlVar2.a(yl.f15268wb)).booleanValue() && this.X.getAndSet(true)) {
            return;
        }
        l4();
    }

    public final void l4() {
        i iVar;
        ListenableFuture listenableFutureZ;
        if (((Boolean) hn.f8703e.o()).booleanValue()) {
            q qVar = this.f23163b0;
            synchronized (qVar) {
                qVar.c(true);
                qVar.c(false);
            }
            return;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Sc)).booleanValue()) {
            listenableFutureZ = r41.M(new xc.c(this, 15), ky.f9963a);
            iVar = this;
        } else {
            try {
                iVar = this;
                try {
                    listenableFutureZ = (ListenableFuture) iVar.n4(this.f23164c, null, "BANNER", null, null, new Bundle()).f6765b.zzb();
                } catch (NullPointerException e10) {
                    e = e10;
                    listenableFutureZ = r41.z(e);
                }
            } catch (NullPointerException e11) {
                e = e11;
                iVar = this;
            }
        }
        r8.i iVar2 = new r8.i(this);
        listenableFutureZ.a(new ka1(0, listenableFutureZ, iVar2), iVar.f23162b.b());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    public final c30 n4(Context context, String str, String str2, e3 e3Var, b3 b3Var, Bundle bundle) {
        e3 e3Var2;
        qq0 qq0Var = new qq0();
        boolean zEquals = "REWARDED".equals(str2);
        r9 r9Var = qq0Var.f12138o;
        if (zEquals) {
            r9Var.f12355b = 2;
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            r9Var.f12355b = 3;
        }
        q20 q20Var = this.f23162b.f11837b;
        d70 d70Var = new d70();
        d70Var.f7172a = context;
        qq0Var.f12127c = str == null ? HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID : str;
        qq0Var.f12125a = b3Var == null ? new b3(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, 0, 0L, 0L, -1) : b3Var;
        if (e3Var == null) {
            switch (str2) {
                case "NATIVE":
                    e3Var2 = e3.e();
                    break;
                case "APP_OPEN_AD":
                    e3Var2 = e3.f();
                    break;
                case "REWARDED":
                case "REWARDED_INTERSTITIAL":
                    e3Var2 = new e3("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
                    break;
                case "BANNER":
                    e3Var2 = new e3(context, p7.g.j);
                    break;
                default:
                    e3Var2 = new e3();
                    break;
            }
        } else {
            e3Var2 = e3Var;
        }
        qq0Var.f12126b = e3Var2;
        qq0Var.f12142s = true;
        qq0Var.f12143t = bundle;
        d70Var.f7173b = qq0Var.a();
        d70 d70Var2 = new d70(d70Var);
        a8.h hVar = new a8.h();
        hVar.f297a = str2;
        b4.s sVar = new b4.s();
        sVar.f1983a = hVar.f297a;
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        return new c30(q20Var, sVar, d70Var2);
    }

    public final ga1 o4(final String str) {
        final kd0[] kd0VarArr = new kd0[1];
        ListenableFuture listenableFutureB = this.f23168f.b();
        y91 y91Var = new y91() { // from class: h8.h
            @Override // com.google.android.gms.internal.ads.y91
            public final /* synthetic */ ListenableFuture zza(Object obj) throws JSONException {
                kd0 kd0Var = (kd0) obj;
                i iVar = this.f23155a;
                iVar.getClass();
                kd0VarArr[0] = kd0Var;
                Context context = iVar.f23164c;
                av avVar = iVar.E;
                Map map = avVar.f6335b;
                JSONObject jSONObjectA = l1.A(context, map, map, avVar.f6334a, null);
                JSONObject jSONObjectX = l1.x(iVar.f23164c, iVar.E.f6334a);
                JSONObject jSONObjectY = l1.y(iVar.E.f6334a);
                JSONObject jSONObjectZ = l1.z(iVar.f23164c, iVar.E.f6334a);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("asset_view_signal", jSONObjectA);
                jSONObject.put("ad_view_signal", jSONObjectX);
                jSONObject.put("scroll_view_signal", jSONObjectY);
                jSONObject.put("lock_screen_signal", jSONObjectZ);
                String str2 = str;
                if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str2)) {
                    jSONObject.put("click_signal", l1.C(null, iVar.f23164c, iVar.G, iVar.F));
                }
                return kd0Var.a(str2, jSONObject);
            }
        };
        ra1 ra1Var = this.C;
        q91 q91VarT = r41.T(listenableFutureB, y91Var, ra1Var);
        q91VarT.a(new cr0(18, this, kd0VarArr), ra1Var);
        return r41.N(r41.V((ga1) r41.R(ga1.s(q91VarT), ((Integer) v7.r.f34166e.f34169c.a(yl.O8)).intValue(), TimeUnit.MILLISECONDS, this.D), g.f23152b, ra1Var), Exception.class, g.f23153c, ra1Var);
    }

    @Override // com.google.android.gms.internal.ads.tx
    public final void w(e9.a aVar) {
        ul ulVar = yl.f15136ob;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            ul ulVar2 = yl.L8;
            if (!((Boolean) wlVar2.a(ulVar2)).booleanValue()) {
                k4();
            }
            WebView webView = (WebView) e9.b.G1(aVar);
            if (webView == null) {
                int i4 = z.f37050b;
                a8.m.c("The webView cannot be null.");
                return;
            }
            jy jyVar = ky.f9968f;
            b bVar = this.f23165c0;
            p pVar = new p(webView, bVar, jyVar);
            webView.addJavascriptInterface(new a(webView, this.f23166d, this.H, this.I, this.f23167e, this.f23163b0, bVar, pVar), "gmaSdk");
            if (((Boolean) wlVar2.a(yl.f15301yb)).booleanValue()) {
                u7.k.C.f33314h.f7774l.incrementAndGet();
            }
            if (((Boolean) hn.f8701c.o()).booleanValue()) {
                bVar.a(webView);
                if (((Boolean) hn.f8702d.o()).booleanValue()) {
                    pVar.f23190d = ky.f9966d.scheduleWithFixedDelay(new o(pVar, 1), 0L, ((Integer) wlVar2.a(yl.f15317zb)).intValue(), TimeUnit.MILLISECONDS);
                }
            }
            if (((Boolean) wlVar2.a(ulVar2)).booleanValue()) {
                k4();
            }
        }
    }
}
