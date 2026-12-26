package v7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.aj;
import com.google.android.gms.internal.ads.bj;
import com.google.android.gms.internal.ads.fm;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.yv;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends uh implements k0 {
    public j0() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        x vVar = null;
        a1 z0Var = null;
        a0 yVar = null;
        r1 q1Var = null;
        bj ajVar = null;
        yv yvVar = null;
        y0 y0Var = null;
        u tVar = null;
        fm fmVar = null;
        v0 u0Var = null;
        switch (i4) {
            case 1:
                e9.a aVarZza = zza();
                parcel2.writeNoException();
                vh.e(parcel2, aVarZza);
                return true;
            case 2:
                h();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzc = zzc();
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(zZzc ? 1 : 0);
                return true;
            case 4:
                b3 b3Var = (b3) vh.b(parcel, b3.CREATOR);
                vh.f(parcel);
                boolean zP1 = P1(b3Var);
                parcel2.writeNoException();
                parcel2.writeInt(zP1 ? 1 : 0);
                return true;
            case 5:
                zze();
                parcel2.writeNoException();
                return true;
            case 6:
                zzf();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    vVar = iInterfaceQueryLocalInterface instanceof x ? (x) iInterfaceQueryLocalInterface : new v(strongBinder);
                }
                vh.f(parcel);
                b4(vVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    u0Var = iInterfaceQueryLocalInterface2 instanceof v0 ? (v0) iInterfaceQueryLocalInterface2 : new u0(strongBinder2);
                }
                vh.f(parcel);
                e3(u0Var);
                parcel2.writeNoException();
                return true;
            case 9:
                zzk();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                zzl();
                parcel2.writeNoException();
                return true;
            case 12:
                e3 e3VarZzm = zzm();
                parcel2.writeNoException();
                vh.d(parcel2, e3VarZzm);
                return true;
            case 13:
                e3 e3Var = (e3) vh.b(parcel, e3.CREATOR);
                vh.f(parcel);
                G0(e3Var);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
                }
                vh.f(parcel);
                zzo();
                parcel2.writeNoException();
                return true;
            case 15:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
                }
                parcel.readString();
                vh.f(parcel);
                zzp();
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String strA = a();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 19:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
                    fmVar = iInterfaceQueryLocalInterface3 instanceof fm ? (fm) iInterfaceQueryLocalInterface3 : new fm(strongBinder5, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener", 0);
                }
                vh.f(parcel);
                W2(fmVar);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    tVar = iInterfaceQueryLocalInterface4 instanceof u ? (u) iInterfaceQueryLocalInterface4 : new t(strongBinder6, "com.google.android.gms.ads.internal.client.IAdClickListener", 0);
                }
                vh.f(parcel);
                k0(tVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    y0Var = iInterfaceQueryLocalInterface5 instanceof y0 ? (y0) iInterfaceQueryLocalInterface5 : new y0(strongBinder7);
                }
                vh.f(parcel);
                o3(y0Var);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zA = vh.a(parcel);
                vh.f(parcel);
                h2(zA);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zS = s();
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeInt(zS ? 1 : 0);
                return true;
            case 24:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    yvVar = iInterfaceQueryLocalInterface6 instanceof yv ? (yv) iInterfaceQueryLocalInterface6 : new yv(strongBinder8);
                }
                vh.f(parcel);
                M2(yvVar);
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.readString();
                vh.f(parcel);
                q();
                parcel2.writeNoException();
                return true;
            case 26:
                a2 a2VarB = B();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarB);
                return true;
            case 29:
                y2 y2Var = (y2) vh.b(parcel, y2.CREATOR);
                vh.f(parcel);
                D1(y2Var);
                parcel2.writeNoException();
                return true;
            case 30:
                vh.f(parcel);
                I0();
                parcel2.writeNoException();
                return true;
            case 31:
                String strI = i();
                parcel2.writeNoException();
                parcel2.writeString(strI);
                return true;
            case 32:
                v0 v0VarG = g();
                parcel2.writeNoException();
                vh.e(parcel2, v0VarG);
                return true;
            case 33:
                x xVarP = p();
                parcel2.writeNoException();
                vh.e(parcel2, xVarP);
                return true;
            case 34:
                boolean zA2 = vh.a(parcel);
                vh.f(parcel);
                V(zA2);
                parcel2.writeNoException();
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                String strZzr = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 36:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                }
                vh.f(parcel);
                k2();
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundleZzj = zzj();
                parcel2.writeNoException();
                vh.d(parcel2, bundleZzj);
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                String string = parcel.readString();
                vh.f(parcel);
                U2(string);
                parcel2.writeNoException();
                return true;
            case 39:
                h3 h3Var = (h3) vh.b(parcel, h3.CREATOR);
                vh.f(parcel);
                R1(h3Var);
                parcel2.writeNoException();
                return true;
            case 40:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
                    ajVar = iInterfaceQueryLocalInterface7 instanceof bj ? (bj) iInterfaceQueryLocalInterface7 : new aj(strongBinder10, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback", 0);
                }
                vh.f(parcel);
                g2(ajVar);
                parcel2.writeNoException();
                return true;
            case 41:
                w1 w1VarZzs = zzs();
                parcel2.writeNoException();
                vh.e(parcel2, w1VarZzs);
                return true;
            case 42:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    q1Var = iInterfaceQueryLocalInterface8 instanceof r1 ? (r1) iInterfaceQueryLocalInterface8 : new q1(strongBinder11);
                }
                vh.f(parcel);
                L1(q1Var);
                parcel2.writeNoException();
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                b3 b3Var2 = (b3) vh.b(parcel, b3.CREATOR);
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    yVar = iInterfaceQueryLocalInterface9 instanceof a0 ? (a0) iInterfaceQueryLocalInterface9 : new y(strongBinder12, "com.google.android.gms.ads.internal.client.IAdLoadCallback", 0);
                }
                vh.f(parcel);
                R3(b3Var2, yVar);
                parcel2.writeNoException();
                return true;
            case 44:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                h0(aVarZ1);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder13.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    z0Var = iInterfaceQueryLocalInterface10 instanceof a1 ? (a1) iInterfaceQueryLocalInterface10 : new z0(strongBinder13, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback", 0);
                }
                vh.f(parcel);
                Z1(z0Var);
                parcel2.writeNoException();
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                boolean zD = d();
                parcel2.writeNoException();
                ClassLoader classLoader3 = vh.f13893a;
                parcel2.writeInt(zD ? 1 : 0);
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                long jN = N();
                parcel2.writeNoException();
                parcel2.writeLong(jN);
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                long j = parcel.readLong();
                vh.f(parcel);
                c0(j);
                parcel2.writeNoException();
                return true;
        }
    }
}
