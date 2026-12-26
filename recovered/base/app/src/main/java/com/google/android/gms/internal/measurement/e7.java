package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e7 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17145a;

    public /* synthetic */ e7(int i4) {
        this.f17145a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f17145a) {
            case 0:
                int iL = cf.e1.L(parcel);
                Bundle bundleE = null;
                String strL = null;
                boolean zY = false;
                long jC = 0;
                long jC2 = 0;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 1) {
                        jC = cf.e1.C(parcel, i4);
                    } else if (c10 == 2) {
                        jC2 = cf.e1.C(parcel, i4);
                    } else if (c10 == 3) {
                        zY = cf.e1.y(parcel, i4);
                    } else if (c10 == 7) {
                        bundleE = cf.e1.e(parcel, i4);
                    } else if (c10 != '\b') {
                        cf.e1.H(parcel, i4);
                    } else {
                        strL = cf.e1.l(parcel, i4);
                    }
                }
                cf.e1.t(parcel, iL);
                return new d7(jC, jC2, zY, bundleE, strL);
            case 1:
                int iL2 = cf.e1.L(parcel);
                String strL2 = null;
                int iB = 0;
                Intent intent = null;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    char c11 = (char) i10;
                    if (c11 == 1) {
                        iB = cf.e1.B(parcel, i10);
                    } else if (c11 == 2) {
                        strL2 = cf.e1.l(parcel, i10);
                    } else if (c11 != 3) {
                        cf.e1.H(parcel, i10);
                    } else {
                        intent = (Intent) cf.e1.k(parcel, i10, Intent.CREATOR);
                    }
                }
                cf.e1.t(parcel, iL2);
                return new f7(iB, strL2, intent);
            case 2:
                int iL3 = cf.e1.L(parcel);
                oa[] oaVarArr = null;
                int iB2 = 0;
                String[] strArrM = null;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    char c12 = (char) i11;
                    if (c12 == 2) {
                        iB2 = cf.e1.B(parcel, i11);
                    } else if (c12 == 3) {
                        oaVarArr = (oa[]) cf.e1.o(parcel, i11, oa.CREATOR);
                    } else if (c12 != 4) {
                        cf.e1.H(parcel, i11);
                    } else {
                        strArrM = cf.e1.m(parcel, i11);
                    }
                }
                cf.e1.t(parcel, iL3);
                return new ka(iB2, oaVarArr, strArrM);
            case 3:
                int iL4 = cf.e1.L(parcel);
                long jC3 = 0;
                String strL3 = null;
                String strL4 = null;
                ka[] kaVarArr = null;
                byte[] bArrF = null;
                boolean zY2 = false;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            strL3 = cf.e1.l(parcel, i12);
                            break;
                        case 3:
                            strL4 = cf.e1.l(parcel, i12);
                            break;
                        case 4:
                            kaVarArr = (ka[]) cf.e1.o(parcel, i12, ka.CREATOR);
                            break;
                        case 5:
                            zY2 = cf.e1.y(parcel, i12);
                            break;
                        case 6:
                            bArrF = cf.e1.f(parcel, i12);
                            break;
                        case 7:
                            jC3 = cf.e1.C(parcel, i12);
                            break;
                        default:
                            cf.e1.H(parcel, i12);
                            break;
                    }
                }
                cf.e1.t(parcel, iL4);
                return new la(strL3, strL4, kaVarArr, zY2, bArrF, jC3);
            case 4:
                int iL5 = cf.e1.L(parcel);
                byte[] bArrF2 = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        cf.e1.H(parcel, i13);
                    } else {
                        bArrF2 = cf.e1.f(parcel, i13);
                    }
                }
                cf.e1.t(parcel, iL5);
                return new ma(bArrF2);
            case 5:
                int iL6 = cf.e1.L(parcel);
                String strL5 = null;
                byte[] bArrF3 = null;
                byte[][] bArrG = null;
                byte[][] bArrG2 = null;
                byte[][] bArrG3 = null;
                byte[][] bArrG4 = null;
                int[] iArrI = null;
                byte[][] bArrG5 = null;
                int[] iArrI2 = null;
                byte[][] bArrG6 = null;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 2:
                            strL5 = cf.e1.l(parcel, i14);
                            break;
                        case 3:
                            bArrF3 = cf.e1.f(parcel, i14);
                            break;
                        case 4:
                            bArrG = cf.e1.g(parcel, i14);
                            break;
                        case 5:
                            bArrG2 = cf.e1.g(parcel, i14);
                            break;
                        case 6:
                            bArrG3 = cf.e1.g(parcel, i14);
                            break;
                        case 7:
                            bArrG4 = cf.e1.g(parcel, i14);
                            break;
                        case '\b':
                            iArrI = cf.e1.i(parcel, i14);
                            break;
                        case '\t':
                            bArrG5 = cf.e1.g(parcel, i14);
                            break;
                        case '\n':
                            iArrI2 = cf.e1.i(parcel, i14);
                            break;
                        case 11:
                            bArrG6 = cf.e1.g(parcel, i14);
                            break;
                        default:
                            cf.e1.H(parcel, i14);
                            break;
                    }
                }
                cf.e1.t(parcel, iL6);
                return new na(strL5, bArrF3, bArrG, bArrG2, bArrG3, bArrG4, iArrI, bArrG5, iArrI2, bArrG6);
            case 6:
                int iL7 = cf.e1.L(parcel);
                boolean zY3 = false;
                int iB3 = 0;
                int iB4 = 0;
                int iB5 = 0;
                String strL6 = null;
                String strL7 = null;
                byte[] bArrF4 = null;
                double d10 = 0.0d;
                long jC4 = 0;
                while (parcel.dataPosition() < iL7) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 2:
                            strL6 = cf.e1.l(parcel, i15);
                            break;
                        case 3:
                            jC4 = cf.e1.C(parcel, i15);
                            break;
                        case 4:
                            zY3 = cf.e1.y(parcel, i15);
                            break;
                        case 5:
                            cf.e1.N(parcel, i15, 8);
                            d10 = parcel.readDouble();
                            break;
                        case 6:
                            strL7 = cf.e1.l(parcel, i15);
                            break;
                        case 7:
                            bArrF4 = cf.e1.f(parcel, i15);
                            break;
                        case '\b':
                            iB3 = cf.e1.B(parcel, i15);
                            break;
                        case '\t':
                            iB4 = cf.e1.B(parcel, i15);
                            break;
                        case '\n':
                            iB5 = cf.e1.B(parcel, i15);
                            break;
                        default:
                            cf.e1.H(parcel, i15);
                            break;
                    }
                }
                cf.e1.t(parcel, iL7);
                return new oa(strL6, jC4, zY3, d10, strL7, bArrF4, iB3, iB4, iB5);
            case 7:
                int iL8 = cf.e1.L(parcel);
                boolean zY4 = false;
                String strL8 = null;
                String strL9 = null;
                oa oaVar = null;
                while (parcel.dataPosition() < iL8) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 2) {
                        strL8 = cf.e1.l(parcel, i16);
                    } else if (c13 == 3) {
                        strL9 = cf.e1.l(parcel, i16);
                    } else if (c13 == 4) {
                        oaVar = (oa) cf.e1.k(parcel, i16, oa.CREATOR);
                    } else if (c13 != 5) {
                        cf.e1.H(parcel, i16);
                    } else {
                        zY4 = cf.e1.y(parcel, i16);
                    }
                }
                cf.e1.t(parcel, iL8);
                return new pa(strL8, strL9, oaVar, zY4);
            case 8:
                int iL9 = cf.e1.L(parcel);
                ArrayList arrayListP = null;
                while (parcel.dataPosition() < iL9) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 2) {
                        cf.e1.H(parcel, i17);
                    } else {
                        arrayListP = cf.e1.p(parcel, i17, pa.CREATOR);
                    }
                }
                cf.e1.t(parcel, iL9);
                return new qa(arrayListP);
            default:
                int iL10 = cf.e1.L(parcel);
                int iB6 = 0;
                int iB7 = 0;
                while (parcel.dataPosition() < iL10) {
                    int i18 = parcel.readInt();
                    char c14 = (char) i18;
                    if (c14 == 1) {
                        iB6 = cf.e1.B(parcel, i18);
                    } else if (c14 != 2) {
                        cf.e1.H(parcel, i18);
                    } else {
                        iB7 = cf.e1.B(parcel, i18);
                    }
                }
                cf.e1.t(parcel, iL10);
                return new ra(iB6, iB7);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f17145a) {
            case 0:
                return new d7[i4];
            case 1:
                return new f7[i4];
            case 2:
                return new ka[i4];
            case 3:
                return new la[i4];
            case 4:
                return new ma[i4];
            case 5:
                return new na[i4];
            case 6:
                return new oa[i4];
            case 7:
                return new pa[i4];
            case 8:
                return new qa[i4];
            default:
                return new ra[i4];
        }
    }
}
