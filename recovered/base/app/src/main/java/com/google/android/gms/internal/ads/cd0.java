package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cd0 extends uh implements po {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final db0 f6853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ib0 f6854c;

    public cd0(String str, db0 db0Var, ib0 ib0Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
        this.f6852a = str;
        this.f6853b = db0Var;
        this.f6854c = ib0Var;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        List list;
        go goVar;
        e9.a aVar;
        switch (i4) {
            case 2:
                e9.b bVar = new e9.b(this.f6853b);
                parcel2.writeNoException();
                vh.e(parcel2, bVar);
                return true;
            case 3:
                String strA = this.f6854c.a();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 4:
                ib0 ib0Var = this.f6854c;
                synchronized (ib0Var) {
                    list = ib0Var.f8986e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String strC = this.f6854c.c();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 6:
                ib0 ib0Var2 = this.f6854c;
                synchronized (ib0Var2) {
                    goVar = ib0Var2.f9000t;
                }
                parcel2.writeNoException();
                vh.e(parcel2, goVar);
                return true;
            case 7:
                String strE = this.f6854c.e();
                parcel2.writeNoException();
                parcel2.writeString(strE);
                return true;
            case 8:
                String strF = this.f6854c.f();
                parcel2.writeNoException();
                parcel2.writeString(strF);
                return true;
            case 9:
                Bundle bundleD = this.f6854c.d();
                parcel2.writeNoException();
                vh.d(parcel2, bundleD);
                return true;
            case 10:
                this.f6853b.n();
                parcel2.writeNoException();
                return true;
            case 11:
                v7.a2 a2VarR = this.f6854c.r();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarR);
                return true;
            case 12:
                Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                db0 db0Var = this.f6853b;
                synchronized (db0Var) {
                    db0Var.f7236n.e(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                boolean zO = this.f6853b.o(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zO ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) vh.b(parcel, Bundle.CREATOR);
                vh.f(parcel);
                db0 db0Var2 = this.f6853b;
                synchronized (db0Var2) {
                    db0Var2.f7236n.n(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                ao aoVarS = this.f6854c.s();
                parcel2.writeNoException();
                vh.e(parcel2, aoVarS);
                return true;
            case 16:
                ib0 ib0Var3 = this.f6854c;
                synchronized (ib0Var3) {
                    aVar = ib0Var3.f8997q;
                }
                parcel2.writeNoException();
                vh.e(parcel2, aVar);
                return true;
            case 17:
                String str = this.f6852a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
