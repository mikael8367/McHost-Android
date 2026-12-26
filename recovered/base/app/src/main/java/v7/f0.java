package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.ap;
import com.google.android.gms.internal.ads.bp;
import com.google.android.gms.internal.ads.so;
import com.google.android.gms.internal.ads.to;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.uo;
import com.google.android.gms.internal.ads.uq;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.vo;
import com.google.android.gms.internal.ads.wo;
import com.google.android.gms.internal.ads.xn;
import com.google.android.gms.internal.ads.xo;
import com.google.android.gms.internal.ads.yq;
import com.google.android.gms.internal.ads.zo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends uh implements g0 {
    public f0() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        xo woVar;
        x vVar = null;
        yq yqVar = null;
        bp apVar = null;
        zo zoVar = null;
        y0 y0Var = null;
        vo uoVar = null;
        to toVar = null;
        so soVar = null;
        switch (i4) {
            case 1:
                d0 d0VarZze = zze();
                parcel2.writeNoException();
                vh.e(parcel2, d0VarZze);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    vVar = iInterfaceQueryLocalInterface instanceof x ? (x) iInterfaceQueryLocalInterface : new v(strongBinder);
                }
                vh.f(parcel);
                u3(vVar);
                parcel2.writeNoException();
                return true;
            case 3:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
                    soVar = iInterfaceQueryLocalInterface2 instanceof so ? (so) iInterfaceQueryLocalInterface2 : new so(strongBinder2, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener", 0);
                }
                vh.f(parcel);
                r3(soVar);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
                    toVar = iInterfaceQueryLocalInterface3 instanceof to ? (to) iInterfaceQueryLocalInterface3 : new to(strongBinder3, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener", 0);
                }
                vh.f(parcel);
                C3(toVar);
                parcel2.writeNoException();
                return true;
            case 5:
                String string = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    woVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
                    woVar = iInterfaceQueryLocalInterface4 instanceof xo ? (xo) iInterfaceQueryLocalInterface4 : new wo(strongBinder4, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener", 0);
                }
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
                    uoVar = iInterfaceQueryLocalInterface5 instanceof vo ? (vo) iInterfaceQueryLocalInterface5 : new uo(strongBinder5, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener", 0);
                }
                vh.f(parcel);
                S1(string, woVar, uoVar);
                parcel2.writeNoException();
                return true;
            case 6:
                xn xnVar = (xn) vh.b(parcel, xn.CREATOR);
                vh.f(parcel);
                q2(xnVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    y0Var = iInterfaceQueryLocalInterface6 instanceof y0 ? (y0) iInterfaceQueryLocalInterface6 : new y0(strongBinder6);
                }
                vh.f(parcel);
                H0(y0Var);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
                    zoVar = iInterfaceQueryLocalInterface7 instanceof zo ? (zo) iInterfaceQueryLocalInterface7 : new zo(strongBinder7, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener", 0);
                }
                e3 e3Var = (e3) vh.b(parcel, e3.CREATOR);
                vh.f(parcel);
                h3(zoVar, e3Var);
                parcel2.writeNoException();
                return true;
            case 9:
                s7.d dVar = (s7.d) vh.b(parcel, s7.d.CREATOR);
                vh.f(parcel);
                F0(dVar);
                parcel2.writeNoException();
                return true;
            case 10:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
                    apVar = iInterfaceQueryLocalInterface8 instanceof bp ? (bp) iInterfaceQueryLocalInterface8 : new ap(strongBinder8, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener", 0);
                }
                vh.f(parcel);
                y1(apVar);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                uq uqVar = (uq) vh.b(parcel, uq.CREATOR);
                vh.f(parcel);
                D2(uqVar);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
                    yqVar = iInterfaceQueryLocalInterface9 instanceof yq ? (yq) iInterfaceQueryLocalInterface9 : new yq(strongBinder9, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback", 0);
                }
                vh.f(parcel);
                m2(yqVar);
                parcel2.writeNoException();
                return true;
            case 15:
                s7.a aVar = (s7.a) vh.b(parcel, s7.a.CREATOR);
                vh.f(parcel);
                a1(aVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
