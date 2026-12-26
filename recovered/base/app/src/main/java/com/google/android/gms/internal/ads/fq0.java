package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fq0 extends uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cq0 f8067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yp0 f8068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oq0 f8069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public qd0 f8070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8071e;

    public fq0(cq0 cq0Var, yp0 yp0Var, oq0 oq0Var) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
        this.f8071e = false;
        this.f8067a = cq0Var;
        this.f8068b = yp0Var;
        this.f8069c = oq0Var;
    }

    public final synchronized void A2(e9.a aVar) {
        try {
            w8.z.d("showAd must be called on the main UI thread.");
            if (this.f8070d != null) {
                Activity activity = null;
                if (aVar != null) {
                    Object objG1 = e9.b.G1(aVar);
                    if (objG1 instanceof Activity) {
                        activity = (Activity) objG1;
                    }
                }
                this.f8070d.c(activity, this.f8071e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void D(e9.a aVar) {
        w8.z.d("pause must be called on the main UI thread.");
        if (this.f8070d != null) {
            Context context = aVar == null ? null : (Context) e9.b.G1(aVar);
            w70 w70Var = this.f8070d.f11928c;
            w70Var.getClass();
            w70Var.v1(new rl(context, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x022d A[Catch: all -> 0x0221, TryCatch #1 {, blocks: (B:148:0x0202, B:152:0x021a, B:158:0x0224, B:159:0x022d, B:161:0x0233, B:165:0x0247), top: B:173:0x0202, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0233 A[Catch: all -> 0x0221, TRY_LEAVE, TryCatch #1 {, blocks: (B:148:0x0202, B:152:0x021a, B:158:0x0224, B:159:0x022d, B:161:0x0233, B:165:0x0247), top: B:173:0x0202, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0245 A[DONT_GENERATE] */
    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        String str;
        v7.m0 m0Var;
        Bundle bundle;
        u00 u00Var;
        qd0 qd0Var;
        yv yvVar = null;
        h70Var = null;
        h70 h70Var = null;
        xv xvVar = null;
        if (i4 == 1) {
            aw awVar = (aw) vh.b(parcel, aw.CREATOR);
            vh.f(parcel);
            synchronized (this) {
                w8.z.d("loadAd must be called on the main UI thread.");
                String str2 = awVar.f6347b;
                String str3 = (String) v7.r.f34166e.f34169c.a(yl.J6);
                if (str3 == null || str2 == null) {
                    if (i4()) {
                        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.L6)).booleanValue()) {
                        }
                    }
                    zp0 zp0Var = new zp0();
                    this.f8070d = null;
                    cq0 cq0Var = this.f8067a;
                    cq0Var.f6974h.f12138o.f12355b = 1;
                    cq0Var.a(awVar.f6346a, awVar.f6347b, zp0Var, new tk0(this, 4));
                } else {
                    try {
                        if (!Pattern.matches(str3, str2)) {
                            if (i4()) {
                                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.L6)).booleanValue()) {
                                }
                            }
                            zp0 zp0Var2 = new zp0();
                            this.f8070d = null;
                            cq0 cq0Var2 = this.f8067a;
                            cq0Var2.f6974h.f12138o.f12355b = 1;
                            cq0Var2.a(awVar.f6346a, awVar.f6347b, zp0Var2, new tk0(this, 4));
                        }
                    } catch (RuntimeException e10) {
                        u7.k.C.f33314h.d("NonagonUtil.isPatternMatched", e10);
                    }
                }
            }
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 2) {
            synchronized (this) {
                A2(null);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 3) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                yvVar = iInterfaceQueryLocalInterface instanceof yv ? (yv) iInterfaceQueryLocalInterface : new yv(strongBinder);
            }
            vh.f(parcel);
            w8.z.d("setRewardedVideoAdListener can only be called from the UI thread.");
            this.f8068b.f15354e.set(yvVar);
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 34) {
            boolean zA = vh.a(parcel);
            vh.f(parcel);
            synchronized (this) {
                w8.z.d("setImmersiveMode must be called on the main UI thread.");
                this.f8071e = zA;
            }
            parcel2.writeNoException();
            return true;
        }
        int i10 = 0;
        switch (i4) {
            case 5:
                w8.z.d("isLoaded must be called on the main UI thread.");
                boolean zI4 = i4();
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(zI4 ? 1 : 0);
                return true;
            case 6:
                D(null);
                parcel2.writeNoException();
                return true;
            case 7:
                k1(null);
                parcel2.writeNoException();
                return true;
            case 8:
                w(null);
                parcel2.writeNoException();
                return true;
            case 9:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                D(aVarZ1);
                parcel2.writeNoException();
                return true;
            case 10:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                k1(aVarZ2);
                parcel2.writeNoException();
                return true;
            case 11:
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                w(aVarZ3);
                parcel2.writeNoException();
                return true;
            case 12:
                synchronized (this) {
                    qd0 qd0Var2 = this.f8070d;
                    str = qd0Var2 != null ? qd0Var2.f11931f.f8581a : null;
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                String string = parcel.readString();
                vh.f(parcel);
                synchronized (this) {
                    w8.z.d("setUserId must be called on the main UI thread.");
                    this.f8069c.f11383a = string;
                }
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    m0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    m0Var = iInterfaceQueryLocalInterface2 instanceof v7.m0 ? (v7.m0) iInterfaceQueryLocalInterface2 : new v7.m0(strongBinder2, "com.google.android.gms.ads.internal.client.IAdMetadataListener", 0);
                }
                vh.f(parcel);
                yp0 yp0Var = this.f8068b;
                w8.z.d("setAdMetadataListener can only be called from the UI thread.");
                if (m0Var == null) {
                    yp0Var.f15351b.set(null);
                } else {
                    yp0Var.f15351b.set(new dq0(this, m0Var, 1));
                }
                parcel2.writeNoException();
                return true;
            case 15:
                w8.z.d("getAdMetadata can only be called from the UI thread.");
                qd0 qd0Var3 = this.f8070d;
                if (qd0Var3 != null) {
                    e80 e80Var = qd0Var3.f12023q;
                    synchronized (e80Var) {
                        bundle = new Bundle(e80Var.f7590b);
                    }
                } else {
                    bundle = new Bundle();
                }
                parcel2.writeNoException();
                vh.d(parcel2, bundle);
                return true;
            case 16:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                    xvVar = iInterfaceQueryLocalInterface3 instanceof xv ? (xv) iInterfaceQueryLocalInterface3 : new xv(strongBinder3, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener", 0);
                }
                vh.f(parcel);
                w8.z.d("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
                this.f8068b.C.set(xvVar);
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.readString();
                vh.f(parcel);
                parcel2.writeNoException();
                return true;
            case 18:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                A2(aVarZ4);
                parcel2.writeNoException();
                return true;
            case 19:
                String string2 = parcel.readString();
                vh.f(parcel);
                synchronized (this) {
                    w8.z.d("#008 Must be called on the main UI thread.: setCustomData");
                    this.f8069c.f11384b = string2;
                }
                parcel2.writeNoException();
                return true;
            case 20:
                qd0 qd0Var4 = this.f8070d;
                if (qd0Var4 != null && (u00Var = (u00) qd0Var4.f12019m.get()) != null && !u00Var.L0()) {
                    i10 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeInt(i10);
                return true;
            case 21:
                synchronized (this) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.V7)).booleanValue() && (qd0Var = this.f8070d) != null) {
                        h70Var = qd0Var.f11931f;
                    }
                    break;
                }
                parcel2.writeNoException();
                vh.e(parcel2, h70Var);
                return true;
            default:
                return false;
        }
    }

    public final synchronized boolean i4() {
        qd0 qd0Var = this.f8070d;
        return (qd0Var == null || qd0Var.f12024r.f15554b.get()) ? false : true;
    }

    public final synchronized void k1(e9.a aVar) {
        w8.z.d("resume must be called on the main UI thread.");
        if (this.f8070d != null) {
            Context context = aVar == null ? null : (Context) e9.b.G1(aVar);
            w70 w70Var = this.f8070d.f11928c;
            w70Var.getClass();
            w70Var.v1(new pv0(context));
        }
    }

    public final synchronized void w(e9.a aVar) {
        w8.z.d("destroy must be called on the main UI thread.");
        Context context = null;
        this.f8068b.f15351b.set(null);
        if (this.f8070d != null) {
            if (aVar != null) {
                context = (Context) e9.b.G1(aVar);
            }
            w70 w70Var = this.f8070d.f11928c;
            w70Var.getClass();
            w70Var.v1(new cv(context));
        }
    }
}
