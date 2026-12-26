package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ad0 extends uh implements oo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final db0 f6203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ib0 f6204c;

    public ad0(String str, db0 db0Var, ib0 ib0Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
        this.f6202a = str;
        this.f6203b = db0Var;
        this.f6204c = ib0Var;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        List list;
        go goVar;
        double d10;
        String strP;
        String strP2;
        e9.a aVar;
        db0 db0Var = this.f6203b;
        ib0 ib0Var = this.f6204c;
        switch (i4) {
            case 2:
                e9.b bVar = new e9.b(db0Var);
                parcel2.writeNoException();
                vh.e(parcel2, bVar);
                return true;
            case 3:
                String strA = ib0Var.a();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 4:
                synchronized (ib0Var) {
                    list = ib0Var.f8986e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String strC = ib0Var.c();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 6:
                synchronized (ib0Var) {
                    goVar = ib0Var.f8999s;
                }
                parcel2.writeNoException();
                vh.e(parcel2, goVar);
                return true;
            case 7:
                String strE = ib0Var.e();
                parcel2.writeNoException();
                parcel2.writeString(strE);
                return true;
            case 8:
                synchronized (ib0Var) {
                    d10 = ib0Var.f8998r;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d10);
                return true;
            case 9:
                synchronized (ib0Var) {
                    strP = ib0Var.p("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(strP);
                return true;
            case 10:
                synchronized (ib0Var) {
                    strP2 = ib0Var.p(InAppPurchaseMetaData.KEY_PRICE);
                }
                parcel2.writeNoException();
                parcel2.writeString(strP2);
                return true;
            case 11:
                Bundle bundleD = ib0Var.d();
                parcel2.writeNoException();
                vh.d(parcel2, bundleD);
                return true;
            case 12:
                db0Var.n();
                parcel2.writeNoException();
                return true;
            case 13:
                v7.a2 a2VarR = ib0Var.r();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarR);
                return true;
            case 14:
                Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                synchronized (db0Var) {
                    db0Var.f7236n.e(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                boolean zO = db0Var.o(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zO ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                synchronized (db0Var) {
                    db0Var.f7236n.n(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 17:
                ao aoVarS = ib0Var.s();
                parcel2.writeNoException();
                vh.e(parcel2, aoVarS);
                return true;
            case 18:
                synchronized (ib0Var) {
                    aVar = ib0Var.f8997q;
                }
                parcel2.writeNoException();
                vh.e(parcel2, aVar);
                return true;
            case 19:
                String str = this.f6202a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
