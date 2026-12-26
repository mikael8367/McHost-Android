package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f6063b = new q(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6064a;

    public /* synthetic */ q(int i4) {
        this.f6064a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f6064a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return f.f5943d;
                }
                int iL = e1.L(parcel);
                boolean zY = false;
                g gVar = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 1) {
                        gVar = (g) e1.k(parcel, i4, g.CREATOR);
                    } else if (c10 != 2) {
                        e1.H(parcel, i4);
                    } else {
                        zY = e1.y(parcel, i4);
                    }
                }
                e1.t(parcel, iL);
                return new f(gVar, zY);
            case 1:
                int iL2 = e1.L(parcel);
                int iB = 0;
                boolean zY2 = true;
                int iB2 = 0;
                int iB3 = 0;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    char c11 = (char) i10;
                    if (c11 == 1) {
                        iB = e1.B(parcel, i10);
                    } else if (c11 == 2) {
                        iB2 = e1.B(parcel, i10);
                    } else if (c11 == 3) {
                        iB3 = e1.B(parcel, i10);
                    } else if (c11 != 4) {
                        e1.H(parcel, i10);
                    } else {
                        zY2 = e1.y(parcel, i10);
                    }
                }
                e1.t(parcel, iL2);
                return new g(iB, iB2, iB3, zY2);
            case 2:
                int iL3 = e1.L(parcel);
                String strL = null;
                int iB4 = 0;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    char c12 = (char) i11;
                    if (c12 == 1) {
                        iB4 = e1.B(parcel, i11);
                    } else if (c12 != 2) {
                        e1.H(parcel, i11);
                    } else {
                        strL = e1.l(parcel, i11);
                    }
                }
                e1.t(parcel, iL3);
                return new Scope(iB4, strL);
            default:
                int iL4 = e1.L(parcel);
                String strL2 = null;
                v8.b bVar = null;
                int iB5 = 0;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    char c13 = (char) i12;
                    if (c13 == 1) {
                        iB5 = e1.B(parcel, i12);
                    } else if (c13 == 2) {
                        strL2 = e1.l(parcel, i12);
                    } else if (c13 == 3) {
                        pendingIntent = (PendingIntent) e1.k(parcel, i12, PendingIntent.CREATOR);
                    } else if (c13 != 4) {
                        e1.H(parcel, i12);
                    } else {
                        bVar = (v8.b) e1.k(parcel, i12, v8.b.CREATOR);
                    }
                }
                e1.t(parcel, iL4);
                return new Status(iB5, strL2, pendingIntent, bVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f6064a) {
            case 0:
                return new f[i4];
            case 1:
                return new g[i4];
            case 2:
                return new Scope[i4];
            default:
                return new Status[i4];
        }
    }
}
