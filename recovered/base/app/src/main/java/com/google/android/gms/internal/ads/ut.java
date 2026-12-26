package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ut extends uh implements qt {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f13671e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RtbAdapter f13672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c8.n f13673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.ads.mediation.unity.p f13674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13675d;

    public ut(RtbAdapter rtbAdapter) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        this.f13675d = "";
        this.f13672a = rtbAdapter;
    }

    public static final Bundle j4(String str) throws RemoteException {
        a8.m.f("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e10) {
            a8.m.d("", e10);
            throw new RemoteException();
        }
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (((java.lang.Boolean) v7.r.f34166e.f34169c.a(com.google.android.gms.internal.ads.yl.Id)).booleanValue() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r5.equals("app_open") != false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.qt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C2(e9.a r4, java.lang.String r5, android.os.Bundle r6, android.os.Bundle r7, v7.e3 r8, com.google.android.gms.internal.ads.st r9) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ut.C2(e9.a, java.lang.String, android.os.Bundle, android.os.Bundle, v7.e3, com.google.android.gms.internal.ads.st):void");
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void F1(String str, String str2, v7.b3 b3Var, e9.a aVar, ht htVar, ps psVar, v7.e3 e3Var) throws RemoteException {
        try {
            zu zuVar = new zu(this, htVar, psVar);
            RtbAdapter rtbAdapter = this.f13672a;
            Context context = (Context) e9.b.G1(aVar);
            Bundle bundleJ4 = j4(str2);
            i4(b3Var);
            k4(b3Var);
            l4(str2, b3Var);
            rtbAdapter.loadRtbBannerAd(new c8.k(context, str, bundleJ4, new p7.g(e3Var.f34069e, e3Var.f34066b, e3Var.f34065a), this.f13675d), zuVar);
        } catch (Throwable th2) {
            a8.m.d("Adapter failed to render banner ad.", th2);
            bp1.q(aVar, th2, "adapter.loadRtbBannerAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void K2(String str) {
        this.f13675d = str;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final boolean O(e9.a aVar) {
        com.google.ads.mediation.unity.p pVar = this.f13674c;
        if (pVar == null) {
            return false;
        }
        try {
            pVar.b((Context) e9.b.G1(aVar));
            return true;
        } catch (Throwable th2) {
            a8.m.d("", th2);
            bp1.q(aVar, th2, "adapter.showRtbRewardedAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final boolean R(e9.a aVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void d2(String str, String str2, v7.b3 b3Var, e9.b bVar, ak0 ak0Var, ps psVar) throws RemoteException {
        f2(str, str2, b3Var, bVar, ak0Var, psVar, null);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void f2(String str, String str2, v7.b3 b3Var, e9.a aVar, mt mtVar, ps psVar, xn xnVar) throws RemoteException {
        RtbAdapter rtbAdapter = this.f13672a;
        try {
            vf vfVar = new vf(this, mtVar, psVar);
            Context context = (Context) e9.b.G1(aVar);
            Bundle bundleJ4 = j4(str2);
            i4(b3Var);
            k4(b3Var);
            l4(str2, b3Var);
            rtbAdapter.loadRtbNativeAdMapper(new c8.r(context, bundleJ4, str, this.f13675d), vfVar);
        } catch (Throwable th2) {
            a8.m.d("Adapter failed to render native ad.", th2);
            bp1.q(aVar, th2, "adapter.loadRtbNativeAdMapper");
            String message = th2.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                throw new RemoteException();
            }
            try {
                oa0 oa0Var = new oa0(22, this, mtVar, psVar);
                Context context2 = (Context) e9.b.G1(aVar);
                Bundle bundleJ5 = j4(str2);
                i4(b3Var);
                k4(b3Var);
                l4(str2, b3Var);
                rtbAdapter.loadRtbNativeAd(new c8.r(context2, bundleJ5, str, this.f13675d), oa0Var);
            } catch (Throwable th3) {
                a8.m.d("Adapter failed to render native ad.", th3);
                bp1.q(aVar, th3, "adapter.loadRtbNativeAd");
                throw new RemoteException();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) throws RemoteException {
        ht gtVar;
        ot ntVar;
        mt ltVar;
        ot ntVar2;
        ht gtVar2;
        mt ltVar2;
        ft etVar;
        if (i4 == 1) {
            st rtVar = null;
            e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) vh.b(parcel, creator);
            Bundle bundle2 = (Bundle) vh.b(parcel, creator);
            v7.e3 e3Var = (v7.e3) vh.b(parcel, v7.e3.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                rtVar = iInterfaceQueryLocalInterface instanceof st ? (st) iInterfaceQueryLocalInterface : new rt(strongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback", 0);
            }
            vh.f(parcel);
            C2(aVarZ1, string, bundle, bundle2, e3Var, rtVar);
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 2) {
            wt wtVarZzf = zzf();
            parcel2.writeNoException();
            vh.d(parcel2, wtVarZzf);
            return true;
        }
        if (i4 == 3) {
            wt wtVarZzg = zzg();
            parcel2.writeNoException();
            vh.d(parcel2, wtVarZzg);
            return true;
        }
        if (i4 == 5) {
            v7.a2 a2VarZzh = zzh();
            parcel2.writeNoException();
            vh.e(parcel2, a2VarZzh);
            return true;
        }
        if (i4 == 10) {
            e9.b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 11) {
            parcel.createStringArray();
            vh.f(parcel);
            parcel2.writeNoException();
            return true;
        }
        switch (i4) {
            case 13:
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                v7.b3 b3Var = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    gtVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    gtVar = iInterfaceQueryLocalInterface2 instanceof ht ? (ht) iInterfaceQueryLocalInterface2 : new gt(strongBinder2);
                }
                ps psVarI4 = os.i4(parcel.readStrongBinder());
                v7.e3 e3Var2 = (v7.e3) vh.b(parcel, v7.e3.CREATOR);
                vh.f(parcel);
                F1(string2, string3, b3Var, aVarZ2, gtVar, psVarI4, e3Var2);
                parcel2.writeNoException();
                return true;
            case 14:
                kt jtVar = null;
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                v7.b3 b3Var2 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                    jtVar = iInterfaceQueryLocalInterface3 instanceof kt ? (kt) iInterfaceQueryLocalInterface3 : new jt(strongBinder3, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback", 0);
                }
                ps psVarI5 = os.i4(parcel.readStrongBinder());
                vh.f(parcel);
                o2(string4, string5, b3Var2, aVarZ3, jtVar, psVarI5);
                parcel2.writeNoException();
                return true;
            case 15:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                boolean zP0 = p0(aVarZ4);
                parcel2.writeNoException();
                parcel2.writeInt(zP0 ? 1 : 0);
                return true;
            case 16:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                v7.b3 b3Var3 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    ntVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                    ntVar = iInterfaceQueryLocalInterface4 instanceof ot ? (ot) iInterfaceQueryLocalInterface4 : new nt(strongBinder4);
                }
                ps psVarI6 = os.i4(parcel.readStrongBinder());
                vh.f(parcel);
                t3(string6, string7, b3Var3, aVarZ5, ntVar, psVarI6);
                parcel2.writeNoException();
                return true;
            case 17:
                e9.a aVarZ6 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                boolean zO = O(aVarZ6);
                parcel2.writeNoException();
                parcel2.writeInt(zO ? 1 : 0);
                return true;
            case 18:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                v7.b3 b3Var4 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ7 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 == null) {
                    ltVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                    ltVar = iInterfaceQueryLocalInterface5 instanceof mt ? (mt) iInterfaceQueryLocalInterface5 : new lt(strongBinder5);
                }
                ps psVarI7 = os.i4(parcel.readStrongBinder());
                vh.f(parcel);
                f2(string8, string9, b3Var4, aVarZ7, ltVar, psVarI7, null);
                parcel2.writeNoException();
                return true;
            case 19:
                String string10 = parcel.readString();
                vh.f(parcel);
                this.f13675d = string10;
                parcel2.writeNoException();
                return true;
            case 20:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                v7.b3 b3Var5 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ8 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 == null) {
                    ntVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                    ntVar2 = iInterfaceQueryLocalInterface6 instanceof ot ? (ot) iInterfaceQueryLocalInterface6 : new nt(strongBinder6);
                }
                ps psVarI8 = os.i4(parcel.readStrongBinder());
                vh.f(parcel);
                i1(string11, string12, b3Var5, aVarZ8, ntVar2, psVarI8);
                parcel2.writeNoException();
                return true;
            case 21:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                v7.b3 b3Var6 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ9 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 == null) {
                    gtVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    gtVar2 = iInterfaceQueryLocalInterface7 instanceof ht ? (ht) iInterfaceQueryLocalInterface7 : new gt(strongBinder7);
                }
                ps psVarI9 = os.i4(parcel.readStrongBinder());
                v7.e3 e3Var3 = (v7.e3) vh.b(parcel, v7.e3.CREATOR);
                vh.f(parcel);
                j1(string13, string14, b3Var6, aVarZ9, gtVar2, psVarI9, e3Var3);
                parcel2.writeNoException();
                return true;
            case 22:
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                v7.b3 b3Var7 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ10 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 == null) {
                    ltVar2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                    ltVar2 = iInterfaceQueryLocalInterface8 instanceof mt ? (mt) iInterfaceQueryLocalInterface8 : new lt(strongBinder8);
                }
                ps psVarI10 = os.i4(parcel.readStrongBinder());
                xn xnVar = (xn) vh.b(parcel, xn.CREATOR);
                vh.f(parcel);
                f2(string15, string16, b3Var7, aVarZ10, ltVar2, psVarI10, xnVar);
                parcel2.writeNoException();
                return true;
            case 23:
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                v7.b3 b3Var8 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                e9.a aVarZ11 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 == null) {
                    etVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                    etVar = iInterfaceQueryLocalInterface9 instanceof ft ? (ft) iInterfaceQueryLocalInterface9 : new et(strongBinder9, "com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback", 0);
                }
                ps psVarI11 = os.i4(parcel.readStrongBinder());
                vh.f(parcel);
                s3(string17, string18, b3Var8, aVarZ11, etVar, psVarI11);
                parcel2.writeNoException();
                return true;
            case 24:
                e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void i1(String str, String str2, v7.b3 b3Var, e9.a aVar, ot otVar, ps psVar) throws RemoteException {
        try {
            try {
                zq0 zq0Var = new zq0(11, this, otVar, psVar, false);
                RtbAdapter rtbAdapter = this.f13672a;
                Context context = (Context) e9.b.G1(aVar);
                Bundle bundleJ4 = j4(str2);
                i4(b3Var);
                k4(b3Var);
                l4(str2, b3Var);
                rtbAdapter.loadRtbRewardedInterstitialAd(new c8.u(context, bundleJ4, str, this.f13675d), zq0Var);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                a8.m.d("Adapter failed to render rewarded interstitial ad.", th3);
                bp1.q(aVar, th3, "adapter.loadRtbRewardedInterstitialAd");
                throw new RemoteException();
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final Bundle i4(v7.b3 b3Var) {
        Bundle bundle;
        Bundle bundle2 = b3Var.I;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f13672a.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void j1(String str, String str2, v7.b3 b3Var, e9.a aVar, ht htVar, ps psVar, v7.e3 e3Var) throws RemoteException {
        try {
            RtbAdapter rtbAdapter = this.f13672a;
            j4(str2);
            i4(b3Var);
            k4(b3Var);
            l4(str2, b3Var);
            new p7.g(e3Var.f34069e, e3Var.f34066b, e3Var.f34065a);
            try {
                htVar.b(new v7.z1(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), MobileAds.ERROR_DOMAIN, null, null));
            } catch (RemoteException e10) {
                a8.m.d("", e10);
            }
        } catch (Throwable th2) {
            a8.m.d("Adapter failed to render interscroller ad.", th2);
            bp1.q(aVar, th2, "adapter.loadRtbInterscrollerAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void o2(String str, String str2, v7.b3 b3Var, e9.a aVar, kt ktVar, ps psVar) throws RemoteException {
        try {
            try {
                zq0 zq0Var = new zq0(10, this, ktVar, psVar, false);
                RtbAdapter rtbAdapter = this.f13672a;
                Context context = (Context) e9.b.G1(aVar);
                Bundle bundleJ4 = j4(str2);
                i4(b3Var);
                k4(b3Var);
                l4(str2, b3Var);
                rtbAdapter.loadRtbInterstitialAd(new c8.p(context, bundleJ4, str, this.f13675d), zq0Var);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                a8.m.d("Adapter failed to render interstitial ad.", th3);
                bp1.q(aVar, th3, "adapter.loadRtbInterstitialAd");
                throw new RemoteException();
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final boolean p0(e9.a aVar) {
        c8.n nVar = this.f13673b;
        if (nVar == null) {
            return false;
        }
        try {
            ((com.google.ads.mediation.unity.j) nVar).b((Context) e9.b.G1(aVar));
            return true;
        } catch (Throwable th2) {
            a8.m.d("", th2);
            bp1.q(aVar, th2, "adapter.showRtbInterstitialAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void s3(String str, String str2, v7.b3 b3Var, e9.a aVar, ft ftVar, ps psVar) throws RemoteException {
        try {
            dl0 dl0Var = new dl0(this, ftVar, psVar);
            RtbAdapter rtbAdapter = this.f13672a;
            Context context = (Context) e9.b.G1(aVar);
            Bundle bundleJ4 = j4(str2);
            i4(b3Var);
            k4(b3Var);
            l4(str2, b3Var);
            rtbAdapter.loadRtbAppOpenAd(new c8.h(context, bundleJ4, str, this.f13675d), dl0Var);
        } catch (Throwable th2) {
            a8.m.d("Adapter failed to render app open ad.", th2);
            bp1.q(aVar, th2, "adapter.loadRtbAppOpenAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void t3(String str, String str2, v7.b3 b3Var, e9.a aVar, ot otVar, ps psVar) throws RemoteException {
        try {
            try {
                zq0 zq0Var = new zq0(11, this, otVar, psVar, false);
                RtbAdapter rtbAdapter = this.f13672a;
                Context context = (Context) e9.b.G1(aVar);
                Bundle bundleJ4 = j4(str2);
                i4(b3Var);
                k4(b3Var);
                l4(str2, b3Var);
                rtbAdapter.loadRtbRewardedAd(new c8.u(context, bundleJ4, str, this.f13675d), zq0Var);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                a8.m.d("Adapter failed to render rewarded ad.", th3);
                bp1.q(aVar, th3, "adapter.loadRtbRewardedAd");
                throw new RemoteException();
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final wt zzf() {
        p7.r versionInfo = this.f13672a.getVersionInfo();
        return new wt(versionInfo.f29761a, versionInfo.f29762b, versionInfo.f29763c);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final wt zzg() {
        p7.r sDKVersionInfo = this.f13672a.getSDKVersionInfo();
        return new wt(sDKVersionInfo.f29761a, sDKVersionInfo.f29762b, sDKVersionInfo.f29763c);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final v7.a2 zzh() {
        return null;
    }
}
