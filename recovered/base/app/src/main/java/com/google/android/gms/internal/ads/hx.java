package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class hx implements m, q7, ja1, oy, oj, ja0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static hx f8819f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8824e;

    public /* synthetic */ hx(int i4, Object obj, Object obj2, Object obj3, Object obj4, boolean z2) {
        this.f8820a = i4;
        this.f8821b = obj2;
        this.f8822c = obj3;
        this.f8823d = obj4;
        this.f8824e = obj;
    }

    public static hx d(Reader reader, Bundle bundle) {
        try {
            try {
                hx hxVar = new hx(new JsonReader(reader), bundle);
                b9.b.d(reader);
                return hxVar;
            } catch (Throwable th2) {
                b9.b.d(reader);
                throw th2;
            }
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e10) {
            throw new kq0("unable to parse ServerResponse", e10);
        }
    }

    public static synchronized hx m(Context context) {
        try {
            hx hxVar = f8819f;
            if (hxVar != null) {
                return hxVar;
            }
            Context applicationContext = context.getApplicationContext();
            yl.a(applicationContext);
            u7.k kVar = u7.k.C;
            z7.b0 b0VarG = kVar.f33314h.g();
            b0VarG.k(applicationContext);
            applicationContext.getClass();
            b9.a aVar = kVar.f33316k;
            aVar.getClass();
            kx kxVar = kVar.f33330y;
            nn1.d(kxVar, kx.class);
            hx hxVar2 = new hx(applicationContext, aVar, b0VarG, kxVar);
            f8819f = hxVar2;
            cx cxVar = (cx) ((mt1) hxVar2.f8822c).zzb();
            SharedPreferences sharedPreferences = cxVar.f7032b;
            sharedPreferences.registerOnSharedPreferenceChangeListener(cxVar);
            cxVar.onSharedPreferenceChanged(sharedPreferences, "gad_has_consent_for_cookies");
            ul ulVar = yl.f15194s1;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                cxVar.onSharedPreferenceChanged(sharedPreferences, AndroidTcfDataSource.TCF_TCSTRING_KEY);
            } else {
                cxVar.onSharedPreferenceChanged(sharedPreferences, "IABTCF_PurposeConsents");
            }
            nx nxVar = (nx) ((mt1) f8819f.f8824e).zzb();
            if (((Boolean) rVar.f34169c.a(yl.f15095m1)).booleanValue()) {
                HashMap mapP = z7.d0.P((String) rVar.f34169c.a(yl.f15110n1));
                Iterator it = mapP.keySet().iterator();
                while (it.hasNext()) {
                    nxVar.a((String) it.next());
                }
                mx mxVar = new mx(nxVar, mapP);
                synchronized (nxVar) {
                    nxVar.f11022b.add(mxVar);
                }
            }
            return f8819f;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final boolean w(Context context) {
        if (((Boolean) in.f9098c.o()).booleanValue()) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return z7.d0.I(context).f14795b.toLowerCase(Locale.ROOT).equals("ru");
    }

    @Override // com.google.android.gms.internal.ads.oj
    public void a(ll llVar) {
        rj rjVar = (rj) ((ml) llVar.f6964b).B().q();
        qj qjVar = (qj) this.f8821b;
        rjVar.c();
        ((sj) rjVar.f6964b).A(qjVar);
        llVar.c();
        ((ml) llVar.f6964b).G((sj) rjVar.e());
        il ilVar = (il) ((ml) llVar.f6964b).z().q();
        String str = (String) this.f8822c;
        ilVar.c();
        ((jl) ilVar.f6964b).A(str);
        hk hkVar = (hk) this.f8823d;
        ilVar.c();
        ((jl) ilVar.f6964b).B(hkVar);
        llVar.c();
        ((ml) llVar.f6964b).F((jl) ilVar.e());
        String str2 = (String) this.f8824e;
        llVar.c();
        ((ml) llVar.f6964b).A(str2);
    }

    public xr b(Context context, a8.a aVar, rs0 rs0Var) {
        xr xrVar;
        String str;
        synchronized (this.f8822c) {
            try {
                if (((xr) this.f8824e) == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    if (w(context)) {
                        str = (String) v7.r.f34166e.f34169c.a(yl.f14924c);
                    } else {
                        str = (String) r41.D.o();
                    }
                    this.f8824e = new xr(applicationContext, aVar, str, rs0Var);
                }
                xrVar = (xr) this.f8824e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xrVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    @Override // com.google.android.gms.internal.ads.m
    public r71 c(int i4, ii iiVar, int[] iArr) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Point point;
        ii iiVar2 = iiVar;
        Point point2 = (Point) this.f8824e;
        int i15 = ((int[]) this.f8823d)[i4];
        k kVar = (k) this.f8821b;
        int i16 = point2 != null ? point2.x : kVar.f11686e;
        int i17 = point2 != null ? point2.y : kVar.f11687f;
        boolean z2 = kVar.f11689h;
        if (i16 == Integer.MAX_VALUE || i17 == Integer.MAX_VALUE) {
            i10 = Integer.MAX_VALUE;
        } else {
            int i18 = Integer.MAX_VALUE;
            for (int i19 = 0; i19 < iiVar2.f9061a; i19++) {
                jy1 jy1Var = iiVar2.f9064d[i19];
                int i20 = jy1Var.f9567v;
                if (i20 > 0 && (i12 = jy1Var.f9568w) > 0) {
                    if (!z2) {
                        i13 = i17;
                        i14 = i16;
                    } else if ((i20 > i12) != (i16 > i17)) {
                        i14 = i17;
                        i13 = i16;
                    } else {
                        i13 = i17;
                        i14 = i16;
                    }
                    int i21 = i20 * i13;
                    int i22 = i12 * i14;
                    if (i21 >= i22) {
                        String str = zr0.f15760a;
                        point = new Point(i14, ((i22 + i20) - 1) / i20);
                    } else {
                        String str2 = zr0.f15760a;
                        point = new Point(((i21 + i12) - 1) / i12, i13);
                    }
                    int i23 = i20 * i12;
                    if (i20 >= ((int) (point.x * 0.98f)) && i12 >= ((int) (point.y * 0.98f)) && i23 < i18) {
                        i18 = i23;
                    }
                }
            }
            i10 = i18;
        }
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i24 = 0;
        int i25 = 0;
        while (i24 < iiVar2.f9061a) {
            jy1 jy1Var2 = iiVar2.f9064d[i24];
            int i26 = jy1Var2.f9567v;
            int i27 = (i26 == -1 || (i11 = jy1Var2.f9568w) == -1) ? -1 : i26 * i11;
            p pVar = new p(i4, iiVar2, i24, kVar, iArr[i24], (String) this.f8822c, i10 == Integer.MAX_VALUE || (i27 != -1 && i27 <= i10));
            int length = objArrCopyOf.length;
            int i28 = i25 + 1;
            int iD = p61.d(length, i28);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i25] = pVar;
            i24++;
            i25 = i28;
            iiVar2 = iiVar;
        }
        return v61.p(objArrCopyOf, i25);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.q7
    public void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        bn0 bn0Var;
        f50 f50Var;
        int i11;
        int i12;
        bn0 bn0Var2;
        int i13;
        int i14;
        int iO;
        bn0 bn0Var3 = (bn0) this.f8821b;
        bn0Var3.z(i4 + i10, bArr);
        bn0Var3.E(i4);
        if (((Inflater) this.f8824e) == null) {
            this.f8824e = new Inflater();
        }
        bn0 bn0Var4 = (bn0) this.f8822c;
        if (zr0.i(bn0Var3, bn0Var4, (Inflater) this.f8824e)) {
            bn0Var3.z(bn0Var4.f6619c, bn0Var4.f6617a);
        }
        z7 z7Var = (z7) this.f8823d;
        int i15 = 0;
        z7Var.f15583d = 0;
        bn0 bn0Var5 = z7Var.f15580a;
        z7Var.f15584e = 0;
        z7Var.f15585f = 0;
        z7Var.f15586g = 0;
        z7Var.f15587h = 0;
        z7Var.f15588i = 0;
        bn0Var5.y(0);
        z7Var.f15582c = false;
        int[] iArr = z7Var.f15581b;
        ArrayList arrayList = new ArrayList();
        while (bn0Var3.B() >= 3) {
            int i16 = bn0Var3.f6619c;
            int iK = bn0Var3.K();
            int iL = bn0Var3.L();
            int i17 = bn0Var3.f6618b + iL;
            if (i17 > i16) {
                bn0Var3.E(i16);
                bn0Var = bn0Var5;
                f50Var = null;
                i11 = i15;
            } else {
                if (iK != 128) {
                    switch (iK) {
                        case 20:
                            if (iL % 5 != 2) {
                                bn0Var2 = bn0Var3;
                                bn0Var = bn0Var5;
                            } else {
                                bn0Var3.G(2);
                                Arrays.fill(iArr, i15);
                                int i18 = iL / 5;
                                int i19 = i15;
                                while (i19 < i18) {
                                    int iK2 = bn0Var3.K();
                                    int iK3 = bn0Var3.K();
                                    int iK4 = bn0Var3.K();
                                    int iK5 = bn0Var3.K();
                                    double d10 = iK3;
                                    int iK6 = bn0Var3.K() << 24;
                                    String str = zr0.f15760a;
                                    bn0 bn0Var6 = bn0Var3;
                                    double d11 = iK4 - 128;
                                    double d12 = iK5 - 128;
                                    iArr[iK2] = (Math.max(0, Math.min((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 255)) << 8) | iK6 | (Math.max(0, Math.min((int) ((1.402d * d11) + d10), 255)) << 16) | Math.max(0, Math.min((int) ((1.772d * d12) + d10), 255));
                                    i19++;
                                    bn0Var3 = bn0Var6;
                                    bn0Var5 = bn0Var5;
                                }
                                bn0Var2 = bn0Var3;
                                bn0Var = bn0Var5;
                                z7Var.f15582c = true;
                            }
                            bn0Var3 = bn0Var2;
                            i11 = 0;
                            f50Var = null;
                            break;
                        case 21:
                            if (iL >= 4) {
                                bn0Var3.G(3);
                                int i20 = iL - 4;
                                if ((128 & bn0Var3.K()) == 0) {
                                    i13 = bn0Var5.f6618b;
                                    i14 = bn0Var5.f6619c;
                                    if (i13 < i14 && i20 > 0) {
                                        int iMin = Math.min(i20, i14 - i13);
                                        bn0Var3.H(bn0Var5.f6617a, i13, iMin);
                                        bn0Var5.E(i13 + iMin);
                                    }
                                } else if (i20 >= 7 && (iO = bn0Var3.O()) >= 4) {
                                    z7Var.f15587h = bn0Var3.L();
                                    z7Var.f15588i = bn0Var3.L();
                                    bn0Var5.y(iO - 4);
                                    i20 = iL - 11;
                                    i13 = bn0Var5.f6618b;
                                    i14 = bn0Var5.f6619c;
                                    if (i13 < i14) {
                                        int iMin2 = Math.min(i20, i14 - i13);
                                        bn0Var3.H(bn0Var5.f6617a, i13, iMin2);
                                        bn0Var5.E(i13 + iMin2);
                                    }
                                }
                            }
                            bn0Var = bn0Var5;
                            f50Var = null;
                            i11 = i15;
                            break;
                        case 22:
                            if (iL >= 19) {
                                z7Var.f15583d = bn0Var3.L();
                                z7Var.f15584e = bn0Var3.L();
                                bn0Var3.G(11);
                                z7Var.f15585f = bn0Var3.L();
                                z7Var.f15586g = bn0Var3.L();
                            }
                            bn0Var = bn0Var5;
                            f50Var = null;
                            i11 = i15;
                            break;
                        default:
                            bn0Var = bn0Var5;
                            f50Var = null;
                            i11 = i15;
                            break;
                    }
                } else {
                    bn0 bn0Var7 = bn0Var3;
                    bn0Var = bn0Var5;
                    if (z7Var.f15583d == 0 || z7Var.f15584e == 0 || z7Var.f15587h == 0 || z7Var.f15588i == 0 || (i12 = bn0Var.f6619c) == 0 || bn0Var.f6618b != i12 || !z7Var.f15582c) {
                        f50Var = null;
                    } else {
                        bn0Var.E(0);
                        int i21 = z7Var.f15587h * z7Var.f15588i;
                        int[] iArr2 = new int[i21];
                        int i22 = 0;
                        while (i22 < i21) {
                            int iK7 = bn0Var.K();
                            if (iK7 != 0) {
                                iArr2[i22] = iArr[iK7];
                                i22++;
                            } else {
                                int iK8 = bn0Var.K();
                                if (iK8 != 0) {
                                    int iK9 = iK8 & 63;
                                    if ((iK8 & 64) != 0) {
                                        iK9 = (iK9 << 8) | bn0Var.K();
                                    }
                                    int i23 = (iK8 & 128) == 0 ? iArr[0] : iArr[bn0Var.K()];
                                    int i24 = i22 + iK9;
                                    Arrays.fill(iArr2, i22, i24, i23);
                                    i22 = i24;
                                }
                            }
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, z7Var.f15587h, z7Var.f15588i, Bitmap.Config.ARGB_8888);
                        float f10 = z7Var.f15585f;
                        float f11 = z7Var.f15583d;
                        float f12 = f10 / f11;
                        float f13 = z7Var.f15586g;
                        float f14 = z7Var.f15584e;
                        f50Var = new f50(null, null, null, bitmapCreateBitmap, f13 / f14, 0, 0, f12, 0, Integer.MIN_VALUE, -3.4028235E38f, z7Var.f15587h / f11, z7Var.f15588i / f14, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                    }
                    i11 = 0;
                    z7Var.f15583d = 0;
                    z7Var.f15584e = 0;
                    z7Var.f15585f = 0;
                    z7Var.f15586g = 0;
                    z7Var.f15587h = 0;
                    z7Var.f15588i = 0;
                    bn0Var.y(0);
                    z7Var.f15582c = false;
                    bn0Var3 = bn0Var7;
                }
                bn0Var3.E(i17);
            }
            if (f50Var != null) {
                arrayList.add(f50Var);
            }
            i15 = i11;
            bn0Var5 = bn0Var;
        }
        cVar.mo33zza(new l7(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    public ca1 f(Bundle bundle, Object obj) {
        ms0 ms0VarC = ms0.c((Context) this.f8821b, 8);
        ms0VarC.zza();
        Set<ho0> set = (Set) this.f8822c;
        ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        ul ulVar = yl.Cd;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (!((String) wlVar.a(ulVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) wlVar2.a(ulVar)).split(","));
        }
        Bundle bundle2 = new Bundle();
        if (((Boolean) wlVar2.a(yl.V2)).booleanValue() && bundle != null) {
            u7.k.C.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (obj instanceof Bundle) {
                bundle.putLong("client-signals-start", jCurrentTimeMillis);
            } else {
                bundle.putLong("gms-signals-start", jCurrentTimeMillis);
            }
        }
        for (ho0 ho0Var : set) {
            if (!arrayList2.contains(String.valueOf(ho0Var.zzb()))) {
                u7.k.C.f33316k.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ListenableFuture listenableFutureZza = ho0Var.zza();
                listenableFutureZza.a(new wz(this, jElapsedRealtime, ho0Var, bundle2), ky.f9970h);
                arrayList.add(listenableFutureZza);
            }
        }
        ca1 ca1VarF = r41.Z(arrayList).f((Executor) this.f8823d, new mc0(arrayList, obj, bundle, bundle2, 2));
        if (rs0.a()) {
            yv0.N(ca1VarF, (qs0) this.f8824e, ms0VarC, false);
        }
        return ca1VarF;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        qs0 qs0Var;
        int i4;
        switch (this.f8820a) {
            case 6:
                u7.k.C.f33314h.d("OpenGmsgHandler.attributionReportingManager", th2);
                return;
            case 9:
                String strValueOf = String.valueOf((Uri) this.f8823d);
                int i10 = z7.z.f37050b;
                a8.m.f("Failed to parse gmsg params for: ".concat(strValueOf));
                return;
            case 10:
                ((jy) ((w30) this.f8824e).f14054e).k(new xz(this, th2, (wt0) this.f8821b, (String) this.f8822c, (xc.c) this.f8823d));
                return;
            case 14:
                return;
            case 20:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Y6)).booleanValue()) {
                    z7.z.l("Banner ad failed to load", th2);
                }
                hp0 hp0Var = (hp0) this.f8824e;
                synchronized (hp0Var) {
                    v20 v20Var = (v20) this.f8823d;
                    v7.z1 z1VarV = s80.v(th2, ((c60) v20Var.f13773t.zzb()).f6811l);
                    hp0Var.f8727n = z1VarV;
                    ((m70) v20Var.f13766m.zzb()).m(z1VarV);
                    iz.j(z1VarV.f34185a, "BannerAdLoader.onFailure", th2);
                    if (hp0Var.f8726m) {
                        hp0Var.e();
                        o80 o80Var = hp0Var.f8722h;
                        a90 a90Var = hp0Var.j;
                        synchronized (a90Var) {
                            i4 = a90Var.f6188a;
                        }
                        o80Var.A1(i4);
                    }
                    if (!((Boolean) xm.f14593c.o()).booleanValue() || (qs0Var = (qs0) this.f8821b) == null) {
                        rs0 rs0Var = hp0Var.f8723i;
                        ms0 ms0Var = (ms0) this.f8822c;
                        ms0Var.g(z1VarV);
                        ms0Var.b(th2);
                        ms0Var.a(false);
                        rs0Var.b(ms0Var.zzm());
                    } else {
                        qs0Var.f(z1VarV);
                        ms0 ms0Var2 = (ms0) this.f8822c;
                        ms0Var2.b(th2);
                        ms0Var2.a(false);
                        qs0Var.a(ms0Var2);
                        qs0Var.h();
                    }
                }
                return;
            case 23:
                return;
            default:
                ms0 ms0Var3 = (ms0) this.f8821b;
                if (ms0Var3 == null) {
                    return;
                }
                ms0Var3.a(false);
                qs0 qs0Var2 = (qs0) this.f8822c;
                if (qs0Var2 == null) {
                    ((wt0) this.f8824e).f14300f.b(ms0Var3.zzm());
                    return;
                } else {
                    qs0Var2.a(ms0Var3);
                    qs0Var2.h();
                    return;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r10 == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean h(com.google.android.gms.internal.ads.mh r9, com.google.android.gms.internal.ads.bc1 r10) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.hx.h(com.google.android.gms.internal.ads.mh, com.google.android.gms.internal.ads.bc1):boolean");
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) throws ia0 {
        boolean zP0;
        qt qtVar = (qt) this.f8822c;
        try {
            int iOrdinal = ((p7.a) this.f8823d).ordinal();
            if (iOrdinal == 1) {
                zP0 = qtVar.p0(new e9.b(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 5) {
                        zP0 = qtVar.R(new e9.b(context));
                    }
                    throw new ia0("Adapter failed to show.");
                }
                zP0 = qtVar.O(new e9.b(context));
            }
            if (zP0) {
                s70 s70Var = (s70) this.f8824e;
                if (s70Var == null) {
                    return;
                }
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15145p2)).booleanValue() || ((hq0) this.f8821b).Y != 2) {
                    return;
                }
                s70Var.c();
                return;
            }
            throw new ia0("Adapter failed to show.");
        } catch (Throwable th2) {
            throw new ia0(th2);
        }
    }

    public xr l(Context context, a8.a aVar, rs0 rs0Var) {
        xr xrVar;
        String str;
        synchronized (this.f8821b) {
            try {
                if (((xr) this.f8823d) == null) {
                    if (w(context)) {
                        str = (String) v7.r.f34166e.f34169c.a(yl.f14924c);
                    } else if (((Boolean) in.f9103h.o()).booleanValue()) {
                        str = (String) v7.r.f34166e.f34169c.a(yl.f14888a);
                    } else {
                        str = (String) v7.r.f34166e.f34169c.a(yl.f14906b);
                    }
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    this.f8823d = new xr(context, aVar, str, rs0Var);
                }
                xrVar = (xr) this.f8823d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xrVar;
    }

    public synchronized void n(hb hbVar) {
        try {
            HashMap map = (HashMap) this.f8821b;
            String strD = hbVar.d();
            List list = (List) map.remove(strD);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (nb.f10833a) {
                nb.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strD);
            }
            hb hbVar2 = (hb) list.remove(0);
            map.put(strD, list);
            synchronized (hbVar2.f8604e) {
                hbVar2.G = this;
            }
            try {
                ((BlockingQueue) this.f8823d).put(hbVar2);
            } catch (InterruptedException e10) {
                nb.c("Couldn't add request to queue. %s", e10.toString());
                Thread.currentThread().interrupt();
                za zaVar = (za) this.f8822c;
                zaVar.f15611d = true;
                zaVar.interrupt();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public rh o(int i4) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f8823d;
        String string = i4 == 1 ? sharedPreferences.getString(x(), null) : sharedPreferences.getString(u(), null);
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] bArrN = b9.b.n(string);
                rh rhVarE = rh.E(qo1.t(bArrN, 0, bArrN.length));
                String strZ = rhVarE.z();
                File fileK = bp1.k(q(), strZ, "pcam.jar");
                if (!fileK.exists()) {
                    fileK = bp1.k(q(), strZ, "pcam");
                }
                File fileK2 = bp1.k(q(), strZ, "pcbc");
                if (fileK.exists() && fileK2.exists()) {
                    return rhVarE;
                }
            } catch (qp1 unused) {
            }
        }
        return null;
    }

    public synchronized boolean p(hb hbVar) {
        try {
            HashMap map = (HashMap) this.f8821b;
            String strD = hbVar.d();
            if (!map.containsKey(strD)) {
                map.put(strD, null);
                synchronized (hbVar.f8604e) {
                    hbVar.G = this;
                }
                if (nb.f10833a) {
                    nb.b("new request, sending to network %s", strD);
                }
                return false;
            }
            List arrayList = (List) map.get(strD);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            hbVar.a("waiting-for-response");
            arrayList.add(hbVar);
            map.put(strD, arrayList);
            if (nb.f10833a) {
                nb.b("Request for cacheKey=%s is in flight, putting on hold.", strD);
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public File q() {
        File file = new File((File) this.f8821b, Integer.toString(((lh) this.f8824e).f10224a));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public a80 r(Set set) {
        return new a80(set);
    }

    public mr0 s() {
        rq0 rq0VarZzb = ((c70) this.f8822c).zzb();
        v7.b3 b3Var = rq0VarZzb.f12490d;
        String str = rq0VarZzb.f12493g;
        v7.h3 h3Var = rq0VarZzb.f12496k;
        jr0 jr0Var = (jr0) ((zq0) this.f8821b).f15753c;
        return new mr0(b3Var, str, new sv(jr0Var.f9487a).a().j, jr0Var.C, h3Var);
    }

    public ic1 t() throws GeneralSecurityException {
        ps0 ps0Var;
        pn1 pn1VarB;
        nc1 nc1Var = (nc1) this.f8821b;
        if (nc1Var == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        ps0 ps0Var2 = (ps0) this.f8822c;
        if (ps0Var2 == null || (ps0Var = (ps0) this.f8823d) == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (nc1Var.f10861a != ((pn1) ps0Var2.f11737b).f11716a.length) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (nc1Var.f10862b != ((pn1) ps0Var.f11737b).f11716a.length) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        if (nc1Var.a() && ((Integer) this.f8824e) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((nc1) this.f8821b).a() && ((Integer) this.f8824e) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        ob1 ob1Var = ((nc1) this.f8821b).f10865e;
        if (ob1Var == ob1.f11276h) {
            pn1VarB = of1.f11308a;
        } else if (ob1Var == ob1.f11275g) {
            pn1VarB = of1.a(((Integer) this.f8824e).intValue());
        } else {
            if (ob1Var != ob1.f11274f) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(((nc1) this.f8821b).f10865e)));
            }
            pn1VarB = of1.b(((Integer) this.f8824e).intValue());
        }
        return new ic1((nc1) this.f8821b, (ps0) this.f8822c, (ps0) this.f8823d, pn1VarB, (Integer) this.f8824e);
    }

    public String u() {
        int i4 = ((lh) this.f8824e).f10224a;
        return s.f0.m(i4, "FBAMTD", new StringBuilder(String.valueOf(i4).length() + 6));
    }

    public void v(int i4, ListenableFuture listenableFuture) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
            a8.g gVar = new a8.g(this, i4, 6);
            listenableFuture.a(new ka1(0, listenableFuture, gVar), (ra1) this.f8821b);
        }
    }

    public String x() {
        int i4 = ((lh) this.f8824e).f10224a;
        return s.f0.m(i4, "LATMTD", new StringBuilder(String.valueOf(i4).length() + 6));
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        rr rrVar = (rr) obj;
        z7.z.k("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.f8822c;
        my myVar = (my) this.f8823d;
        zr zrVar = (zr) this.f8824e;
        or orVar = (or) this.f8821b;
        zrVar.getClass();
        try {
            z7.d0 d0Var = u7.k.C.f33309c;
            String string = UUID.randomUUID().toString();
            sp.j.a(string, new yr(zrVar, orVar, myVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", ((wr) zrVar.f15758d).zzb(obj2));
            String str = (String) zrVar.f15756b;
            br brVar = (br) rrVar;
            brVar.getClass();
            brVar.zzc(str, jSONObject.toString());
        } catch (Exception e10) {
            try {
                myVar.c(e10);
                int i4 = z7.z.f37050b;
                a8.m.d("Unable to invokeJavascript", e10);
            } finally {
                orVar.s();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        return (hq0) this.f8821b;
    }

    public hx(Context context, b9.a aVar, z7.b0 b0Var, kx kxVar) {
        this.f8820a = 0;
        this.f8821b = aVar;
        ot1 ot1VarA = ot1.a(context);
        ot1 ot1VarA2 = ot1.a(b0Var);
        int i4 = 0;
        this.f8822c = mt1.a(new dx(ot1VarA, ot1VarA2, i4));
        ot1 ot1VarA3 = ot1.a(aVar);
        mt1 mt1VarA = mt1.a(new fx(ot1VarA3, ot1VarA2, ot1.a(kxVar), i4));
        this.f8823d = mt1VarA;
        this.f8824e = mt1.a(new ox(ot1VarA, new gx(ot1VarA3, mt1VarA), 0));
    }

    /* JADX WARN: Code duplicated, block: B:265:0x0687  */
    /* JADX WARN: Code duplicated, block: B:267:0x06af  */
    /* JADX WARN: Code duplicated, block: B:269:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:270:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:278:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:299:0x074e  */
    /* JADX WARN: Code duplicated, block: B:325:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:328:0x07fe A[Catch: all -> 0x07cc, TRY_LEAVE, TryCatch #5 {all -> 0x07cc, blocks: (B:310:0x0788, B:314:0x07ba, B:316:0x07c0, B:326:0x07ea, B:328:0x07fe, B:321:0x07d0, B:323:0x07da, B:324:0x07df, B:340:0x083e), top: B:384:0x0788, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x081e A[Catch: all -> 0x0825, TryCatch #2 {all -> 0x0825, blocks: (B:330:0x080c, B:332:0x081e, B:335:0x0827, B:337:0x0837), top: B:377:0x080c }] */
    /* JADX WARN: Code duplicated, block: B:337:0x0837 A[Catch: all -> 0x0825, TRY_LEAVE, TryCatch #2 {all -> 0x0825, blocks: (B:330:0x080c, B:332:0x081e, B:335:0x0827, B:337:0x0837), top: B:377:0x080c }] */
    /* JADX WARN: Code duplicated, block: B:350:0x087b  */
    /* JADX WARN: Code duplicated, block: B:352:0x0893  */
    /* JADX WARN: Code duplicated, block: B:353:0x0895  */
    /* JADX WARN: Code duplicated, block: B:360:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:362:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:363:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:365:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:377:0x080c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x07c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v244 */
    /* JADX WARN: Type inference failed for: r0v245 */
    /* JADX WARN: Type inference failed for: r0v251 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) throws URISyntaxException {
        boolean zB;
        Intent uri;
        ul ulVar;
        v7.r rVar;
        boolean z2;
        String str;
        HashMap map;
        String string;
        boolean z8;
        String str2;
        String str3;
        String str4;
        boolean zEquals;
        Bundle bundleX;
        Context context;
        zp zpVar;
        w7.c cVarA;
        ul ulVar2;
        v7.r rVar2;
        z60 z60Var;
        Uri data;
        Uri uriC;
        boolean zA;
        qs0 qs0Var;
        w30 w30Var;
        int i4;
        long j;
        int i10 = 6;
        int i11 = 7;
        int i12 = 1;
        int i13 = 0;
        ?? r7 = 0;
        switch (this.f8820a) {
            case 6:
                String str5 = (String) obj;
                ul ulVar3 = yl.Ob;
                v7.r rVar3 = v7.r.f34166e;
                if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                    ((Map) this.f8821b).put("u", str5);
                }
                bq bqVar = (bq) this.f8824e;
                v7.a aVar = (v7.a) this.f8822c;
                Map map2 = (Map) this.f8821b;
                String str6 = (String) this.f8823d;
                bqVar.getClass();
                u00 u00Var = (u00) aVar;
                hq0 hq0VarQ = u00Var.q();
                jq0 jq0VarN0 = u00Var.n0();
                String str7 = "";
                if (hq0VarQ == null || jq0VarN0 == null) {
                    zB = false;
                } else {
                    str7 = jq0VarN0.f9467b;
                    zB = hq0VarQ.b();
                }
                boolean z10 = (((Boolean) rVar3.f34169c.a(yl.f15269wc)).booleanValue() && map2.containsKey("sc") && ((String) map2.get("sc")).equals("0")) ? false : true;
                boolean z11 = ((Boolean) rVar3.f34169c.a(yl.Ee)).booleanValue() && map2.containsKey("ig_cl") && ((String) map2.get("ig_cl")).equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                if ("expand".equalsIgnoreCase(str6)) {
                    if (u00Var.w0()) {
                        int i14 = z7.z.f37050b;
                        a8.m.f("Cannot expand WebView that is already expanded.");
                        return;
                    } else {
                        bqVar.i(false);
                        u00Var.x0(bq.a(map2), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map2.get("custom_close")), z10);
                        return;
                    }
                }
                if ("webapp".equalsIgnoreCase(str6)) {
                    bqVar.i(false);
                    boolean z12 = ((Boolean) rVar3.f34169c.a(yl.Md)).booleanValue() && Objects.equals(map2.get("is_allowed_for_lock_screen"), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                    if (str5 != null) {
                        u00Var.F0(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map2.get("custom_close")), bq.a(map2), str5, z10, z12);
                        return;
                    } else {
                        u00Var.Q(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(map2.get("custom_close")), bq.a(map2), (String) map2.get("html"), (String) map2.get("baseurl"), z10);
                        return;
                    }
                }
                boolean z13 = z10;
                if ("chrome_custom_tab".equalsIgnoreCase(str6)) {
                    Context context2 = u00Var.getContext();
                    if (((Boolean) rVar3.f34169c.a(yl.W5)).booleanValue()) {
                        z7.z.k("User opt out chrome custom tab.");
                        bqVar.j(10);
                    } else {
                        if (((Boolean) rVar3.f34169c.a(yl.P5)).booleanValue()) {
                            String strA = p.g.a(context2);
                            zA = (strA == null || context2.getPackageName().equals(strA)) ? false : true;
                        } else {
                            zA = im.a(context2);
                        }
                        if (zA) {
                            boolean z14 = zB;
                            bqVar.i(true);
                            if (TextUtils.isEmpty(str5)) {
                                int i15 = z7.z.f37050b;
                                a8.m.f("Cannot open browser with null or empty url");
                                bqVar.j(7);
                                return;
                            }
                            Uri uriC2 = bq.c(bq.b(u00Var.getContext(), u00Var.H0(), Uri.parse(str5), u00Var.B(), u00Var.zzj(), u00Var.N()));
                            if (z14 && bqVar.f6657e != null && bqVar.f(aVar, u00Var.getContext(), uriC2.toString(), str7)) {
                                return;
                            }
                            bqVar.E = new yp(bqVar);
                            String string2 = uriC2.toString();
                            y7.a aVar2 = bqVar.E;
                            Bundle bundle = new Bundle();
                            if (((Boolean) rVar3.f34169c.a(yl.V5)).booleanValue()) {
                                if (map2.containsKey("cct_init_h")) {
                                    try {
                                        bundle.putInt("h", Integer.parseInt((String) map2.get("cct_init_h")));
                                    } catch (NumberFormatException e10) {
                                        z7.z.l("Invalid cct initial height parameter.", e10);
                                        u7.k.C.f33314h.d("OpenGmsgHandler.getChromeCustomTabConfigBundle", e10);
                                    }
                                }
                                if (map2.containsKey("cct_bp")) {
                                    try {
                                        bundle.putInt("cbp", Integer.parseInt((String) map2.get("cct_bp")));
                                    } catch (NumberFormatException e11) {
                                        z7.z.l("Invalid cct close button position parameter.", e11);
                                        u7.k.C.f33314h.d("OpenGmsgHandler.getChromeCustomTabConfigBundle", e11);
                                    }
                                }
                                break;
                            }
                            u00Var.D0(new y7.e(null, string2, null, null, null, null, null, null, new e9.b(aVar2), true, bundle), z13, z11, str7);
                            return;
                        }
                        bqVar.j(4);
                    }
                    map2.put("use_first_package", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                    map2.put("use_running_process", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                    bqVar.h(aVar, map2, zB, str7, z13, z11);
                    return;
                }
                boolean z15 = zB;
                boolean z16 = z13;
                if ("app".equalsIgnoreCase(str6) && AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE.equalsIgnoreCase((String) map2.get("system_browser"))) {
                    bqVar.h(aVar, map2, z15, str7, z16, z11);
                    return;
                }
                boolean z17 = z11;
                String str8 = str7;
                int i16 = 4;
                if ("open_app".equalsIgnoreCase(str6)) {
                    if (((Boolean) rVar3.f34169c.a(yl.L9)).booleanValue()) {
                        bqVar.i(true);
                        String str9 = (String) map2.get("p");
                        if (str9 == null) {
                            int i17 = z7.z.f37050b;
                            a8.m.f("Package name missing from open app action.");
                            return;
                        }
                        if (z15 && bqVar.f6657e != null && bqVar.f(aVar, u00Var.getContext(), str9, str8)) {
                            return;
                        }
                        PackageManager packageManager = u00Var.getContext().getPackageManager();
                        if (packageManager == null) {
                            int i18 = z7.z.f37050b;
                            a8.m.f("Cannot get package manager from open app action.");
                            return;
                        } else {
                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str9);
                            if (launchIntentForPackage != null) {
                                u00Var.D0(new y7.e(launchIntentForPackage, bqVar.E), z16, z17, str8);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                bqVar.i(true);
                String str10 = (String) map2.get("intent_url");
                if (!TextUtils.isEmpty(str10)) {
                    try {
                        i16 = 4;
                        uri = Intent.parseUri(str10, 0);
                    } catch (URISyntaxException e12) {
                        String strValueOf = String.valueOf(str10);
                        int i19 = z7.z.f37050b;
                        a8.m.d("Error parsing the url: ".concat(strValueOf), e12);
                        uri = null;
                    }
                    if (uri != null && uri.getData() != null) {
                        data = uri.getData();
                        if (!Uri.EMPTY.equals(data)) {
                            uriC = bq.c(bq.b(u00Var.getContext(), u00Var.H0(), data, u00Var.B(), u00Var.zzj(), u00Var.N()));
                            if (!TextUtils.isEmpty(uri.getType())) {
                                uri.setData(uriC);
                            } else if (((Boolean) v7.r.f34166e.f34169c.a(yl.M9)).booleanValue()) {
                                uri.setDataAndType(uriC, uri.getType());
                            } else {
                                uri.setData(uriC);
                            }
                        }
                    }
                    ulVar = yl.f15020ha;
                    rVar = v7.r.f34166e;
                    if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && "intent_async".equalsIgnoreCase(str6) && map2.containsKey("event_id")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (((Boolean) rVar.f34169c.a(yl.Je)).booleanValue() || (z60Var = bqVar.C) == null) {
                        z2 = z2;
                        z15 = z15;
                        str = str5;
                    } else {
                        synchronized (z60Var.f15573a) {
                            int i20 = z60Var.f15575c.E0;
                            if (i20 <= 0 || z60Var.E) {
                                str = str5;
                            } else {
                                jt0 jt0Var = z60Var.D;
                                z60Var.f15576d.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                jt0Var.c();
                                ((kt0) jt0Var.f6964b).B(jCurrentTimeMillis);
                                z60Var.E = true;
                                str = str5;
                                z60Var.f15578f.schedule(new g40(z60Var, 6), i20, TimeUnit.MILLISECONDS);
                            }
                        }
                    }
                    if (((Boolean) rVar.f34169c.a(yl.Me)).booleanValue() && bqVar.D != null && map2.get("hf") != null && ((String) map2.get("hf")).equals(CommonGetHeaderBiddingToken.HB_TOKEN_VERSION) && map2.get("hstp") != null) {
                        try {
                            str2 = (String) map2.get("hstp");
                            str3 = (String) map2.get("hsr");
                            str4 = (String) map2.get("hseqp");
                            zEquals = ((String) map2.getOrDefault("hsat", "false")).equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                            if (str3 != null && str4 != null) {
                                if (TextUtils.isEmpty(str4)) {
                                    bundleX = null;
                                } else {
                                    try {
                                        bundleX = kb.a2.x(new JSONObject(str4));
                                    } catch (JSONException e13) {
                                        int i21 = z7.z.f37050b;
                                        if (a8.m.j(i16)) {
                                            Log.i("Ads", "Failed to parse extra query params", e13);
                                        }
                                        u7.k.C.f33314h.d("OpenGmsgHandler.parseHsdpExtraQueryParams", e13);
                                        bundleX = null;
                                    }
                                }
                                t60 t60Var = bqVar.D;
                                context = ((u00) aVar).getContext();
                                zpVar = new zp(bqVar, str8);
                                cVarA = t60Var.a(context);
                                if (cVarA != null) {
                                    cVarA.open(new e9.b(context), str2, str3, bundleX, zEquals, zpVar);
                                }
                                if (z16) {
                                    try {
                                        ulVar2 = yl.Ne;
                                        rVar2 = v7.r.f34166e;
                                        if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                                            ((v90) aVar).w();
                                        }
                                        if (((Boolean) rVar2.f34169c.a(yl.Oe)).booleanValue()) {
                                            aVar.u();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z8 = true;
                                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Re)).booleanValue()) {
                                            dv.e(u00Var.getContext()).b("HsdpServiceUnsampled.invokeOpen", th);
                                        } else {
                                            dv.a(u00Var.getContext()).b("HsdpService.invokeOpen", th);
                                        }
                                        z16 = z8;
                                        map = new HashMap();
                                        if (z2) {
                                            aq aqVar = new aq(bqVar, z16, aVar, map, map2);
                                            bqVar = bqVar;
                                            aVar = aVar;
                                            map2 = map2;
                                            bqVar.E = aqVar;
                                            z16 = false;
                                        }
                                        if (uri != null) {
                                            if (z15) {
                                            }
                                            u00Var.D0(new y7.e(uri, bqVar.E), z16, z17, str8);
                                            return;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            string = str;
                                        } else {
                                            string = bq.c(bq.b(u00Var.getContext(), u00Var.H0(), Uri.parse(str), u00Var.B(), u00Var.zzj(), u00Var.N())).toString();
                                        }
                                        if (z15) {
                                        }
                                        u00Var.D0(new y7.e((String) map2.get("i"), string, (String) map2.get("m"), (String) map2.get("p"), (String) map2.get("c"), (String) map2.get("f"), (String) map2.get("e"), bqVar.E), z16, z17, str8);
                                        return;
                                    }
                                }
                                return;
                            }
                            z7.z.k("HSDP service parameters missing.");
                        } catch (Throwable th3) {
                            th = th3;
                            z8 = z16;
                        }
                    }
                    map = new HashMap();
                    if (z2) {
                        aq aqVar2 = new aq(bqVar, z16, aVar, map, map2);
                        bqVar = bqVar;
                        aVar = aVar;
                        map2 = map2;
                        bqVar.E = aqVar2;
                        z16 = false;
                    }
                    if (uri != null) {
                        if (z15 || bqVar.f6657e == null || !bqVar.f(aVar, u00Var.getContext(), uri.getData().toString(), str8)) {
                            u00Var.D0(new y7.e(uri, bqVar.E), z16, z17, str8);
                            return;
                        } else {
                            if (z2) {
                                map.put((String) map2.get("event_id"), Boolean.TRUE);
                                ((ar) aVar).c("openIntentAsync", map);
                                return;
                            }
                            return;
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        string = bq.c(bq.b(u00Var.getContext(), u00Var.H0(), Uri.parse(str), u00Var.B(), u00Var.zzj(), u00Var.N())).toString();
                    } else {
                        string = str;
                    }
                    if (z15 || bqVar.f6657e == null || !bqVar.f(aVar, u00Var.getContext(), string, str8)) {
                        u00Var.D0(new y7.e((String) map2.get("i"), string, (String) map2.get("m"), (String) map2.get("p"), (String) map2.get("c"), (String) map2.get("f"), (String) map2.get("e"), bqVar.E), z16, z17, str8);
                        return;
                    } else {
                        if (z2) {
                            map.put((String) map2.get("event_id"), Boolean.TRUE);
                            ((ar) aVar).c("openIntentAsync", map);
                            return;
                        }
                        return;
                    }
                }
                break;
                uri = null;
                if (uri != null) {
                    data = uri.getData();
                    if (!Uri.EMPTY.equals(data)) {
                        uriC = bq.c(bq.b(u00Var.getContext(), u00Var.H0(), data, u00Var.B(), u00Var.zzj(), u00Var.N()));
                        if (!TextUtils.isEmpty(uri.getType())) {
                            uri.setData(uriC);
                        } else if (((Boolean) v7.r.f34166e.f34169c.a(yl.M9)).booleanValue()) {
                            uri.setDataAndType(uriC, uri.getType());
                        } else {
                            uri.setData(uriC);
                        }
                    }
                }
                ulVar = yl.f15020ha;
                rVar = v7.r.f34166e;
                if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (((Boolean) rVar.f34169c.a(yl.Je)).booleanValue()) {
                    z2 = z2;
                    z15 = z15;
                    str = str5;
                } else {
                    z2 = z2;
                    z15 = z15;
                    str = str5;
                }
                if (((Boolean) rVar.f34169c.a(yl.Me)).booleanValue()) {
                    str2 = (String) map2.get("hstp");
                    str3 = (String) map2.get("hsr");
                    str4 = (String) map2.get("hseqp");
                    zEquals = ((String) map2.getOrDefault("hsat", "false")).equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                    if (str3 != null) {
                        if (TextUtils.isEmpty(str4)) {
                            bundleX = kb.a2.x(new JSONObject(str4));
                        } else {
                            bundleX = null;
                        }
                        t60 t60Var2 = bqVar.D;
                        context = ((u00) aVar).getContext();
                        zpVar = new zp(bqVar, str8);
                        cVarA = t60Var2.a(context);
                        if (cVarA != null) {
                            cVarA.open(new e9.b(context), str2, str3, bundleX, zEquals, zpVar);
                        }
                        if (z16) {
                            ulVar2 = yl.Ne;
                            rVar2 = v7.r.f34166e;
                            if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                                ((v90) aVar).w();
                            }
                            if (((Boolean) rVar2.f34169c.a(yl.Oe)).booleanValue()) {
                                aVar.u();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    z7.z.k("HSDP service parameters missing.");
                }
                map = new HashMap();
                if (z2) {
                    aq aqVar3 = new aq(bqVar, z16, aVar, map, map2);
                    bqVar = bqVar;
                    aVar = aVar;
                    map2 = map2;
                    bqVar.E = aqVar3;
                    z16 = false;
                }
                if (uri != null) {
                    if (z15) {
                    }
                    u00Var.D0(new y7.e(uri, bqVar.E), z16, z17, str8);
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    string = bq.c(bq.b(u00Var.getContext(), u00Var.H0(), Uri.parse(str), u00Var.B(), u00Var.zzj(), u00Var.N())).toString();
                } else {
                    string = str;
                }
                if (z15) {
                }
                u00Var.D0(new y7.e((String) map2.get("i"), string, (String) map2.get("m"), (String) map2.get("p"), (String) map2.get("c"), (String) map2.get("f"), (String) map2.get("e"), bqVar.E), z16, z17, str8);
                return;
            case 9:
                ((o10) this.f8824e).n((Map) obj, (List) this.f8821b, (String) this.f8822c);
                return;
            case 10:
                ((jy) ((w30) this.f8824e).f14054e).k(new s1(i10, (wt0) this.f8821b, (String) obj, (xc.c) this.f8823d));
                return;
            case 14:
                u00 u00Var2 = (u00) obj;
                hq0 hq0Var = (hq0) this.f8821b;
                u00Var2.W0(hq0Var, (jq0) this.f8822c);
                o10 o10VarP = u00Var2.P();
                ul ulVar4 = yl.Rb;
                v7.r rVar4 = v7.r.f34166e;
                if (((Boolean) rVar4.f34169c.a(ulVar4)).booleanValue() && o10VarP != null) {
                    w30 w30Var2 = (w30) this.f8823d;
                    kd0 kd0Var = (kd0) this.f8824e;
                    o10VarP.t(w30Var2, kd0Var.f9791i, kd0Var.j);
                    o10VarP.x(w30Var2, kd0Var.f9791i, kd0Var.f9786d);
                }
                if (!((Boolean) rVar4.f34169c.a(yl.f14940cf)).booleanValue() || o10VarP == null) {
                    return;
                }
                f10 f10Var = o10VarP.f11094a;
                if (u7.k.C.f33330y.a(f10Var.getContext())) {
                    o10VarP.e("/logScionEvent");
                    new HashMap();
                    o10VarP.c("/logScionEvent", new qp(i12, f10Var.getContext(), hq0Var.f8771w0));
                    return;
                }
                return;
            case 20:
                hp0 hp0Var = (hp0) this.f8824e;
                w40 w40Var = (w40) obj;
                synchronized (hp0Var) {
                    if (w40Var != null) {
                        try {
                            w40Var.b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (hp0Var.f8726m) {
                        hp0Var.c();
                    }
                    if (!((Boolean) xm.f14593c.o()).booleanValue() || (qs0Var = (qs0) this.f8821b) == null) {
                        rs0 rs0Var = hp0Var.f8723i;
                        ms0 ms0Var = (ms0) this.f8822c;
                        ms0Var.f(w40Var.f11926a.f10971b);
                        ms0Var.i(w40Var.f11931f.f8581a);
                        ms0Var.a(true);
                        rs0Var.b(ms0Var.zzm());
                    } else {
                        qs0Var.e(w40Var.f11926a.f10971b);
                        qs0Var.g(w40Var.f11931f.f8581a);
                        ms0 ms0Var2 = (ms0) this.f8822c;
                        ms0Var2.a(true);
                        qs0Var.a(ms0Var2);
                        qs0Var.h();
                    }
                    break;
                }
                return;
            case 23:
                String str11 = (String) obj;
                u00 u00Var3 = (u00) this.f8821b;
                hq0 hq0VarQ2 = u00Var3.q();
                if (hq0VarQ2 == null || hq0VarQ2.f8744i0) {
                    jq0 jq0VarN1 = u00Var3.n0();
                    if (jq0VarN1 == null) {
                        u7.k.C.f33314h.d("BufferingGmsgHandlers.getBufferingClickGmsgHandler", new IllegalArgumentException("Common configuration cannot be null"));
                        return;
                    }
                    u7.k kVar = u7.k.C;
                    kVar.f33316k.getClass();
                    sb sbVar = new sb((kVar.f33314h.i(u00Var3.getContext()) || (((Boolean) v7.r.f34166e.f34169c.a(yl.f15265w7)).booleanValue() && hq0VarQ2 != null && hq0VarQ2.S) == true || (hq0VarQ2 != null && hq0VarQ2.f8736d0 != null) == true) ? 2 : 1, System.currentTimeMillis(), jq0VarN1.f9467b, str11);
                    ji0 ji0Var = (ji0) this.f8824e;
                    ji0Var.getClass();
                    ji0Var.k(new u50(i11, ji0Var, sbVar, (boolean) (r7 == true ? 1 : 0)));
                    return;
                }
                xc.c cVar = hq0VarQ2.f8773x0;
                ul ulVar5 = yl.Nb;
                v7.r rVar5 = v7.r.f34166e;
                if (!((Boolean) rVar5.f34169c.a(ulVar5)).booleanValue() || (w30Var = (w30) this.f8822c) == null || !w30.b(str11)) {
                    ((wt0) this.f8823d).b(str11, cVar, null, null);
                    return;
                }
                wt0 wt0Var = (wt0) this.f8823d;
                Random random = v7.p.f34156g.f34161e;
                if (TextUtils.isEmpty(str11)) {
                    return;
                }
                ListenableFuture listenableFutureR = r41.R(w30Var.c(str11, w30Var.f14053d.f6550a, random), ((Integer) rVar5.f34169c.a(yl.f14901ac)).intValue(), TimeUnit.MILLISECONDS, w30Var.f14056g);
                listenableFutureR.a(new ka1(i13, listenableFutureR, new hx(w30Var, wt0Var, str11, cVar)), w30Var.f14054e);
                return;
            default:
                wt0 wt0Var2 = (wt0) this.f8824e;
                ms0 ms0Var3 = (ms0) this.f8821b;
                a8.o oVar = (a8.o) obj;
                if (ms0Var3 != null) {
                    ms0Var3.a(oVar == a8.o.f311a);
                    qs0 qs0Var2 = (qs0) this.f8822c;
                    if (qs0Var2 == null) {
                        wt0Var2.f14300f.b(ms0Var3.zzm());
                    } else {
                        qs0Var2.a(ms0Var3);
                        qs0Var2.h();
                    }
                }
                j80 j80Var = (j80) this.f8823d;
                if (j80Var != null) {
                    String str12 = wt0Var2.f14298d.f318c;
                    if (TextUtils.isEmpty(str12)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str12);
                        String strOptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                        String strOptString2 = jSONObject.optString("precision");
                        String strOptString3 = jSONObject.optString(InAppPurchaseMetaData.KEY_CURRENCY);
                        long jOptLong = jSONObject.optLong("value", 0L);
                        int iHashCode = strOptString.hashCode();
                        int i22 = 3;
                        if (iHashCode != 66934) {
                            if (iHashCode == 66944) {
                                if (strOptString.equals("CPM")) {
                                    i4 = 1;
                                }
                                j = jOptLong;
                            } else if (iHashCode == 1349395245 && strOptString.equals("ONE_PIXEL")) {
                                j = jOptLong / 1000;
                                i4 = 3;
                            }
                            j = jOptLong;
                        } else {
                            i4 = strOptString.equals("CPC") ? 2 : 0;
                            j = jOptLong;
                        }
                        int iHashCode2 = strOptString2.hashCode();
                        if (iHashCode2 != -2131980260) {
                            if (iHashCode2 != 399232571) {
                                if (iHashCode2 == 1271254246 && strOptString2.equals("PUBLISHER_PROVIDED")) {
                                    i22 = 2;
                                } else {
                                    i22 = 0;
                                }
                            } else if (!strOptString2.equals("PRECISE")) {
                                i22 = 0;
                            }
                        } else if (strOptString2.equals("ESTIMATED")) {
                            i22 = 1;
                        } else {
                            i22 = 0;
                        }
                        v7.f3 f3Var = new v7.f3(i4, i22, j, strOptString3);
                        if ((z7.e0.v((rq0) j80Var.f9319d.f10970a.f8039b) != 1) != false && j80Var.f9317b.B0 && j80Var.f9318c.compareAndSet(false, true)) {
                            j80Var.v1(new vf(f3Var, 18));
                            return;
                        }
                        return;
                    } catch (JSONException e14) {
                        u7.k.C.f33314h.d("UrlPinger.pingUrl", e14);
                        return;
                    }
                }
                return;
        }
    }

    public hx(Context context, jy jyVar, Set set, qs0 qs0Var) {
        this.f8820a = 19;
        this.f8821b = context;
        this.f8823d = jyVar;
        this.f8822c = set;
        this.f8824e = qs0Var;
    }

    public hx(Context context, Executor executor, kw0 kw0Var, qw0 qw0Var) {
        this.f8820a = 25;
        this.f8821b = context;
        this.f8822c = executor;
        this.f8823d = kw0Var;
    }

    public hx(View view, u00 u00Var, p50 p50Var, iq0 iq0Var) {
        this.f8820a = 11;
        this.f8822c = view;
        this.f8824e = u00Var;
        this.f8821b = p50Var;
        this.f8823d = iq0Var;
    }

    public hx(hq0 hq0Var, qt qtVar, p7.a aVar) {
        this.f8820a = 17;
        this.f8824e = null;
        this.f8821b = hq0Var;
        this.f8822c = qtVar;
        this.f8823d = aVar;
    }

    public hx(zq0 zq0Var, c70 c70Var, Executor executor) {
        this.f8820a = 21;
        this.f8821b = zq0Var;
        this.f8822c = c70Var;
        this.f8823d = executor;
    }

    public /* synthetic */ hx(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f8820a = i4;
        this.f8821b = obj;
        this.f8822c = obj2;
        this.f8823d = obj3;
        this.f8824e = obj4;
    }

    public hx(int i4) {
        this.f8820a = i4;
        switch (i4) {
            case 7:
                this.f8821b = new Object();
                this.f8822c = new Object();
                break;
            case 29:
                this.f8821b = null;
                this.f8822c = null;
                this.f8823d = null;
                this.f8824e = null;
                break;
            default:
                this.f8821b = new bn0();
                this.f8822c = new bn0();
                this.f8823d = new z7();
                break;
        }
    }

    public hx(ai.a aVar) {
        this.f8820a = 27;
        this.f8824e = this;
        this.f8821b = aVar;
        mt1 mt1VarA = mt1.a(new p60((ot1) aVar.f969b, (ot1) aVar.f971d, (mt1) aVar.f978l, mt1.a(yv0.f15406k0), (mt1) aVar.f980n, (mt1) aVar.f976i, (ot1) aVar.f972e));
        this.f8822c = mt1VarA;
        this.f8823d = mt1.a(new p60((ot1) aVar.f971d, mt1VarA, (mt1) aVar.f978l, (mt1) aVar.f977k, mt1.a(s80.G), new dz0(this, 4), (ot1) aVar.f972e));
    }

    public hx(Context context, lh lhVar) {
        this.f8820a = 26;
        this.f8823d = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.f8821b = dir;
        File dir2 = context.getDir("tmppccache", 0);
        if (dir2.exists() && !dir2.isDirectory()) {
            dir2.delete();
        }
        if (!dir2.exists()) {
            dir2.mkdirs();
        }
        this.f8822c = dir2;
        this.f8824e = lhVar;
    }

    private final void j(Throwable th2) {
    }

    private final void k(Throwable th2) {
    }

    public hx(Context context, String str) {
        String packageName;
        this.f8820a = 5;
        this.f8823d = context;
        this.f8824e = str;
        this.f8821b = (String) s80.f12721c.o();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f8822c = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        linkedHashMap.put("device", z7.d0.O());
        if (context.getApplicationContext() != null) {
            packageName = context.getApplicationContext().getPackageName();
        } else {
            packageName = context.getPackageName();
        }
        linkedHashMap.put("app", packageName);
        boolean zF = z7.d0.f(context);
        String str2 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        linkedHashMap.put("is_lite_sdk", true != zF ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        ry0 ry0Var = kVar.f33321p;
        ry0Var.getClass();
        ListenableFuture listenableFutureI = ky.f9963a.I(new a6.u(ry0Var, context));
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((tv) listenableFutureI.get()).j));
            linkedHashMap.put("network_fine", Integer.toString(((tv) listenableFutureI.get()).f13334k));
        } catch (Exception e10) {
            u7.k.C.f33314h.d("CsiConfiguration.CsiConfiguration", e10);
        }
        ul ulVar = yl.f14991fd;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f8822c;
            z7.d0 d0Var2 = u7.k.C.f33309c;
            linkedHashMap2.put("is_bstar", true != z7.d0.d(context) ? "0" : str2);
        }
        if (((Boolean) wlVar2.a(yl.f14954db)).booleanValue() && ((Boolean) wlVar2.a(yl.f15128o3)).booleanValue()) {
            u7.k kVar2 = u7.k.C;
            if (tt.n(kVar2.f33314h.f7770g)) {
                return;
            }
            ((LinkedHashMap) this.f8822c).put("plugin", kVar2.f33314h.f7770g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public hx(JsonReader jsonReader, Bundle bundle) throws IOException {
        this.f8820a = 22;
        this.f8824e = bundle;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() && bundle != null) {
            u7.k.C.f33316k.getClass();
            bundle.putLong("server-response-parse-start", System.currentTimeMillis());
        }
        ?? arrayList = Collections.EMPTY_LIST;
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        jq0 jq0Var = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("responses".equals(strNextName)) {
                jsonReader.beginArray();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if ("ad_configs".equals(strNextName2)) {
                        arrayList = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            arrayList.add(new hq0(jsonReader));
                        }
                        jsonReader.endArray();
                    } else if (strNextName2.equals("common")) {
                        jq0Var = new jq0(jsonReader);
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.W2)).booleanValue() && bundle != null) {
                            bundle.putLong("normalize-ad-response-start", jq0Var.f9483s);
                            bundle.putLong("normalize-ad-response-end", jq0Var.f9484t);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                jsonReader.endArray();
            } else if (strNextName.equals("actions")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginObject();
                    String strNextString = null;
                    JSONObject jSONObjectS = null;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        if (MediationMetaData.KEY_NAME.equals(strNextName3)) {
                            strNextString = jsonReader.nextString();
                        } else if ("info".equals(strNextName3)) {
                            jSONObjectS = kb.a2.s(jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    if (strNextString != null) {
                        arrayList2.add(new mq0(strNextString, jSONObjectS));
                    }
                    jsonReader.endObject();
                }
                jsonReader.endArray();
            }
        }
        this.f8823d = arrayList2;
        this.f8821b = arrayList;
        this.f8822c = jq0Var == null ? new jq0(new JsonReader(new StringReader("{}"))) : jq0Var;
    }

    public hx(za zaVar, BlockingQueue blockingQueue, wy0 wy0Var) {
        this.f8820a = 4;
        this.f8821b = new HashMap();
        this.f8824e = wy0Var;
        this.f8822c = zaVar;
        this.f8823d = blockingQueue;
    }

    public hx(w30 w30Var, wt0 wt0Var, String str, xc.c cVar) {
        this.f8820a = 10;
        this.f8821b = wt0Var;
        this.f8822c = str;
        this.f8823d = cVar;
        Objects.requireNonNull(w30Var);
        this.f8824e = w30Var;
    }

    public hx(r71 r71Var, l11 l11Var, u50 u50Var, l11 l11Var2) {
        Object objN;
        this.f8820a = 28;
        if (r71Var != null) {
            objN = v61.n(r71Var);
        } else {
            s61 s61Var = v61.f13811b;
            objN = r71.f12346e;
        }
        this.f8821b = objN;
        this.f8822c = l11Var;
        this.f8823d = u50Var;
        this.f8824e = l11Var2;
    }
}
