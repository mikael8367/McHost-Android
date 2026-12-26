package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n8 implements n7, u7.d, ja1, w8.b, w8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10805f;

    public /* synthetic */ n8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f10800a = i4;
        this.f10801b = obj;
        this.f10802c = obj2;
        this.f10803d = obj3;
        this.f10804e = obj4;
        this.f10805f = obj5;
    }

    public static n8 b(String str, qo1 qo1Var, vb1 vb1Var, wb1 wb1Var, Integer num) throws GeneralSecurityException {
        wb1 wb1Var2 = wb1.f14156f;
        if (num != null && wb1Var.equals(wb1Var2)) {
            throw new GeneralSecurityException("Cannot set idRequirement for OutputPrefixType RAW");
        }
        if (num == null && !wb1Var.equals(wb1Var2)) {
            throw new GeneralSecurityException("Cannot have null idRequirement unless OutputPrefixType is RAW");
        }
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < '!' || cCharAt > '~') {
                StringBuilder sb2 = new StringBuilder(str.length() + 50 + String.valueOf(i4).length());
                sb2.append("typeURL ");
                sb2.append(str);
                sb2.append(" contains non-ascii character at position ");
                sb2.append(i4);
                throw new GeneralSecurityException(sb2.toString());
            }
        }
        return new n8(str, qo1Var, vb1Var, wb1Var, num, 11);
    }

    public static ne e() {
        zd zdVarH0 = ne.H0();
        zdVarH0.i(32768L);
        return (ne) zdVarH0.e();
    }

    @Override // w8.c
    public void M(v8.b bVar) {
        try {
            ((LinkedBlockingQueue) this.f10804e).put(e());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.n7
    public ArrayList a(long j) {
        Map map = (Map) this.f10803d;
        HashMap map2 = (HashMap) this.f10804e;
        HashMap map3 = (HashMap) this.f10805f;
        i8 i8Var = (i8) this.f10801b;
        ArrayList arrayList = new ArrayList();
        String str = i8Var.f8946h;
        i8Var.g(j, str, arrayList);
        TreeMap treeMap = new TreeMap();
        i8Var.h(j, false, str, treeMap);
        i8Var.j(j, map, map2, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Pair pair = (Pair) arrayList.get(i4);
            String str2 = (String) map3.get(pair.second);
            if (str2 != null) {
                byte[] bArrDecode = Base64.decode(str2, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                l8 l8Var = (l8) map2.get(pair.first);
                l8Var.getClass();
                Layout.Alignment alignment = null;
                arrayList2.add(new f50(null, alignment, alignment, bitmapDecodeByteArray, l8Var.f10058c, 0, l8Var.f10060e, l8Var.f10057b, 0, Integer.MIN_VALUE, -3.4028235E38f, l8Var.f10061f, l8Var.f10062g, l8Var.j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            l8 l8Var2 = (l8) map2.get(entry.getKey());
            l8Var2.getClass();
            b50 b50Var = (b50) entry.getValue();
            CharSequence charSequence = b50Var.f6464a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (g8 g8Var : (g8[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), g8.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(g8Var), spannableStringBuilder.getSpanEnd(g8Var), (CharSequence) "");
            }
            int i10 = 0;
            while (i10 < spannableStringBuilder.length()) {
                int i11 = i10 + 1;
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    int i12 = i11;
                    while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                        i12++;
                    }
                    int i13 = i12 - i11;
                    if (i13 > 0) {
                        spannableStringBuilder.delete(i10, i13 + i10);
                    }
                }
                i10 = i11;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i14 = 0;
            while (i14 < spannableStringBuilder.length() - 1) {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i14) == '\n' && spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
                i14 = i15;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i16 = 0;
            while (i16 < spannableStringBuilder.length() - 1) {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i16) == ' ' && spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
                i16 = i17;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f10 = l8Var2.f10058c;
            int i18 = l8Var2.f10059d;
            b50Var.f6468e = f10;
            b50Var.f6469f = i18;
            b50Var.f6470g = l8Var2.f10060e;
            b50Var.f6471h = l8Var2.f10057b;
            b50Var.f6474l = l8Var2.f10061f;
            float f11 = l8Var2.f10064i;
            int i19 = l8Var2.f10063h;
            b50Var.f6473k = f11;
            b50Var.j = i19;
            b50Var.f6476n = l8Var2.j;
            arrayList2.add(b50Var.a());
        }
        return arrayList2;
    }

    public ListenableFuture c(String str) {
        a8.o oVar = a8.o.f312b;
        if (str != null) {
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f14995g)).booleanValue() || !str.isEmpty()) {
                try {
                    return h(str, 0L, 1);
                } catch (NullPointerException | RejectedExecutionException unused) {
                    return r41.f(oVar);
                }
            }
        }
        return r41.f(oVar);
    }

    @Override // com.google.android.gms.internal.ads.n7
    public long f(int i4) {
        return ((long[]) this.f10802c)[i4];
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        qs0 qs0Var;
        qs0 qs0Var2;
        qs0 qs0Var3;
        qs0 qs0Var4;
        switch (this.f10800a) {
            case 5:
                ms0 ms0Var = (ms0) this.f10803d;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Y6)).booleanValue()) {
                    z7.z.l("Native ad failed to load", th2);
                }
                o20 o20Var = (o20) this.f10804e;
                v7.z1 z1VarV = s80.v(th2, ((c60) o20Var.f11127p.zzb()).f6811l);
                ((m70) o20Var.f11123l.zzb()).m(z1VarV);
                fj fjVar = (fj) this.f10805f;
                ((q20) fjVar.f8022b).b().execute(new pa.k0(27, this, z1VarV));
                iz.j(z1VarV.f34185a, "NativeAdLoader.onFailure", th2);
                ((vf) this.f10801b).zza();
                if (!((Boolean) xm.f14593c.o()).booleanValue() || (qs0Var = (qs0) this.f10802c) == null) {
                    rs0 rs0Var = (rs0) fjVar.f8024d;
                    ms0Var.g(z1VarV);
                    ms0Var.b(th2);
                    ms0Var.a(false);
                    rs0Var.b(ms0Var.zzm());
                    return;
                }
                qs0Var.f(z1VarV);
                ms0Var.b(th2);
                ms0Var.a(false);
                qs0Var.a(ms0Var);
                qs0Var.h();
                return;
            case 6:
                ul ulVar = yl.Y6;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    z7.z.l("App open ad failed to load", th2);
                }
                cp0 cp0Var = (cp0) this.f10805f;
                t20 t20Var = (t20) cp0Var.f6958e.zzd();
                v7.z1 z1VarV2 = t20Var == null ? s80.v(th2, null) : s80.v(th2, t20Var.zza().f6811l);
                synchronized (cp0Var) {
                    try {
                        cp0Var.j = null;
                        if (t20Var != null) {
                            ((m70) t20Var.f13051m.zzb()).m(z1VarV2);
                            if (((Boolean) rVar.f34169c.a(yl.I9)).booleanValue()) {
                                cp0Var.f6955b.execute(new yo0(0, this, z1VarV2));
                            }
                        } else {
                            cp0Var.f6957d.m(z1VarV2);
                            cp0Var.b((zo0) this.f10804e).a().zza().f6806f.k();
                        }
                        iz.j(z1VarV2.f34185a, "AppOpenAdLoader.onFailure", th2);
                        ((xl0) this.f10801b).mo39zza();
                        if (!((Boolean) xm.f14593c.o()).booleanValue() || (qs0Var2 = (qs0) this.f10802c) == null) {
                            rs0 rs0Var2 = cp0Var.f6961h;
                            ms0 ms0Var2 = (ms0) this.f10803d;
                            ms0Var2.g(z1VarV2);
                            ms0Var2.b(th2);
                            ms0Var2.a(false);
                            rs0Var2.b(ms0Var2.zzm());
                        } else {
                            qs0Var2.f(z1VarV2);
                            ms0 ms0Var3 = (ms0) this.f10803d;
                            ms0Var3.b(th2);
                            ms0Var3.a(false);
                            qs0Var2.a(ms0Var3);
                            qs0Var2.h();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 7:
                ul ulVar2 = yl.Y6;
                v7.r rVar2 = v7.r.f34166e;
                if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                    z7.z.l("Interstitial ad failed to load", th2);
                }
                y20 y20Var = (y20) this.f10804e;
                v7.z1 z1VarV3 = s80.v(th2, ((c60) y20Var.f14734o.zzb()).f6811l);
                wp0 wp0Var = (wp0) this.f10805f;
                synchronized (wp0Var) {
                    try {
                        wp0Var.f14286i = null;
                        ((m70) y20Var.j.zzb()).m(z1VarV3);
                        if (((Boolean) rVar2.f34169c.a(yl.J9)).booleanValue()) {
                            wp0Var.f14279b.execute(new yo0(1, this, z1VarV3));
                            wp0Var.f14279b.execute(new pa.k0(29, this, z1VarV3));
                        }
                        iz.j(z1VarV3.f34185a, "InterstitialAdLoader.onFailure", th2);
                        ((xl0) this.f10801b).mo39zza();
                        if (!((Boolean) xm.f14593c.o()).booleanValue() || (qs0Var3 = (qs0) this.f10802c) == null) {
                            rs0 rs0Var3 = wp0Var.f14284g;
                            ms0 ms0Var4 = (ms0) this.f10803d;
                            ms0Var4.g(z1VarV3);
                            ms0Var4.b(th2);
                            ms0Var4.a(false);
                            rs0Var3.b(ms0Var4.zzm());
                        } else {
                            qs0Var3.f(z1VarV3);
                            ms0 ms0Var5 = (ms0) this.f10803d;
                            ms0Var5.b(th2);
                            ms0Var5.a(false);
                            qs0Var3.a(ms0Var5);
                            qs0Var3.h();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Y6)).booleanValue()) {
                    z7.z.l("Rewarded ad failed to load", th2);
                }
                cq0 cq0Var = (cq0) this.f10805f;
                b30 b30Var = (b30) cq0Var.f6971e.zzd();
                v7.z1 z1VarV4 = b30Var == null ? s80.v(th2, null) : s80.v(th2, b30Var.zza().f6811l);
                synchronized (cq0Var) {
                    try {
                        if (b30Var != null) {
                            ((m70) b30Var.f6436o.zzb()).m(z1VarV4);
                            cq0Var.f6968b.execute(new yo0(2, this, z1VarV4));
                        } else {
                            cq0Var.f6970d.m(z1VarV4);
                            cq0Var.b((bq0) this.f10804e).b().zza().f6806f.k();
                        }
                        iz.j(z1VarV4.f34185a, "RewardedAdLoader.onFailure", th2);
                        ((xl0) this.f10801b).mo39zza();
                        if (!((Boolean) xm.f14593c.o()).booleanValue() || (qs0Var4 = (qs0) this.f10802c) == null) {
                            rs0 rs0Var4 = cq0Var.f6973g;
                            ms0 ms0Var6 = (ms0) this.f10803d;
                            ms0Var6.g(z1VarV4);
                            ms0Var6.b(th2);
                            ms0Var6.a(false);
                            rs0Var4.b(ms0Var6.zzm());
                        } else {
                            qs0Var4.f(z1VarV4);
                            ms0 ms0Var7 = (ms0) this.f10803d;
                            ms0Var7.b(th2);
                            ms0Var7.a(false);
                            qs0Var4.a(ms0Var7);
                            qs0Var4.h();
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return;
        }
    }

    public ListenableFuture h(final String str, final long j, final int i4) {
        final String strJ;
        ra1 ra1Var = (sa1) this.f10803d;
        a8.l lVar = (a8.l) this.f10801b;
        if (i4 > lVar.f306a) {
            ut0 ut0Var = (ut0) this.f10804e;
            if (ut0Var == null || !lVar.f309d) {
                return r41.f(a8.o.f313c);
            }
            u7.k.C.f33316k.getClass();
            sb sbVar = new sb(2, System.currentTimeMillis(), "", str);
            ji0 ji0Var = ut0Var.f13676a;
            ji0Var.getClass();
            ji0Var.k(new u50(7, (Object) ji0Var, (Object) sbVar, false));
            return r41.f(a8.o.f314d);
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14953da)).booleanValue()) {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            builderClearQuery.appendQueryParameter("pa", Integer.toString(i4));
            String strValueOf = String.valueOf(builderClearQuery.build());
            strJ = a4.a.j(new StringBuilder(strValueOf.length() + 1 + String.valueOf(encodedQuery).length()), strValueOf, "&", encodedQuery);
        } else {
            strJ = str;
        }
        y91 y91Var = new y91() { // from class: com.google.android.gms.internal.ads.tt0
            @Override // com.google.android.gms.internal.ads.y91
            public final ListenableFuture zza(Object obj) {
                a8.o oVar = (a8.o) obj;
                if (oVar != a8.o.f313c) {
                    return r41.f(oVar);
                }
                n8 n8Var = this.f13312a;
                a8.l lVar2 = (a8.l) n8Var.f10801b;
                long j10 = lVar2.f307b;
                int i10 = i4;
                if (i10 != 1) {
                    j10 = (long) (lVar2.f308c * j);
                }
                return n8Var.h(str, j10, i10 + 1);
            }
        };
        if (j == 0) {
            final int i10 = 1;
            return r41.T(((jy) ra1Var).I(new Callable(this) { // from class: com.google.android.gms.internal.ads.st0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ n8 f12921b;

                {
                    this.f12921b = this;
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    switch (i10) {
                        case 0:
                            break;
                    }
                    return this.f12921b.i(strJ);
                }
            }), y91Var, ra1Var);
        }
        final int i11 = 0;
        Callable callable = new Callable(this) { // from class: com.google.android.gms.internal.ads.st0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n8 f12921b;

            {
                this.f12921b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                switch (i11) {
                    case 0:
                        break;
                }
                return this.f12921b.i(strJ);
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        wa1 wa1Var = (wa1) ra1Var;
        wa1Var.getClass();
        db1 db1Var = new db1(callable);
        return r41.T(new ua1(db1Var, wa1Var.f14149c.schedule(db1Var, j, timeUnit)), y91Var, wa1Var);
    }

    public a8.o i(String str) {
        y10 y10Var;
        a8.p pVar = (a8.p) this.f10802c;
        ul ulVar = yl.f15250va;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && (y10Var = (y10) this.f10805f) != null) {
            u7.k kVar = u7.k.C;
            if (kVar.f33309c.F(str) || kVar.f33309c.G(str)) {
                ys1 ys1Var = y10Var.f14702c;
                String strEncodeToString = ys1Var != null ? Base64.encodeToString(ys1Var.b(), 10) : null;
                HashMap map = new HashMap();
                if (strEncodeToString != null) {
                    map.put((String) rVar.f34169c.a(yl.f15267wa), strEncodeToString);
                }
                return pVar.a(str, map);
            }
        }
        return pVar.a(str, null);
    }

    @Override // u7.d
    public void l(View view) {
        ry0 ry0Var = (ry0) this.f10804e;
        tk0 tk0Var = (tk0) ((al0) this.f10805f).f6254e;
        nq0 nq0Var = (nq0) this.f10802c;
        hq0 hq0Var = (hq0) this.f10803d;
        my myVar = (my) this.f10801b;
        rd0 rd0Var = new rd0(new fl0(tk0Var, hq0Var), null, 1);
        zq0 zq0Var = new zq0(nq0Var, hq0Var, (String) null);
        y20 y20Var = (y20) tk0Var.f13270b;
        x20 x20Var = new x20(y20Var.f14722b, y20Var.f14723c, zq0Var, rd0Var);
        vf vfVar = new vf(26, tk0Var, x20Var);
        synchronized (ry0Var) {
            ry0Var.f12567b = vfVar;
        }
        myVar.b(x20Var.T());
    }

    @Override // w8.b
    public void m(int i4) {
        try {
            ((LinkedBlockingQueue) this.f10804e).put(e());
        } catch (InterruptedException unused) {
        }
    }

    @Override // w8.b
    public void onConnected() {
        dx0 dx0Var;
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f10804e;
        HandlerThread handlerThread = (HandlerThread) this.f10805f;
        try {
            dx0Var = (dx0) ((ax0) this.f10801b).m();
        } catch (DeadObjectException | IllegalStateException unused) {
            dx0Var = null;
        }
        if (dx0Var != null) {
            try {
                try {
                    bx0 bx0Var = new bx0((String) this.f10802c, 1, (String) this.f10803d);
                    Parcel parcelG1 = dx0Var.g1();
                    vh.c(parcelG1, bx0Var);
                    Parcel parcelZ1 = dx0Var.z1(parcelG1, 1);
                    cx0 cx0Var = (cx0) vh.b(parcelZ1, cx0.CREATOR);
                    parcelZ1.recycle();
                    if (cx0Var.f7037b == null) {
                        try {
                            byte[] bArr = cx0Var.f7038c;
                            yo1 yo1Var = yo1.f15347a;
                            int i4 = jo1.f9456a;
                            cx0Var.f7037b = ne.G0(bArr, yo1.f15348b);
                            cx0Var.f7038c = null;
                        } catch (qp1 | NullPointerException e10) {
                            throw new IllegalStateException(e10);
                        }
                    }
                    cx0Var.zzb();
                    linkedBlockingQueue.put(cx0Var.f7037b);
                } catch (Throwable unused2) {
                    linkedBlockingQueue.put(e());
                }
            } catch (InterruptedException unused3) {
            } finally {
                zzb();
                handlerThread.quit();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n7
    public int zza() {
        return ((long[]) this.f10802c).length;
    }

    @Override // u7.d
    public void zzb() {
        switch (this.f10800a) {
            case 4:
                break;
            default:
                ax0 ax0Var = (ax0) this.f10801b;
                if (ax0Var != null) {
                    if (ax0Var.q() || ax0Var.r()) {
                        ax0Var.e();
                    }
                }
                break;
        }
    }

    public /* synthetic */ n8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4, boolean z2) {
        this.f10800a = i4;
        this.f10801b = obj2;
        this.f10802c = obj3;
        this.f10803d = obj4;
        this.f10804e = obj5;
        this.f10805f = obj;
    }

    public n8(Context context, f10 f10Var, f10 f10Var2, se0 se0Var) {
        this.f10800a = 2;
        this.f10801b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f10803d = f10Var;
        this.f10802c = f10Var2;
        this.f10805f = null;
        this.f10804e = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        qs0 qs0Var;
        qs0 qs0Var2;
        qs0 qs0Var3;
        qs0 qs0Var4;
        switch (this.f10800a) {
            case 5:
                fj fjVar = (fj) this.f10805f;
                q50 q50Var = (q50) obj;
                synchronized (fjVar) {
                    if (q50Var != null) {
                        try {
                            q50Var.b();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    ((t80) q50Var.f11932g.f13158a.f13881b).f13159b = (rl0) ((zq0) fjVar.f8023c).f15753c;
                    ((vf) this.f10801b).p(q50Var);
                    ((q20) fjVar.f8022b).b().execute(new w50(this, 1));
                    if (((Boolean) xm.f14593c.o()).booleanValue() && (qs0Var = (qs0) this.f10802c) != null) {
                        qs0Var.e(q50Var.f11926a.f10971b);
                        qs0Var.g(q50Var.f11931f.f8581a);
                        ms0 ms0Var = (ms0) this.f10803d;
                        ms0Var.a(true);
                        qs0Var.a(ms0Var);
                        qs0Var.h();
                    } else {
                        rs0 rs0Var = (rs0) fjVar.f8024d;
                        ms0 ms0Var2 = (ms0) this.f10803d;
                        ms0Var2.f(q50Var.f11926a.f10971b);
                        ms0Var2.i(q50Var.f11931f.f8581a);
                        ms0Var2.a(true);
                        rs0Var.b(ms0Var2.zzm());
                    }
                    break;
                }
                return;
            case 6:
                cp0 cp0Var = (cp0) this.f10805f;
                q50 q50Var2 = (q50) obj;
                synchronized (cp0Var) {
                    if (q50Var2 != null) {
                        try {
                            q50Var2.b();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    cp0Var.j = null;
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.I9)).booleanValue()) {
                        ((t80) q50Var2.f11932g.f13158a.f13881b).f13161d = cp0Var.f6957d;
                    }
                    ((xl0) this.f10801b).p(q50Var2);
                    if (((Boolean) xm.f14593c.o()).booleanValue() && (qs0Var2 = (qs0) this.f10802c) != null) {
                        qs0Var2.e(q50Var2.f11926a.f10971b);
                        qs0Var2.g(q50Var2.f11931f.f8581a);
                        ms0 ms0Var3 = (ms0) this.f10803d;
                        ms0Var3.a(true);
                        qs0Var2.a(ms0Var3);
                        qs0Var2.h();
                    } else {
                        rs0 rs0Var2 = cp0Var.f6961h;
                        ms0 ms0Var4 = (ms0) this.f10803d;
                        ms0Var4.f(q50Var2.f11926a.f10971b);
                        ms0Var4.i(q50Var2.f11931f.f8581a);
                        ms0Var4.a(true);
                        rs0Var2.b(ms0Var4.zzm());
                    }
                    break;
                }
                return;
            case 7:
                wp0 wp0Var = (wp0) this.f10805f;
                ea0 ea0Var = (ea0) obj;
                synchronized (wp0Var) {
                    if (ea0Var != null) {
                        try {
                            ea0Var.b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    wp0Var.f14286i = null;
                    ul ulVar = yl.J9;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        vf vfVar = ea0Var.f11932g.f13158a;
                        rl0 rl0Var = wp0Var.f14281d;
                        t80 t80Var = (t80) vfVar.f13881b;
                        t80Var.f13159b = rl0Var;
                        t80Var.f13162e = wp0Var.f14282e;
                    }
                    ((xl0) this.f10801b).p(ea0Var);
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        final int i4 = 1;
                        wp0Var.f14279b.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.vp0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ n8 f13965b;

                            {
                                this.f13965b = this;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                switch (i4) {
                                    case 0:
                                        ((wp0) this.f13965b.f10805f).f14282e.zzg();
                                        break;
                                    default:
                                        ((wp0) this.f13965b.f10805f).f14281d.zzg();
                                        break;
                                }
                            }
                        });
                        final int i10 = 0;
                        wp0Var.f14279b.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.vp0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ n8 f13965b;

                            {
                                this.f13965b = this;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                switch (i10) {
                                    case 0:
                                        ((wp0) this.f13965b.f10805f).f14282e.zzg();
                                        break;
                                    default:
                                        ((wp0) this.f13965b.f10805f).f14281d.zzg();
                                        break;
                                }
                            }
                        });
                    }
                    if (((Boolean) xm.f14593c.o()).booleanValue() && (qs0Var3 = (qs0) this.f10802c) != null) {
                        qs0Var3.e(ea0Var.f11926a.f10971b);
                        qs0Var3.g(ea0Var.f11931f.f8581a);
                        ms0 ms0Var5 = (ms0) this.f10803d;
                        ms0Var5.a(true);
                        qs0Var3.a(ms0Var5);
                        qs0Var3.h();
                    } else {
                        rs0 rs0Var3 = wp0Var.f14284g;
                        ms0 ms0Var6 = (ms0) this.f10803d;
                        ms0Var6.f(ea0Var.f11926a.f10971b);
                        ms0Var6.i(ea0Var.f11931f.f8581a);
                        ms0Var6.a(true);
                        rs0Var3.b(ms0Var6.zzm());
                    }
                    break;
                }
                return;
            default:
                cq0 cq0Var = (cq0) this.f10805f;
                qd0 qd0Var = (qd0) obj;
                synchronized (cq0Var) {
                    if (qd0Var != null) {
                        try {
                            qd0Var.b();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    ((t80) qd0Var.f11932g.f13158a.f13881b).f13162e = cq0Var.f6970d;
                    ((xl0) this.f10801b).p(qd0Var);
                    Executor executor = cq0Var.f6968b;
                    yp0 yp0Var = cq0Var.f6970d;
                    Objects.requireNonNull(yp0Var);
                    executor.execute(new g40(yp0Var, 27));
                    cq0Var.f6970d.f();
                    if (((Boolean) xm.f14593c.o()).booleanValue() && (qs0Var4 = (qs0) this.f10802c) != null) {
                        qs0Var4.e(qd0Var.f11926a.f10971b);
                        qs0Var4.g(qd0Var.f11931f.f8581a);
                        ms0 ms0Var7 = (ms0) this.f10803d;
                        ms0Var7.a(true);
                        qs0Var4.a(ms0Var7);
                        qs0Var4.h();
                    } else {
                        rs0 rs0Var4 = cq0Var.f6973g;
                        ms0 ms0Var8 = (ms0) this.f10803d;
                        ms0Var8.f(qd0Var.f11926a.f10971b);
                        ms0Var8.i(qd0Var.f11931f.f8581a);
                        ms0Var8.a(true);
                        rs0Var4.b(ms0Var8.zzm());
                    }
                    break;
                }
                return;
        }
    }

    public n8(Context context, String str, String str2) {
        this.f10800a = 10;
        this.f10802c = str;
        this.f10803d = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.f10805f = handlerThread;
        handlerThread.start();
        ax0 ax0Var = new ax0(context, handlerThread.getLooper(), this, this, 9200000);
        this.f10801b = ax0Var;
        this.f10804e = new LinkedBlockingQueue();
        ax0Var.c();
    }

    public n8(i8 i8Var, HashMap map, HashMap map2, HashMap map3) {
        this.f10800a = 0;
        this.f10801b = i8Var;
        this.f10804e = map2;
        this.f10805f = map3;
        this.f10803d = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i4 = 0;
        i8Var.f(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i4] = ((Long) it.next()).longValue();
            i4++;
        }
        this.f10802c = jArr;
    }

    public n8(ep epVar) {
        go foVar;
        this.f10800a = 1;
        this.f10802c = new ArrayList();
        this.f10804e = new p7.s();
        this.f10805f = new ArrayList();
        this.f10801b = epVar;
        ho hoVar = null;
        try {
            List listZzf = epVar.zzf();
            if (listZzf != null) {
                for (Object obj : listZzf) {
                    if (obj instanceof IBinder) {
                        IBinder iBinder = (IBinder) obj;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        foVar = iInterfaceQueryLocalInterface instanceof go ? (go) iInterfaceQueryLocalInterface : new fo(iBinder);
                    } else {
                        foVar = null;
                    }
                    if (foVar != null) {
                        ((ArrayList) this.f10802c).add(new ho(foVar));
                    }
                }
            }
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        try {
            List listD = ((ep) this.f10801b).d();
            if (listD != null) {
                for (Object obj2 : listD) {
                    v7.l1 l1VarI4 = obj2 instanceof IBinder ? v7.m2.i4((IBinder) obj2) : null;
                    if (l1VarI4 != null) {
                        ((ArrayList) this.f10805f).add(new ea.r(l1VarI4));
                    }
                }
            }
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
        try {
            go goVarZzh = ((ep) this.f10801b).zzh();
            if (goVarZzh != null) {
                hoVar = new ho(goVarZzh);
            }
        } catch (RemoteException e12) {
            a8.m.d("", e12);
        }
        this.f10803d = hoVar;
        try {
            if (((ep) this.f10801b).a() != null) {
                new dl0(((ep) this.f10801b).a());
            }
        } catch (RemoteException e13) {
            a8.m.d("", e13);
        }
    }

    private final void d() {
    }

    @Override // u7.d
    /* JADX INFO: renamed from: zzc */
    public void mo45zzc() {
    }
}
