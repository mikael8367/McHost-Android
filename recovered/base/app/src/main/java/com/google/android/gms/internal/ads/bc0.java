package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.common.util.concurrent.ListenableFuture;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bc0 implements q10, ja1, ri0, ja0, as0, ah1, ef0, cz1, nc0, com.google.android.gms.internal.p000firebaseauthapi.n9, com.google.android.gms.internal.p000firebaseauthapi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6536c;

    public /* synthetic */ bc0(int i4) {
        this.f6534a = i4;
    }

    public static final du1 r(du1 du1Var, List list) {
        HashMap map = new HashMap(du1Var.f7401a);
        HashSet hashSet = new HashSet(list);
        for (String str : du1Var.f7401a.keySet()) {
            if (!hashSet.contains(str)) {
                map.remove(str);
            }
        }
        return new du1(map);
    }

    @Override // com.google.android.gms.internal.ads.ah1, com.google.android.gms.internal.p000firebaseauthapi.n9
    public byte[] a(int i4, byte[] bArr) {
        switch (this.f6534a) {
            case 18:
                return bArr.length <= 64 ? ((bh1) this.f6535b).a(i4, bArr) : ((ch1) this.f6536c).a(i4, bArr);
            default:
                return bArr.length <= 64 ? ((com.google.android.gms.internal.p000firebaseauthapi.o9) this.f6535b).a(i4, bArr) : ((ch1) this.f6536c).a(i4, bArr);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void b(Status status) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).b(status);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending failure result.", e10, new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void c(com.google.android.gms.internal.p000firebaseauthapi.q0 q0Var) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).c(q0Var);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending get recaptcha config response.", e10, new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void d(com.google.android.gms.internal.p000firebaseauthapi.p0 p0Var) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).d(p0Var);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending token result.", e10, new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.ef0
    public /* synthetic */ void e(Object obj, fx1 fx1Var) {
        gw1 gw1Var = (gw1) obj;
        gw1Var.n((dw1) this.f6536c, new bc0(fx1Var, ((jw1) this.f6535b).f9521e));
    }

    public com.google.android.gms.internal.p000firebaseauthapi.j4 f() throws GeneralSecurityException {
        Integer num = (Integer) this.f6535b;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (((com.google.android.gms.internal.p000firebaseauthapi.e3) this.f6536c) != null) {
            return new com.google.android.gms.internal.p000firebaseauthapi.j4(num.intValue(), (com.google.android.gms.internal.p000firebaseauthapi.e3) this.f6536c);
        }
        throw new GeneralSecurityException("Variant is not set");
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f6534a) {
            case 1:
                return;
            case 3:
                ov ovVar = (ov) this.f6536c;
                if (ovVar != null) {
                    try {
                        v7.z1 z1VarK = s80.k(th2);
                        z7.m mVar = new z7.m(tt.n(th2.getMessage()) ? z1VarK.f34186b : th2.getMessage(), z1VarK.f34185a);
                        Parcel parcelG1 = ovVar.g1();
                        vh.c(parcelG1, mVar);
                        ovVar.G1(parcelG1, 2);
                        return;
                    } catch (RemoteException e10) {
                        z7.z.l("Service can't call client", e10);
                        return;
                    }
                }
                return;
            case 6:
                ib ibVar = (ib) this.f6536c;
                synchronized (ibVar) {
                    try {
                        ck0 ck0Var = (ck0) ibVar.j;
                        hq0 hq0Var = (hq0) this.f6535b;
                        ck0Var.c(hq0Var);
                        hq0 hq0VarA = ((ck0) ibVar.j).a();
                        if (hq0Var.f8769v0) {
                            while (hq0VarA != null) {
                                ibVar.d(hq0VarA);
                                hq0VarA = ((ck0) ibVar.j).a();
                            }
                        } else if (hq0VarA != null) {
                            ibVar.d(hq0VarA);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 10:
                ((es0) ((fj) this.f6536c).f8026f).f7712c.v1(new u50(11, this.f6535b, (Object) th2, false));
                return;
            default:
                ms0 ms0Var = (ms0) this.f6536c;
                ms0Var.b(th2);
                ms0Var.a(false);
                ((qs0) this.f6535b).a(ms0Var);
                return;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void h(com.google.android.gms.internal.p000firebaseauthapi.f fVar) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).h(fVar);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending failure result for mfa", e10, new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) throws ia0 {
        try {
            ar0 ar0Var = (ar0) ((yi0) this.f6535b).f14877b;
            ar0Var.b(z2);
            try {
                ar0Var.f6316a.J();
            } catch (Throwable th2) {
                throw new uq0(th2);
            }
        } catch (uq0 e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Cannot show rewarded video.", e10);
            throw new ia0(e10.getCause());
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void j(Status status, za.o oVar) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).j(status, oVar);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending failure result.", e10, new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void k(af.y2 y2Var) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).k(y2Var);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending failure result with credential", e10, new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void l(com.google.android.gms.internal.p000firebaseauthapi.p0 p0Var, com.google.android.gms.internal.p000firebaseauthapi.m0 m0Var) {
        try {
            ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).l(p0Var, m0Var);
        } catch (RemoteException e10) {
            ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending get token and account info user response", e10, new Object[0]);
        }
    }

    public void m(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
        }
        this.f6535b = Integer.valueOf(i4);
    }

    public void n(vr0 vr0Var) {
        sf sfVar = new sf((bi0) this.f6535b, 5);
        jy jyVar = (jy) ((ra1) this.f6536c);
        ListenableFuture listenableFutureI = jyVar.I(sfVar);
        listenableFutureI.a(new ka1(0, listenableFutureI, new ry0(23, this, vr0Var)), jyVar);
    }

    public /* synthetic */ void o(du1 du1Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.f6535b).entrySet()) {
            if (entry.getKey() != null) {
                throw new ClassCastException();
            }
            List list = (List) entry.getValue();
            if (!r(du1Var, list).equals(r((du1) this.f6536c, list))) {
                throw null;
            }
        }
        this.f6536c = du1Var;
    }

    @Override // com.google.android.gms.internal.ads.q10
    public /* synthetic */ void q(String str, int i4, String str2, boolean z2) {
        cc0 cc0Var = (cc0) this.f6535b;
        Map map = (Map) this.f6536c;
        HashMap map2 = new HashMap();
        map2.put("messageType", "validatorHtmlLoaded");
        map2.put("id", (String) map.get("id"));
        cc0Var.f6850b.d(map2);
    }

    public void s(hq0 hq0Var) {
        v("aai", hq0Var.f8770w);
        v("request_id", hq0Var.f8753n0);
        v("ad_format", hq0.a(hq0Var.f8731b));
    }

    public boolean t(int i4) {
        return ((fx1) this.f6535b).f8123a.get(i4);
    }

    public void v(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ((ConcurrentHashMap) this.f6535b).put(str, str2);
    }

    public void w() {
        ((se0) this.f6536c).f12809b.execute(new re0(this, 1));
    }

    public a8.o x() {
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.mg)).booleanValue();
        a8.o oVar = a8.o.f311a;
        if (!zBooleanValue) {
            w();
            return oVar;
        }
        se0 se0Var = (se0) this.f6536c;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f6535b;
        xe0 xe0Var = se0Var.f12808a;
        xe0Var.getClass();
        if (concurrentHashMap.isEmpty()) {
            int i4 = z7.z.f37050b;
            a8.m.a("Empty paramMap.");
            return oVar;
        }
        String strA = xe0Var.f14553f.a(concurrentHashMap);
        z7.z.k(strA);
        return xe0Var.f14551d.a(strA, null);
    }

    public void y() {
        ((se0) this.f6536c).f12809b.execute(new re0(this, 0));
    }

    @Override // com.google.android.gms.internal.ads.cz1
    public int zza(Object obj) {
        uy1 uy1Var = (uy1) obj;
        HashMap map = dz1.f7480a;
        Context context = (Context) this.f6535b;
        jy1 jy1Var = (jy1) this.f6536c;
        String str = uy1Var.f13712b;
        return ((str.equals(jy1Var.f9560o) || str.equals(dz1.d(jy1Var))) && uy1Var.f(context, jy1Var, false) && uy1Var.g(jy1Var)) ? 1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        return (hq0) this.f6536c;
    }

    public /* synthetic */ bc0(int i4, Object obj, Object obj2) {
        this.f6534a = i4;
        this.f6535b = obj;
        this.f6536c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        switch (this.f6534a) {
            case 1:
                ((u00) obj).t0((String) this.f6535b, (tp) this.f6536c);
                return;
            case 3:
                ov ovVar = (ov) this.f6536c;
                String str = (String) obj;
                if (ovVar != null) {
                    try {
                        iv ivVar = (iv) this.f6535b;
                        Parcel parcelG1 = ovVar.g1();
                        parcelG1.writeString(str);
                        vh.c(parcelG1, ivVar);
                        ovVar.G1(parcelG1, 1);
                        return;
                    } catch (RemoteException e10) {
                        z7.z.l("Service can't call client", e10);
                        return;
                    }
                }
                return;
            case 6:
                ib ibVar = (ib) this.f6536c;
                kk0 kk0Var = (kk0) obj;
                synchronized (ibVar) {
                    try {
                        ((ck0) ibVar.j).b(kk0Var, (hq0) this.f6535b);
                        hq0 hq0VarA = ((ck0) ibVar.j).a();
                        if (hq0VarA != null) {
                            ibVar.d(hq0VarA);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 10:
                ((es0) ((fj) this.f6536c).f8026f).f7712c.v1(new fl0((bs0) this.f6535b, 5));
                return;
            default:
                return;
        }
    }

    public /* synthetic */ bc0(int i4, Object obj, Object obj2, boolean z2) {
        this.f6534a = i4;
        this.f6535b = obj2;
        this.f6536c = obj;
    }

    public bc0(ju0 ju0Var) {
        this.f6534a = 14;
        this.f6536c = ju0Var;
    }

    public bc0(WebView webView, tv0 tv0Var) {
        this.f6534a = 13;
        if (webView == null) {
            throw new IllegalArgumentException("WebView is null");
        }
        this.f6535b = webView;
        this.f6536c = tv0Var;
    }

    @Override // com.google.android.gms.internal.ads.ri0
    public Object zza() {
        a8.a aVar = (a8.a) this.f6535b;
        int i4 = aVar.f275b;
        int i10 = aVar.f276c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 1 + String.valueOf(i10).length());
        sb2.append(i4);
        sb2.append(".");
        sb2.append(i10);
        String string = sb2.toString();
        String str = "Google";
        if (!TextUtils.isEmpty("Google")) {
            if (!TextUtils.isEmpty(string)) {
                return new av0(new cm(str, string, false), (WebView) this.f6536c);
            }
            throw new IllegalArgumentException("Version is null or empty");
        }
        throw new IllegalArgumentException("Name is null or empty");
    }

    public bc0(kd0 kd0Var, String str, tp tpVar) {
        this.f6534a = 1;
        this.f6535b = str;
        this.f6536c = tpVar;
        Objects.requireNonNull(kd0Var);
    }

    public bc0(se0 se0Var) {
        this.f6534a = 2;
        this.f6536c = se0Var;
        this.f6535b = new ConcurrentHashMap();
    }

    public bc0(wh0 wh0Var, ov ovVar, iv ivVar) {
        this.f6534a = 3;
        this.f6536c = ovVar;
        this.f6535b = ivVar;
    }

    public bc0(pk0 pk0Var, yi0 yi0Var, hq0 hq0Var) {
        this.f6534a = 7;
        this.f6535b = yi0Var;
        this.f6536c = hq0Var;
    }

    public /* synthetic */ bc0(wu1 wu1Var) {
        this.f6534a = 19;
        this.f6535b = new HashMap();
        this.f6536c = du1.f7400b;
    }

    public bc0(fx1 fx1Var, SparseArray sparseArray) {
        this.f6534a = 20;
        this.f6535b = fx1Var;
        SparseBooleanArray sparseBooleanArray = fx1Var.f8123a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i4 = 0; i4 < sparseBooleanArray.size(); i4++) {
            iz.U(i4, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i4);
            fw1 fw1Var = (fw1) sparseArray.get(iKeyAt);
            fw1Var.getClass();
            sparseArray2.append(iKeyAt, fw1Var);
        }
        this.f6536c = sparseArray2;
    }

    @Override // com.google.android.gms.internal.ads.nc0, com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public /* synthetic */ void mo33zza(Object obj) {
        ((zz1) obj).d(0, (vz1) ((u50) this.f6535b).f13491b, (sz1) this.f6536c);
    }

    @Override // com.google.android.gms.internal.ads.as0, com.google.android.gms.internal.p000firebaseauthapi.q
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo32zza() {
        switch (this.f6534a) {
            case 8:
                al0 al0Var = (al0) this.f6535b;
                em emVar = (em) this.f6536c;
                fm fmVar = (fm) al0Var.f6253d;
                Parcel parcelG1 = fmVar.g1();
                vh.e(parcelG1, emVar);
                fmVar.G1(parcelG1, 1);
                return;
            case 13:
                tv0 tv0Var = (tv0) this.f6536c;
                try {
                    if (!z7.e0.l("WEB_MESSAGE_LISTENER")) {
                        tv0Var.zze();
                        return;
                    }
                    try {
                        mo34zzb();
                        ps0 ps0Var = new ps0(this, 1);
                        WebView webView = (WebView) this.f6535b;
                        String strZzg = tv0Var.zzg();
                        HashSet hashSet = new HashSet(Arrays.asList("*"));
                        if (q5.n.f30346f.b()) {
                            n6.d dVarA = p5.d.a(webView);
                            ((WebViewProviderBoundaryInterface) dVarA.f28400a).addWebMessageListener(strZzg, (String[]) hashSet.toArray(new String[0]), new li.a(new q5.j(ps0Var, 0)));
                            return;
                        }
                        throw q5.n.a();
                    } catch (Exception e10) {
                        bp1.r("Error adding WebView listener", e10);
                        tv0Var.zze();
                        return;
                    }
                } catch (NoClassDefFoundError unused) {
                    tv0Var.zze();
                    return;
                }
            default:
                try {
                    ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).mo32zza();
                    return;
                } catch (RemoteException e11) {
                    ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending password reset response.", e11, new Object[0]);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    /* JADX INFO: renamed from: zzb, reason: collision with other method in class */
    public void mo34zzb() {
        switch (this.f6534a) {
            case 13:
                WebView webView = (WebView) this.f6535b;
                String strZzg = ((tv0) this.f6536c).zzg();
                int i4 = p5.d.f29634a;
                if (q5.n.f30346f.b()) {
                    ((WebViewProviderBoundaryInterface) p5.d.a(webView).f28400a).removeWebMessageListener(strZzg);
                    return;
                }
                throw q5.n.a();
            default:
                try {
                    ((com.google.android.gms.internal.p000firebaseauthapi.q) this.f6535b).mo34zzb();
                    return;
                } catch (RemoteException e10) {
                    ((com.google.android.gms.common.api.internal.j0) this.f6536c).h("RemoteException when sending email verification response.", e10, new Object[0]);
                    return;
                }
        }
    }

    public bc0() {
        this.f6534a = 16;
        bc0 bc0Var = hf1.L;
        this.f6535b = new ju0((ju0) bc0Var.f6535b);
        this.f6536c = Arrays.copyOf((long[]) bc0Var.f6536c, 10);
    }

    public bc0(com.google.android.gms.internal.p000firebaseauthapi.q qVar, com.google.android.gms.common.api.internal.j0 j0Var) {
        this.f6534a = 27;
        w8.z.h(qVar);
        this.f6535b = qVar;
        w8.z.h(j0Var);
        this.f6536c = j0Var;
    }

    private final void p(Throwable th2) {
    }

    private final void u(Object obj) {
    }
}
