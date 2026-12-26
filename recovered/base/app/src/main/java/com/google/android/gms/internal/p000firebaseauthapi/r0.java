package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import cf.e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16761a;

    public /* synthetic */ r0(int i4) {
        this.f16761a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f16761a) {
            case 0:
                int iL = e1.L(parcel);
                String strL = null;
                String strL2 = null;
                Long lD = null;
                String strL3 = null;
                Long lD2 = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 2) {
                        strL = e1.l(parcel, i4);
                    } else if (c10 == 3) {
                        strL2 = e1.l(parcel, i4);
                    } else if (c10 == 4) {
                        lD = e1.D(parcel, i4);
                    } else if (c10 == 5) {
                        strL3 = e1.l(parcel, i4);
                    } else if (c10 != 6) {
                        e1.H(parcel, i4);
                    } else {
                        lD2 = e1.D(parcel, i4);
                    }
                }
                e1.t(parcel, iL);
                return new p0(strL, strL2, lD, strL3, lD2);
            case 1:
                int iL2 = e1.L(parcel);
                while (parcel.dataPosition() < iL2) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL2);
                return new x0();
            default:
                int iL3 = e1.L(parcel);
                String strL4 = null;
                String strL5 = null;
                String strL6 = null;
                String strL7 = null;
                String strL8 = null;
                String strL9 = null;
                String strL10 = null;
                String strL11 = null;
                String strL12 = null;
                String strL13 = null;
                String strL14 = null;
                String strL15 = null;
                boolean zY = false;
                boolean zY2 = false;
                boolean zY3 = false;
                String strL16 = null;
                while (parcel.dataPosition() < iL3) {
                    int i10 = parcel.readInt();
                    String str = strL13;
                    switch ((char) i10) {
                        case 2:
                            strL4 = e1.l(parcel, i10);
                            break;
                        case 3:
                            strL16 = e1.l(parcel, i10);
                            break;
                        case 4:
                            strL5 = e1.l(parcel, i10);
                            break;
                        case 5:
                            strL6 = e1.l(parcel, i10);
                            break;
                        case 6:
                            strL7 = e1.l(parcel, i10);
                            break;
                        case 7:
                            strL8 = e1.l(parcel, i10);
                            break;
                        case '\b':
                            strL9 = e1.l(parcel, i10);
                            break;
                        case '\t':
                            strL10 = e1.l(parcel, i10);
                            break;
                        case '\n':
                            zY = e1.y(parcel, i10);
                            break;
                        case 11:
                            zY2 = e1.y(parcel, i10);
                            break;
                        case '\f':
                            strL11 = e1.l(parcel, i10);
                            break;
                        case '\r':
                            strL12 = e1.l(parcel, i10);
                            break;
                        case 14:
                            strL13 = e1.l(parcel, i10);
                            continue;
                        case 15:
                            strL15 = e1.l(parcel, i10);
                            break;
                        case 16:
                            zY3 = e1.y(parcel, i10);
                            break;
                        case 17:
                            strL14 = e1.l(parcel, i10);
                            break;
                        default:
                            e1.H(parcel, i10);
                            break;
                    }
                    strL13 = str;
                }
                e1.t(parcel, iL3);
                y0 y0Var = new y0();
                y0Var.f16959a = strL4;
                y0Var.f16960b = strL16;
                y0Var.f16961c = strL5;
                y0Var.f16962d = strL6;
                y0Var.f16963e = strL7;
                y0Var.f16964f = strL8;
                y0Var.C = strL9;
                y0Var.D = strL10;
                y0Var.E = zY;
                y0Var.F = zY2;
                y0Var.G = strL11;
                y0Var.H = strL12;
                y0Var.I = strL13;
                y0Var.J = strL15;
                y0Var.K = zY3;
                y0Var.L = strL14;
                return y0Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f16761a) {
            case 0:
                return new p0[i4];
            case 1:
                return new x0[i4];
            default:
                return new y0[i4];
        }
    }
}
