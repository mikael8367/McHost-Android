package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class at extends uh implements ms {
    public com.google.ads.mediation.a C;
    public com.google.ads.mediation.unity.p D;
    public final String E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zq0 f6319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dw f6320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e9.a f6321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f6322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c8.n f6323f;

    public at() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    public static final boolean k4(v7.b3 b3Var) {
        if (b3Var.f34029f) {
            return true;
        }
        a8.f fVar = v7.p.f34156g.f34157a;
        return a8.f.t();
    }

    public static final String l4(String str, v7.b3 b3Var) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return b3Var.Q;
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void E(e9.a aVar) {
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void E1(e9.a aVar) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            String canonicalName = c8.a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb2.append(canonicalName);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName2);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Show rewarded ad from adapter.");
        com.google.ads.mediation.unity.p pVar = this.D;
        if (pVar == null) {
            a8.m.c("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        try {
            pVar.b((Context) e9.b.G1(aVar));
        } catch (RuntimeException e10) {
            bp1.q(aVar, e10, "adapter.rewarded.showAd");
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void G2(e9.a aVar, v7.b3 b3Var, String str, String str2, ps psVar) throws RemoteException {
        Object obj = this.f6318a;
        boolean z2 = obj instanceof MediationInterstitialAdapter;
        if (!z2 && !(obj instanceof c8.a)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = c8.a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            a4.a.u(sb2, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb2.append(canonicalName3);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting interstitial ad from adapter.");
        if (!z2) {
            if (obj instanceof c8.a) {
                try {
                    zs zsVar = new zs(this, psVar, 0);
                    Context context = (Context) e9.b.G1(aVar);
                    Bundle bundleI4 = i4(str, b3Var, str2);
                    j4(b3Var);
                    k4(b3Var);
                    l4(str, b3Var);
                    ((c8.a) obj).loadInterstitialAd(new c8.p(context, bundleI4, "", this.E), zsVar);
                    return;
                } catch (Throwable th2) {
                    a8.m.d("", th2);
                    bp1.q(aVar, th2, "adapter.loadInterstitialAd");
                    throw new RemoteException();
                }
            }
            return;
        }
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
            List list = b3Var.f34028e;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = b3Var.f34025b;
            if (j != -1) {
                new Date(j);
            }
            boolean zK4 = k4(b3Var);
            int i4 = b3Var.C;
            boolean z8 = b3Var.N;
            l4(str, b3Var);
            xs xsVar = new xs(hashSet, zK4, i4, z8);
            Bundle bundle = b3Var.I;
            mediationInterstitialAdapter.requestInterstitialAd((Context) e9.b.G1(aVar), new zq0(psVar), i4(str, b3Var, str2), xsVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th3) {
            a8.m.d("", th3);
            bp1.q(aVar, th3, "adapter.requestInterstitialAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final v7.a2 H() {
        Object obj = this.f6318a;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                return ((AbstractAdViewAdapter) obj).getVideoController();
            } catch (Throwable th2) {
                a8.m.d("", th2);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void J() throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof c8.a) {
            com.google.ads.mediation.unity.p pVar = this.D;
            if (pVar == null) {
                a8.m.c("Can not show null mediated rewarded ad.");
                throw new RemoteException();
            }
            try {
                pVar.b((Context) e9.b.G1(this.f6321d));
                return;
            } catch (RuntimeException e10) {
                bp1.q(this.f6321d, e10, "adapter.showVideo");
                throw e10;
            }
        }
        String canonicalName = c8.a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void K1(boolean z2) {
        Object obj = this.f6318a;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                ((AbstractAdViewAdapter) obj).onImmersiveModeUpdated(z2);
                return;
            } catch (Throwable th2) {
                a8.m.d("", th2);
                return;
            }
        }
        String canonicalName = AbstractAdViewAdapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.a(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final qs L() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void N1(e9.a aVar) throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof c8.a) {
            a8.m.a("Show app open ad from adapter.");
            a8.m.c("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        String canonicalName = c8.a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final ss P() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final wt Q() {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            return null;
        }
        p7.r versionInfo = ((c8.a) obj).getVersionInfo();
        return new wt(versionInfo.f29761a, versionInfo.f29762b, versionInfo.f29763c);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final wt Q3() {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            return null;
        }
        p7.r sDKVersionInfo = ((c8.a) obj).getSDKVersionInfo();
        return new wt(sDKVersionInfo.f29761a, sDKVersionInfo.f29762b, sDKVersionInfo.f29763c);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void T0(e9.a aVar, v7.e3 e3Var, v7.b3 b3Var, String str, String str2, ps psVar) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            String canonicalName = c8.a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb2.append(canonicalName);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName2);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting interscroller ad from adapter.");
        try {
            c8.a aVar2 = (c8.a) obj;
            oa0 oa0Var = new oa0(21, this, psVar, aVar2);
            i4(str, b3Var, str2);
            j4(b3Var);
            k4(b3Var);
            l4(str, b3Var);
            int i4 = e3Var.f34069e;
            int i10 = e3Var.f34066b;
            p7.g gVar = new p7.g(i4, i10);
            gVar.f29749h = true;
            gVar.f29750i = i10;
            oa0Var.h(new u8.m(7, aVar2.getClass().getSimpleName().concat(" does not support interscroller ads."), MobileAds.ERROR_DOMAIN, null, 4));
        } catch (Exception e10) {
            a8.m.d("", e10);
            bp1.q(aVar, e10, "adapter.loadInterscrollerAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void T3(e9.a aVar, v7.b3 b3Var, String str, ps psVar) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            String canonicalName = c8.a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb2.append(canonicalName);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName2);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting app open ad from adapter.");
        try {
            zs zsVar = new zs(this, psVar, 2);
            Context context = (Context) e9.b.G1(aVar);
            Bundle bundleI4 = i4(str, b3Var, null);
            j4(b3Var);
            k4(b3Var);
            l4(str, b3Var);
            ((c8.a) obj).loadAppOpenAd(new c8.h(context, bundleI4, "", ""), zsVar);
        } catch (Exception e10) {
            a8.m.d("", e10);
            bp1.q(aVar, e10, "adapter.loadAppOpenAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void V2(e9.a aVar) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a) && !(obj instanceof MediationInterstitialAdapter)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = c8.a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            int length = String.valueOf(canonicalName).length();
            StringBuilder sb2 = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            a4.a.u(sb2, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb2.append(canonicalName3);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        if (obj instanceof MediationInterstitialAdapter) {
            zzh();
            return;
        }
        a8.m.a("Show interstitial ad from adapter.");
        c8.n nVar = this.f6323f;
        if (nVar == null) {
            a8.m.c("Can not show null mediation interstitial ad.");
            throw new RemoteException();
        }
        try {
            ((com.google.ads.mediation.unity.j) nVar).b((Context) e9.b.G1(aVar));
        } catch (RuntimeException e10) {
            bp1.q(aVar, e10, "adapter.interstitial.showAd");
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final boolean a() throws RemoteException {
        Object obj = this.f6318a;
        if ((obj instanceof c8.a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            return this.f6320c != null;
        }
        String canonicalName = c8.a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void a0(e9.a aVar, v7.e3 e3Var, v7.b3 b3Var, String str, String str2, ps psVar) throws RemoteException {
        p7.g gVar;
        Object obj = this.f6318a;
        boolean z2 = obj instanceof MediationBannerAdapter;
        if (!z2 && !(obj instanceof c8.a)) {
            String canonicalName = MediationBannerAdapter.class.getCanonicalName();
            String canonicalName2 = c8.a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            a4.a.u(sb2, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb2.append(canonicalName3);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting banner ad from adapter.");
        boolean z8 = e3Var.J;
        int i4 = e3Var.f34066b;
        int i10 = e3Var.f34069e;
        if (z8) {
            p7.g gVar2 = new p7.g(i10, i4);
            gVar2.f29747f = true;
            gVar2.f29748g = i4;
            gVar = gVar2;
        } else {
            gVar = new p7.g(i10, i4, e3Var.f34065a);
        }
        if (!z2) {
            if (obj instanceof c8.a) {
                try {
                    ys ysVar = new ys(this, psVar, 0);
                    Context context = (Context) e9.b.G1(aVar);
                    Bundle bundleI4 = i4(str, b3Var, str2);
                    j4(b3Var);
                    k4(b3Var);
                    l4(str, b3Var);
                    ((c8.a) obj).loadBannerAd(new c8.k(context, "", bundleI4, gVar, this.E), ysVar);
                    return;
                } catch (Throwable th2) {
                    a8.m.d("", th2);
                    bp1.q(aVar, th2, "adapter.loadBannerAd");
                    throw new RemoteException();
                }
            }
            return;
        }
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
            List list = b3Var.f34028e;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = b3Var.f34025b;
            if (j != -1) {
                new Date(j);
            }
            boolean zK4 = k4(b3Var);
            int i11 = b3Var.C;
            boolean z10 = b3Var.N;
            l4(str, b3Var);
            xs xsVar = new xs(hashSet, zK4, i11, z10);
            Bundle bundle = b3Var.I;
            mediationBannerAdapter.requestBannerAd((Context) e9.b.G1(aVar), new zq0(psVar), i4(str, b3Var, str2), gVar, xsVar, bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th3) {
            a8.m.d("", th3);
            bp1.q(aVar, th3, "adapter.requestBannerAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void e4(e9.a aVar, v7.b3 b3Var, String str, ps psVar) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            String canonicalName = c8.a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb2.append(canonicalName);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName2);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting rewarded ad from adapter.");
        try {
            ys ysVar = new ys(this, psVar, 2);
            Context context = (Context) e9.b.G1(aVar);
            Bundle bundleI4 = i4(str, b3Var, null);
            j4(b3Var);
            k4(b3Var);
            l4(str, b3Var);
            ((c8.a) obj).loadRewardedAd(new c8.u(context, bundleI4, "", ""), ysVar);
        } catch (Exception e10) {
            a8.m.d("", e10);
            bp1.q(aVar, e10, "adapter.loadRewardedAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void f3(e9.a aVar, dw dwVar, List list) throws RemoteException {
        a8.m.f("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void g3() throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof c8.g) {
            try {
                ((c8.g) obj).onResume();
            } catch (Throwable th2) {
                a8.m.d("", th2);
                throw new RemoteException();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) throws RemoteException {
        ps nsVar;
        ps nsVar2;
        ps nsVar3;
        ps nsVar4;
        dw bwVar;
        ps nsVar5;
        dw bwVar2;
        ry0 ry0Var;
        ps nsVar6;
        pq oqVar;
        ps nsVar7;
        ps nsVar8;
        ps nsVar9 = null;
        switch (i4) {
            case 1:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                v7.e3 e3Var = (v7.e3) vh.b(parcel, v7.e3.CREATOR);
                v7.b3 b3Var = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    nsVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar = iInterfaceQueryLocalInterface instanceof ps ? (ps) iInterfaceQueryLocalInterface : new ns(strongBinder);
                }
                vh.f(parcel);
                a0(aVarZ1, e3Var, b3Var, string, null, nsVar);
                parcel2.writeNoException();
                return true;
            case 2:
                e9.a aVarZzf = zzf();
                parcel2.writeNoException();
                vh.e(parcel2, aVarZzf);
                return true;
            case 3:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var2 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    nsVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar2 = iInterfaceQueryLocalInterface2 instanceof ps ? (ps) iInterfaceQueryLocalInterface2 : new ns(strongBinder2);
                }
                vh.f(parcel);
                G2(aVarZ2, b3Var2, string2, null, nsVar2);
                parcel2.writeNoException();
                return true;
            case 4:
                zzh();
                parcel2.writeNoException();
                return true;
            case 5:
                zzi();
                parcel2.writeNoException();
                return true;
            case 6:
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                v7.e3 e3Var2 = (v7.e3) vh.b(parcel, v7.e3.CREATOR);
                v7.b3 b3Var3 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    nsVar3 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar3 = iInterfaceQueryLocalInterface3 instanceof ps ? (ps) iInterfaceQueryLocalInterface3 : new ns(strongBinder3);
                }
                vh.f(parcel);
                a0(aVarZ3, e3Var2, b3Var3, string3, string4, nsVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var4 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    nsVar4 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar4 = iInterfaceQueryLocalInterface4 instanceof ps ? (ps) iInterfaceQueryLocalInterface4 : new ns(strongBinder4);
                }
                vh.f(parcel);
                G2(aVarZ4, b3Var4, string5, string6, nsVar4);
                parcel2.writeNoException();
                return true;
            case 8:
                zzl();
                parcel2.writeNoException();
                return true;
            case 9:
                g3();
                parcel2.writeNoException();
                return true;
            case 10:
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var5 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 == null) {
                    bwVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    bwVar = iInterfaceQueryLocalInterface5 instanceof dw ? (dw) iInterfaceQueryLocalInterface5 : new bw(strongBinder5, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", 0);
                }
                String string7 = parcel.readString();
                vh.f(parcel);
                q1(aVarZ5, b3Var5, bwVar, string7);
                parcel2.writeNoException();
                return true;
            case 11:
                v7.b3 b3Var6 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string8 = parcel.readString();
                vh.f(parcel);
                m4(string8, b3Var6);
                parcel2.writeNoException();
                return true;
            case 12:
                J();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zA = a();
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(zA ? 1 : 0);
                return true;
            case 14:
                e9.a aVarZ6 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var7 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 == null) {
                    nsVar5 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar5 = iInterfaceQueryLocalInterface6 instanceof ps ? (ps) iInterfaceQueryLocalInterface6 : new ns(strongBinder6);
                }
                xn xnVar = (xn) vh.b(parcel, xn.CREATOR);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                vh.f(parcel);
                x1(aVarZ6, b3Var7, string9, string10, nsVar5, xnVar, arrayListCreateStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 16:
                parcel2.writeNoException();
                ClassLoader classLoader3 = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 17:
                Bundle bundle = new Bundle();
                parcel2.writeNoException();
                vh.d(parcel2, bundle);
                return true;
            case 18:
                Bundle bundle2 = new Bundle();
                parcel2.writeNoException();
                vh.d(parcel2, bundle2);
                return true;
            case 19:
                Bundle bundle3 = new Bundle();
                parcel2.writeNoException();
                vh.d(parcel2, bundle3);
                return true;
            case 20:
                v7.b3 b3Var8 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string11 = parcel.readString();
                parcel.readString();
                vh.f(parcel);
                m4(string11, b3Var8);
                parcel2.writeNoException();
                return true;
            case 21:
                e9.a aVarZ7 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                E(aVarZ7);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader4 = vh.f13893a;
                parcel2.writeInt(0);
                return true;
            case 23:
                e9.a aVarZ8 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    bwVar2 = iInterfaceQueryLocalInterface7 instanceof dw ? (dw) iInterfaceQueryLocalInterface7 : new bw(strongBinder7, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", 0);
                } else {
                    bwVar2 = null;
                }
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                vh.f(parcel);
                f3(aVarZ8, bwVar2, arrayListCreateStringArrayList2);
                throw null;
            case 24:
                zq0 zq0Var = this.f6319b;
                ro roVar = (zq0Var == null || (ry0Var = (ry0) zq0Var.f15754d) == null) ? null : (ro) ry0Var.f12567b;
                parcel2.writeNoException();
                vh.e(parcel2, roVar);
                return true;
            case 25:
                boolean zA2 = vh.a(parcel);
                vh.f(parcel);
                K1(zA2);
                parcel2.writeNoException();
                return true;
            case 26:
                v7.a2 a2VarH = H();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarH);
                return true;
            case 27:
                us usVarQ = q();
                parcel2.writeNoException();
                vh.e(parcel2, usVarQ);
                return true;
            case 28:
                e9.a aVarZ9 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var9 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string12 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 == null) {
                    nsVar6 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar6 = iInterfaceQueryLocalInterface8 instanceof ps ? (ps) iInterfaceQueryLocalInterface8 : new ns(strongBinder8);
                }
                vh.f(parcel);
                e4(aVarZ9, b3Var9, string12, nsVar6);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                e9.a aVarZ10 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                E1(aVarZ10);
                parcel2.writeNoException();
                return true;
            case 31:
                e9.a aVarZ11 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 == null) {
                    oqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
                    oqVar = iInterfaceQueryLocalInterface9 instanceof pq ? (pq) iInterfaceQueryLocalInterface9 : new oq(strongBinder9, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback", 0);
                }
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(tq.CREATOR);
                vh.f(parcel);
                p2(aVarZ11, oqVar, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                e9.a aVarZ12 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var10 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string13 = parcel.readString();
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 == null) {
                    nsVar7 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar7 = iInterfaceQueryLocalInterface10 instanceof ps ? (ps) iInterfaceQueryLocalInterface10 : new ns(strongBinder10);
                }
                vh.f(parcel);
                l1(aVarZ12, b3Var10, string13, nsVar7);
                parcel2.writeNoException();
                return true;
            case 33:
                wt wtVarQ = Q();
                parcel2.writeNoException();
                vh.d(parcel2, wtVarQ);
                return true;
            case 34:
                wt wtVarQ3 = Q3();
                parcel2.writeNoException();
                vh.d(parcel2, wtVarQ3);
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                e9.a aVarZ13 = e9.b.z1(parcel.readStrongBinder());
                v7.e3 e3Var3 = (v7.e3) vh.b(parcel, v7.e3.CREATOR);
                v7.b3 b3Var11 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 == null) {
                    nsVar8 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar8 = iInterfaceQueryLocalInterface11 instanceof ps ? (ps) iInterfaceQueryLocalInterface11 : new ns(strongBinder11);
                }
                vh.f(parcel);
                T0(aVarZ13, e3Var3, b3Var11, string14, string15, nsVar8);
                parcel2.writeNoException();
                return true;
            case 36:
                parcel2.writeNoException();
                ClassLoader classLoader5 = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 37:
                e9.a aVarZ14 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                V2(aVarZ14);
                parcel2.writeNoException();
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                e9.a aVarZ15 = e9.b.z1(parcel.readStrongBinder());
                v7.b3 b3Var12 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                String string16 = parcel.readString();
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    nsVar9 = iInterfaceQueryLocalInterface12 instanceof ps ? (ps) iInterfaceQueryLocalInterface12 : new ns(strongBinder12);
                }
                vh.f(parcel);
                T3(aVarZ15, b3Var12, string16, nsVar9);
                parcel2.writeNoException();
                return true;
            case 39:
                e9.a aVarZ16 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                N1(aVarZ16);
                throw null;
        }
    }

    public final Bundle i4(String str, v7.b3 b3Var, String str2) throws RemoteException {
        a8.m.a("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.f6318a instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (b3Var != null) {
                    bundle.putInt("tagForChildDirectedTreatment", b3Var.C);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th2) {
            a8.m.d("", th2);
            throw new RemoteException();
        }
    }

    public final Bundle j4(v7.b3 b3Var) {
        Bundle bundle;
        Bundle bundle2 = b3Var.I;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f6318a.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void l1(e9.a aVar, v7.b3 b3Var, String str, ps psVar) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            String canonicalName = c8.a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb2.append(canonicalName);
            sb2.append(" #009 Class mismatch: ");
            sb2.append(canonicalName2);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting rewarded interstitial ad from adapter.");
        try {
            ys ysVar = new ys(this, psVar, 2);
            Context context = (Context) e9.b.G1(aVar);
            Bundle bundleI4 = i4(str, b3Var, null);
            j4(b3Var);
            k4(b3Var);
            l4(str, b3Var);
            ((c8.a) obj).loadRewardedInterstitialAd(new c8.u(context, bundleI4, "", ""), ysVar);
        } catch (Exception e10) {
            bp1.q(aVar, e10, "adapter.loadRewardedInterstitialAd");
            throw new RemoteException();
        }
    }

    public final void m4(String str, v7.b3 b3Var) throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof c8.a) {
            e4(this.f6321d, b3Var, str, new bt((c8.a) obj, this.f6320c));
            return;
        }
        String canonicalName = c8.a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final boolean o() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.ms
    public final void p2(e9.a aVar, pq pqVar, ArrayList arrayList) throws RemoteException {
        Object obj = this.f6318a;
        if (!(obj instanceof c8.a)) {
            throw new RemoteException();
        }
        try {
            wy0 wy0Var = new wy0(11, this, pqVar);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                tq tqVar = (tq) obj2;
                String str = tqVar.f13299a;
                int iHashCode = str.hashCode();
                p7.a aVar2 = null;
                p7.a aVar3 = p7.a.APP_OPEN_AD;
                switch (iHashCode) {
                    case -1396342996:
                        if (str.equals("banner")) {
                            aVar2 = p7.a.BANNER;
                        }
                        break;
                    case -1052618729:
                        if (str.equals("native")) {
                            aVar2 = p7.a.NATIVE;
                        }
                        break;
                    case -239580146:
                        if (str.equals("rewarded")) {
                            aVar2 = p7.a.REWARDED;
                        }
                        break;
                    case 604727084:
                        if (str.equals("interstitial")) {
                            aVar2 = p7.a.INTERSTITIAL;
                        }
                        break;
                    case 1167692200:
                        if (str.equals("app_open")) {
                            aVar2 = aVar3;
                        }
                        break;
                    case 1778294298:
                        if (str.equals("app_open_ad")) {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Id)).booleanValue()) {
                                aVar2 = aVar3;
                            }
                        }
                        break;
                    case 1911491517:
                        if (str.equals("rewarded_interstitial")) {
                            aVar2 = p7.a.REWARDED_INTERSTITIAL;
                        }
                        break;
                }
                if (aVar2 != null) {
                    arrayList2.add(new c8.m(aVar2, tqVar.f13300b));
                }
            }
            ((c8.a) obj).initialize((Context) e9.b.G1(aVar), wy0Var, arrayList2);
        } catch (Throwable th2) {
            bp1.q(aVar, th2, "adapter.initialize");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final us q() {
        com.google.ads.mediation.a aVar;
        com.google.ads.mediation.a aVar2;
        Object obj = this.f6318a;
        if (!(obj instanceof MediationNativeAdapter)) {
            if (!(obj instanceof c8.a) || (aVar = this.C) == null) {
                return null;
            }
            return new dt(aVar);
        }
        zq0 zq0Var = this.f6319b;
        if (zq0Var == null || (aVar2 = (com.google.ads.mediation.a) zq0Var.f15753c) == null) {
            return null;
        }
        return new dt(aVar2);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void q1(e9.a aVar, v7.b3 b3Var, dw dwVar, String str) throws RemoteException {
        Object obj = this.f6318a;
        if ((obj instanceof c8.a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.f6321d = aVar;
            this.f6320c = dwVar;
            dwVar.K(new e9.b(obj));
            return;
        }
        String canonicalName = c8.a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void w1(String str, v7.b3 b3Var) throws RemoteException {
        m4(str, b3Var);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void x1(e9.a aVar, v7.b3 b3Var, String str, String str2, ps psVar, xn xnVar, ArrayList arrayList) throws RemoteException {
        String str3 = this.E;
        Object obj = this.f6318a;
        boolean z2 = obj instanceof MediationNativeAdapter;
        if (!z2 && !(obj instanceof c8.a)) {
            String canonicalName = MediationNativeAdapter.class.getCanonicalName();
            String canonicalName2 = c8.a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            a4.a.u(sb2, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb2.append(canonicalName3);
            a8.m.f(sb2.toString());
            throw new RemoteException();
        }
        a8.m.a("Requesting native ad from adapter.");
        if (z2) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list = b3Var.f34028e;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j = b3Var.f34025b;
                if (j != -1) {
                    new Date(j);
                }
                boolean zK4 = k4(b3Var);
                int i4 = b3Var.C;
                boolean z8 = b3Var.N;
                l4(str, b3Var);
                ct ctVar = new ct(hashSet, zK4, i4, xnVar, arrayList, z8);
                Bundle bundle = b3Var.I;
                Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
                this.f6319b = new zq0(psVar);
                mediationNativeAdapter.requestNativeAd((Context) e9.b.G1(aVar), this.f6319b, i4(str, b3Var, str2), ctVar, bundle2);
                return;
            } catch (Throwable th2) {
                a8.m.d("", th2);
                bp1.q(aVar, th2, "adapter.requestNativeAd");
                throw new RemoteException();
            }
        }
        if (obj instanceof c8.a) {
            try {
                zs zsVar = new zs(this, psVar, 1);
                Context context = (Context) e9.b.G1(aVar);
                Bundle bundleI4 = i4(str, b3Var, str2);
                j4(b3Var);
                k4(b3Var);
                l4(str, b3Var);
                ((c8.a) obj).loadNativeAdMapper(new c8.r(context, bundleI4, "", str3), zsVar);
            } catch (Throwable th3) {
                a8.m.d("", th3);
                bp1.q(aVar, th3, "adapter.loadNativeAdMapper");
                String message = th3.getMessage();
                if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                    throw new RemoteException();
                }
                try {
                    ys ysVar = new ys(this, psVar, 1);
                    Context context2 = (Context) e9.b.G1(aVar);
                    Bundle bundleI5 = i4(str, b3Var, str2);
                    j4(b3Var);
                    k4(b3Var);
                    l4(str, b3Var);
                    ((c8.a) obj).loadNativeAd(new c8.r(context2, bundleI5, "", str3), ysVar);
                } catch (Throwable th4) {
                    a8.m.d("", th4);
                    bp1.q(aVar, th4, "adapter.loadNativeAd");
                    throw new RemoteException();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final rs zzO() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final e9.a zzf() throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new e9.b(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th2) {
                a8.m.d("", th2);
                throw new RemoteException();
            }
        }
        if (obj instanceof c8.a) {
            return new e9.b(this.f6322e);
        }
        String canonicalName = MediationBannerAdapter.class.getCanonicalName();
        String canonicalName2 = c8.a.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb2 = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        a4.a.u(sb2, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
        sb2.append(canonicalName3);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void zzh() throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof MediationInterstitialAdapter) {
            a8.m.a("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
                return;
            } catch (Throwable th2) {
                a8.m.d("", th2);
                throw new RemoteException();
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb2.append(canonicalName);
        sb2.append(" #009 Class mismatch: ");
        sb2.append(canonicalName2);
        a8.m.f(sb2.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void zzi() throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof c8.g) {
            try {
                ((c8.g) obj).onDestroy();
            } catch (Throwable th2) {
                a8.m.d("", th2);
                throw new RemoteException();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void zzl() throws RemoteException {
        Object obj = this.f6318a;
        if (obj instanceof c8.g) {
            try {
                ((c8.g) obj).onPause();
            } catch (Throwable th2) {
                a8.m.d("", th2);
                throw new RemoteException();
            }
        }
    }

    public at(c8.a aVar) {
        this();
        this.E = "";
        this.f6318a = aVar;
    }

    public at(c8.g gVar) {
        this();
        this.E = "";
        this.f6318a = gVar;
    }
}
