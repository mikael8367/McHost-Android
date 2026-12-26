package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ed0 extends uh implements ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final db0 f7625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ib0 f7626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final se0 f7627d;

    public ed0(String str, db0 db0Var, ib0 ib0Var, se0 se0Var) {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
        this.f7624a = str;
        this.f7625b = db0Var;
        this.f7626c = ib0Var;
        this.f7627d = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final v7.w1 Q() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V7)).booleanValue()) {
            return this.f7625b.f11931f;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final ao a() {
        return this.f7626c.s();
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final List d() {
        List list;
        v7.m2 m2Var;
        List list2;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            list = ib0Var.f8987f;
        }
        if (!list.isEmpty()) {
            synchronized (ib0Var) {
                m2Var = ib0Var.f8988g;
            }
            if (m2Var != null) {
                ib0 ib0Var2 = this.f7626c;
                synchronized (ib0Var2) {
                    list2 = ib0Var2.f8987f;
                }
                return list2;
            }
        }
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final e9.a g() {
        return new e9.b(this.f7625b);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        List list;
        go goVar;
        double d10;
        String strP;
        String strP2;
        e9.a aVar;
        List list2;
        v7.m2 m2Var;
        eo eoVar;
        boolean zZzh;
        u60 u60Var;
        u60 u60Var2;
        int i10 = 0;
        cp cpVar = null;
        v7.j1 j1Var = null;
        switch (i4) {
            case 2:
                String strA = this.f7626c.a();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 3:
                ib0 ib0Var = this.f7626c;
                synchronized (ib0Var) {
                    list = ib0Var.f8986e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 4:
                String strC = this.f7626c.c();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 5:
                ib0 ib0Var2 = this.f7626c;
                synchronized (ib0Var2) {
                    goVar = ib0Var2.f8999s;
                }
                parcel2.writeNoException();
                vh.e(parcel2, goVar);
                return true;
            case 6:
                String strE = this.f7626c.e();
                parcel2.writeNoException();
                parcel2.writeString(strE);
                return true;
            case 7:
                String strF = this.f7626c.f();
                parcel2.writeNoException();
                parcel2.writeString(strF);
                return true;
            case 8:
                ib0 ib0Var3 = this.f7626c;
                synchronized (ib0Var3) {
                    d10 = ib0Var3.f8998r;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d10);
                return true;
            case 9:
                ib0 ib0Var4 = this.f7626c;
                synchronized (ib0Var4) {
                    strP = ib0Var4.p("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(strP);
                return true;
            case 10:
                ib0 ib0Var5 = this.f7626c;
                synchronized (ib0Var5) {
                    strP2 = ib0Var5.p(InAppPurchaseMetaData.KEY_PRICE);
                }
                parcel2.writeNoException();
                parcel2.writeString(strP2);
                return true;
            case 11:
                v7.a2 a2VarR = this.f7626c.r();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarR);
                return true;
            case 12:
                String str = this.f7624a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                this.f7625b.n();
                parcel2.writeNoException();
                return true;
            case 14:
                ao aoVarS = this.f7626c.s();
                parcel2.writeNoException();
                vh.e(parcel2, aoVarS);
                return true;
            case 15:
                Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                db0 db0Var = this.f7625b;
                synchronized (db0Var) {
                    db0Var.f7236n.e(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                boolean zO = this.f7625b.o(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zO ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                db0 db0Var2 = this.f7625b;
                synchronized (db0Var2) {
                    db0Var2.f7236n.n(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 18:
                e9.a aVarG = g();
                parcel2.writeNoException();
                vh.e(parcel2, aVarG);
                return true;
            case 19:
                ib0 ib0Var6 = this.f7626c;
                synchronized (ib0Var6) {
                    aVar = ib0Var6.f8997q;
                }
                parcel2.writeNoException();
                vh.e(parcel2, aVar);
                return true;
            case 20:
                Bundle bundleD = this.f7626c.d();
                parcel2.writeNoException();
                vh.d(parcel2, bundleD);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    cpVar = iInterfaceQueryLocalInterface instanceof cp ? (cp) iInterfaceQueryLocalInterface : new cp(strongBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener", 0);
                }
                vh.f(parcel);
                k4(cpVar);
                parcel2.writeNoException();
                return true;
            case 22:
                db0 db0Var3 = this.f7625b;
                synchronized (db0Var3) {
                    db0Var3.f7236n.a();
                }
                parcel2.writeNoException();
                return true;
            case 23:
                List listD = d();
                parcel2.writeNoException();
                parcel2.writeList(listD);
                return true;
            case 24:
                ib0 ib0Var7 = this.f7626c;
                synchronized (ib0Var7) {
                    list2 = ib0Var7.f8987f;
                }
                if (!list2.isEmpty()) {
                    synchronized (ib0Var7) {
                        m2Var = ib0Var7.f8988g;
                    }
                    if (m2Var != null) {
                        i10 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(i10);
                return true;
            case 25:
                v7.l1 l1VarI4 = v7.m2.i4(parcel.readStrongBinder());
                vh.f(parcel);
                i4(l1VarI4);
                parcel2.writeNoException();
                return true;
            case 26:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    j1Var = iInterfaceQueryLocalInterface2 instanceof v7.j1 ? (v7.j1) iInterfaceQueryLocalInterface2 : new v7.j1(strongBinder2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener", 0);
                }
                vh.f(parcel);
                j4(j1Var);
                parcel2.writeNoException();
                return true;
            case 27:
                db0 db0Var4 = this.f7625b;
                synchronized (db0Var4) {
                    db0Var4.f7236n.zzg();
                }
                parcel2.writeNoException();
                return true;
            case 28:
                db0 db0Var5 = this.f7625b;
                synchronized (db0Var5) {
                    uh uhVar = db0Var5.f7245w;
                    if (uhVar == null) {
                        int i11 = z7.z.f37050b;
                        a8.m.a("Ad should be associated with an ad view before calling recordCustomClickGesture()");
                    } else {
                        db0Var5.f7234l.execute(new bu(1, db0Var5, uhVar instanceof ob0));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 29:
                gb0 gb0Var = this.f7625b.F;
                synchronized (gb0Var) {
                    eoVar = gb0Var.f8243a;
                }
                parcel2.writeNoException();
                vh.e(parcel2, eoVar);
                return true;
            case 30:
                db0 db0Var6 = this.f7625b;
                synchronized (db0Var6) {
                    zZzh = db0Var6.f7236n.zzh();
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeInt(zZzh ? 1 : 0);
                return true;
            case 31:
                v7.w1 w1VarQ = Q();
                parcel2.writeNoException();
                vh.e(parcel2, w1VarQ);
                return true;
            case 32:
                v7.r1 r1VarI4 = v7.u2.i4(parcel.readStrongBinder());
                vh.f(parcel);
                try {
                    if (!r1VarI4.zzf()) {
                        this.f7627d.b();
                    }
                    break;
                } catch (RemoteException e10) {
                    int i12 = z7.z.f37050b;
                    a8.m.b("Error in making CSI ping for reporting paid event callback", e10);
                }
                db0 db0Var7 = this.f7625b;
                synchronized (db0Var7) {
                    db0Var7.G.f12864a.set(r1VarI4);
                }
                parcel2.writeNoException();
                return true;
            case 33:
                Bundle bundle4 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                y2(bundle4);
                parcel2.writeNoException();
                return true;
            case 34:
                db0 db0Var8 = this.f7625b;
                long j = (db0Var8 == null || (u60Var = db0Var8.j) == null) ? 0L : u60Var.f13495a.get();
                parcel2.writeNoException();
                parcel2.writeLong(j);
                return true;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                long j10 = parcel.readLong();
                vh.f(parcel);
                db0 db0Var9 = this.f7625b;
                if (db0Var9 != null && (u60Var2 = db0Var9.j) != null) {
                    u60Var2.a(j10);
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final void i4(v7.l1 l1Var) {
        db0 db0Var = this.f7625b;
        synchronized (db0Var) {
            db0Var.f7236n.f(l1Var);
        }
    }

    public final void j4(v7.j1 j1Var) {
        db0 db0Var = this.f7625b;
        synchronized (db0Var) {
            db0Var.f7236n.o(j1Var);
        }
    }

    public final void k4(cp cpVar) {
        db0 db0Var = this.f7625b;
        synchronized (db0Var) {
            db0Var.f7236n.r(cpVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final e9.a p() {
        e9.a aVar;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            aVar = ib0Var.f8997q;
        }
        return aVar;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final void y2(Bundle bundle) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14904af)).booleanValue()) {
            db0 db0Var = this.f7625b;
            u00 u00VarH = db0Var.f7235m.h();
            if (u00VarH == null) {
                int i4 = z7.z.f37050b;
                a8.m.c("Video webview is null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : bundle.keySet()) {
                    jSONObject.put(str, bundle.get(str));
                }
                db0Var.f7234l.execute(new l40(u00VarH, jSONObject));
            } catch (JSONException e10) {
                int i10 = z7.z.f37050b;
                a8.m.d("Error reading event signals", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zze() {
        return this.f7626c.a();
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final List zzf() {
        List list;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            list = ib0Var.f8986e;
        }
        return list;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzg() {
        return this.f7626c.c();
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final go zzh() {
        go goVar;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            goVar = ib0Var.f8999s;
        }
        return goVar;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzi() {
        return this.f7626c.e();
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzj() {
        return this.f7626c.f();
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final double zzk() {
        double d10;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            d10 = ib0Var.f8998r;
        }
        return d10;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzl() {
        String strP;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            strP = ib0Var.p("store");
        }
        return strP;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzm() {
        String strP;
        ib0 ib0Var = this.f7626c;
        synchronized (ib0Var) {
            strP = ib0Var.p(InAppPurchaseMetaData.KEY_PRICE);
        }
        return strP;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final v7.a2 zzn() {
        return this.f7626c.r();
    }
}
