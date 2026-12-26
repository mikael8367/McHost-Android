package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fp extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8060d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp(String str, int i4) {
        super(str);
        this.f8060d = i4;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final /* synthetic */ Object c(IBinder iBinder) {
        switch (this.f8060d) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                return iInterfaceQueryLocalInterface instanceof no ? (no) iInterfaceQueryLocalInterface : new lo(iBinder);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                return iInterfaceQueryLocalInterface2 instanceof tu ? (tu) iInterfaceQueryLocalInterface2 : new ru(iBinder);
            case 2:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                return iInterfaceQueryLocalInterface3 instanceof v7.h1 ? (v7.h1) iInterfaceQueryLocalInterface3 : new v7.h1(iBinder);
            case 3:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface4 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                return iInterfaceQueryLocalInterface4 instanceof v7.h0 ? (v7.h0) iInterfaceQueryLocalInterface4 : new v7.h0(iBinder);
            case 4:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface5 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                return iInterfaceQueryLocalInterface5 instanceof v7.l0 ? (v7.l0) iInterfaceQueryLocalInterface5 : new v7.l0(iBinder);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface6 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                return iInterfaceQueryLocalInterface6 instanceof v7.t0 ? (v7.t0) iInterfaceQueryLocalInterface6 : new v7.t0(iBinder);
        }
    }

    public v7.k0 s(Context context, v7.e3 e3Var, String str, ks ksVar, int i4) {
        v7.l0 l0Var;
        yl.a(context);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15236uc)).booleanValue()) {
            try {
                e9.b bVar = new e9.b(context);
                try {
                    IBinder iBinderB = cf.th.S(context).b("com.google.android.gms.ads.ChimeraAdManagerCreatorImpl");
                    if (iBinderB == null) {
                        l0Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                        l0Var = iInterfaceQueryLocalInterface instanceof v7.l0 ? (v7.l0) iInterfaceQueryLocalInterface : new v7.l0(iBinderB);
                    }
                    IBinder iBinderI4 = l0Var.i4(bVar, e3Var, str, ksVar, i4);
                    if (iBinderI4 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = iBinderI4.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                        return iInterfaceQueryLocalInterface2 instanceof v7.k0 ? (v7.k0) iInterfaceQueryLocalInterface2 : new v7.i0(iBinderI4);
                    }
                } catch (Exception e10) {
                    throw new a8.n(e10);
                }
            } catch (a8.n e11) {
                e = e11;
                Exception exc = e;
                dv.a(context).b("AdManagerCreator.newAdManagerByDynamiteLoader", exc);
                a8.m.i("#007 Could not call remote method.", exc);
                return null;
            } catch (RemoteException e12) {
                e = e12;
                Exception exc2 = e;
                dv.a(context).b("AdManagerCreator.newAdManagerByDynamiteLoader", exc2);
                a8.m.i("#007 Could not call remote method.", exc2);
                return null;
            } catch (NullPointerException e13) {
                e = e13;
                Exception exc3 = e;
                dv.a(context).b("AdManagerCreator.newAdManagerByDynamiteLoader", exc3);
                a8.m.i("#007 Could not call remote method.", exc3);
                return null;
            }
        } else {
            try {
                IBinder iBinderI5 = ((v7.l0) d(context)).i4(new e9.b(context), e3Var, str, ksVar, i4);
                if (iBinderI5 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = iBinderI5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                    return iInterfaceQueryLocalInterface3 instanceof v7.k0 ? (v7.k0) iInterfaceQueryLocalInterface3 : new v7.i0(iBinderI5);
                }
            } catch (RemoteException e14) {
                e = e14;
                a8.m.b("Could not create remote AdManager.", e);
                return null;
            } catch (e9.c e15) {
                e = e15;
                a8.m.b("Could not create remote AdManager.", e);
                return null;
            }
        }
        return null;
    }
}
