package v7;

import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34113a;

    public /* synthetic */ i1(int i4) {
        this.f34113a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f34113a) {
            case 0:
                int iL = cf.e1.L(parcel);
                String strL = null;
                String strL2 = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 1) {
                        strL = cf.e1.l(parcel, i4);
                    } else if (c10 != 2) {
                        cf.e1.H(parcel, i4);
                    } else {
                        strL2 = cf.e1.l(parcel, i4);
                    }
                }
                cf.e1.t(parcel, iL);
                return new o0(strL, strL2);
            case 1:
                int iL2 = cf.e1.L(parcel);
                int iB = 0;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 2) {
                        cf.e1.H(parcel, i10);
                    } else {
                        iB = cf.e1.B(parcel, i10);
                    }
                }
                cf.e1.t(parcel, iL2);
                return new c2(iB);
            case 2:
                int iL3 = cf.e1.L(parcel);
                String strL3 = null;
                String strL4 = null;
                z1 z1Var = null;
                IBinder iBinderA = null;
                int iB2 = 0;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    char c11 = (char) i11;
                    if (c11 == 1) {
                        iB2 = cf.e1.B(parcel, i11);
                    } else if (c11 == 2) {
                        strL3 = cf.e1.l(parcel, i11);
                    } else if (c11 == 3) {
                        strL4 = cf.e1.l(parcel, i11);
                    } else if (c11 == 4) {
                        z1Var = (z1) cf.e1.k(parcel, i11, z1.CREATOR);
                    } else if (c11 != 5) {
                        cf.e1.H(parcel, i11);
                    } else {
                        iBinderA = cf.e1.A(parcel, i11);
                    }
                }
                cf.e1.t(parcel, iL3);
                return new z1(iB2, strL3, strL4, z1Var, iBinderA);
            case 3:
                int iL4 = cf.e1.L(parcel);
                String strL5 = null;
                int iB3 = 0;
                int iB4 = 0;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    char c12 = (char) i12;
                    if (c12 == 1) {
                        iB3 = cf.e1.B(parcel, i12);
                    } else if (c12 == 2) {
                        iB4 = cf.e1.B(parcel, i12);
                    } else if (c12 != 3) {
                        cf.e1.H(parcel, i12);
                    } else {
                        strL5 = cf.e1.l(parcel, i12);
                    }
                }
                cf.e1.t(parcel, iL4);
                return new n2(iB3, iB4, strL5);
            case 4:
                int iL5 = cf.e1.L(parcel);
                int iB5 = 0;
                int iB6 = 0;
                boolean zY = false;
                String strL6 = null;
                b3 b3Var = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    char c13 = (char) i13;
                    if (c13 == 1) {
                        strL6 = cf.e1.l(parcel, i13);
                    } else if (c13 == 2) {
                        iB5 = cf.e1.B(parcel, i13);
                    } else if (c13 == 3) {
                        b3Var = (b3) cf.e1.k(parcel, i13, b3.CREATOR);
                    } else if (c13 == 4) {
                        iB6 = cf.e1.B(parcel, i13);
                    } else if (c13 != 5) {
                        cf.e1.H(parcel, i13);
                    } else {
                        zY = cf.e1.y(parcel, i13);
                    }
                }
                cf.e1.t(parcel, iL5);
                return new v2(strL6, iB5, b3Var, iB6, zY);
            case 5:
                int iL6 = cf.e1.L(parcel);
                int iB7 = 0;
                int iB8 = 0;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    char c14 = (char) i14;
                    if (c14 == 1) {
                        iB7 = cf.e1.B(parcel, i14);
                    } else if (c14 != 2) {
                        cf.e1.H(parcel, i14);
                    } else {
                        iB8 = cf.e1.B(parcel, i14);
                    }
                }
                cf.e1.t(parcel, iL6);
                return new w2(iB7, iB8);
            case 6:
                int iL7 = cf.e1.L(parcel);
                String strL7 = null;
                while (parcel.dataPosition() < iL7) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 15) {
                        cf.e1.H(parcel, i15);
                    } else {
                        strL7 = cf.e1.l(parcel, i15);
                    }
                }
                cf.e1.t(parcel, iL7);
                return new x2(strL7);
            case 7:
                int iL8 = cf.e1.L(parcel);
                boolean zY2 = false;
                boolean zY3 = false;
                boolean zY4 = false;
                while (parcel.dataPosition() < iL8) {
                    int i16 = parcel.readInt();
                    char c15 = (char) i16;
                    if (c15 == 2) {
                        zY2 = cf.e1.y(parcel, i16);
                    } else if (c15 == 3) {
                        zY3 = cf.e1.y(parcel, i16);
                    } else if (c15 != 4) {
                        cf.e1.H(parcel, i16);
                    } else {
                        zY4 = cf.e1.y(parcel, i16);
                    }
                }
                cf.e1.t(parcel, iL8);
                return new y2(zY2, zY3, zY4);
            case 8:
                int iL9 = cf.e1.L(parcel);
                int iB9 = 0;
                int iB10 = 0;
                boolean zY5 = false;
                int iB11 = 0;
                boolean zY6 = false;
                boolean zY7 = false;
                int iB12 = 0;
                int iB13 = 0;
                int iB14 = 0;
                int iB15 = 0;
                long jC = 0;
                long jC2 = 0;
                long jC3 = 0;
                Bundle bundleE = null;
                ArrayList arrayListN = null;
                String strL8 = null;
                x2 x2Var = null;
                Location location = null;
                String strL9 = null;
                Bundle bundleE2 = null;
                Bundle bundleE3 = null;
                ArrayList arrayListN2 = null;
                String strL10 = null;
                String strL11 = null;
                o0 o0Var = null;
                String strL12 = null;
                ArrayList arrayListN3 = null;
                String strL13 = null;
                while (parcel.dataPosition() < iL9) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            iB9 = cf.e1.B(parcel, i17);
                            break;
                        case 2:
                            jC = cf.e1.C(parcel, i17);
                            break;
                        case 3:
                            bundleE = cf.e1.e(parcel, i17);
                            break;
                        case 4:
                            iB10 = cf.e1.B(parcel, i17);
                            break;
                        case 5:
                            arrayListN = cf.e1.n(parcel, i17);
                            break;
                        case 6:
                            zY5 = cf.e1.y(parcel, i17);
                            break;
                        case 7:
                            iB11 = cf.e1.B(parcel, i17);
                            break;
                        case '\b':
                            zY6 = cf.e1.y(parcel, i17);
                            break;
                        case '\t':
                            strL8 = cf.e1.l(parcel, i17);
                            break;
                        case '\n':
                            x2Var = (x2) cf.e1.k(parcel, i17, x2.CREATOR);
                            break;
                        case 11:
                            location = (Location) cf.e1.k(parcel, i17, Location.CREATOR);
                            break;
                        case '\f':
                            strL9 = cf.e1.l(parcel, i17);
                            break;
                        case '\r':
                            bundleE2 = cf.e1.e(parcel, i17);
                            break;
                        case 14:
                            bundleE3 = cf.e1.e(parcel, i17);
                            break;
                        case 15:
                            arrayListN2 = cf.e1.n(parcel, i17);
                            break;
                        case 16:
                            strL10 = cf.e1.l(parcel, i17);
                            break;
                        case 17:
                            strL11 = cf.e1.l(parcel, i17);
                            break;
                        case 18:
                            zY7 = cf.e1.y(parcel, i17);
                            break;
                        case 19:
                            o0Var = (o0) cf.e1.k(parcel, i17, o0.CREATOR);
                            break;
                        case 20:
                            iB12 = cf.e1.B(parcel, i17);
                            break;
                        case 21:
                            strL12 = cf.e1.l(parcel, i17);
                            break;
                        case 22:
                            arrayListN3 = cf.e1.n(parcel, i17);
                            break;
                        case 23:
                            iB13 = cf.e1.B(parcel, i17);
                            break;
                        case 24:
                            strL13 = cf.e1.l(parcel, i17);
                            break;
                        case 25:
                            iB14 = cf.e1.B(parcel, i17);
                            break;
                        case 26:
                            jC2 = cf.e1.C(parcel, i17);
                            break;
                        case 27:
                            jC3 = cf.e1.C(parcel, i17);
                            break;
                        case 28:
                            iB15 = cf.e1.B(parcel, i17);
                            break;
                        default:
                            cf.e1.H(parcel, i17);
                            break;
                    }
                }
                cf.e1.t(parcel, iL9);
                return new b3(iB9, jC, bundleE, iB10, arrayListN, zY5, iB11, zY6, strL8, x2Var, location, strL9, bundleE2, bundleE3, arrayListN2, strL10, strL11, zY7, o0Var, iB12, strL12, arrayListN3, iB13, strL13, iB14, jC2, jC3, iB15);
            case 9:
                int iL10 = cf.e1.L(parcel);
                int iB16 = 0;
                int iB17 = 0;
                boolean zY8 = false;
                int iB18 = 0;
                int iB19 = 0;
                boolean zY9 = false;
                boolean zY10 = false;
                boolean zY11 = false;
                boolean zY12 = false;
                boolean zY13 = false;
                boolean zY14 = false;
                boolean zY15 = false;
                boolean zY16 = false;
                boolean zY17 = false;
                String strL14 = null;
                e3[] e3VarArr = null;
                while (parcel.dataPosition() < iL10) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 2:
                            strL14 = cf.e1.l(parcel, i18);
                            break;
                        case 3:
                            iB16 = cf.e1.B(parcel, i18);
                            break;
                        case 4:
                            iB17 = cf.e1.B(parcel, i18);
                            break;
                        case 5:
                            zY8 = cf.e1.y(parcel, i18);
                            break;
                        case 6:
                            iB18 = cf.e1.B(parcel, i18);
                            break;
                        case 7:
                            iB19 = cf.e1.B(parcel, i18);
                            break;
                        case '\b':
                            e3VarArr = (e3[]) cf.e1.o(parcel, i18, e3.CREATOR);
                            break;
                        case '\t':
                            zY9 = cf.e1.y(parcel, i18);
                            break;
                        case '\n':
                            zY10 = cf.e1.y(parcel, i18);
                            break;
                        case 11:
                            zY11 = cf.e1.y(parcel, i18);
                            break;
                        case '\f':
                            zY12 = cf.e1.y(parcel, i18);
                            break;
                        case '\r':
                            zY13 = cf.e1.y(parcel, i18);
                            break;
                        case 14:
                            zY14 = cf.e1.y(parcel, i18);
                            break;
                        case 15:
                            zY15 = cf.e1.y(parcel, i18);
                            break;
                        case 16:
                            zY16 = cf.e1.y(parcel, i18);
                            break;
                        case 17:
                            zY17 = cf.e1.y(parcel, i18);
                            break;
                        default:
                            cf.e1.H(parcel, i18);
                            break;
                    }
                }
                cf.e1.t(parcel, iL10);
                return new e3(strL14, iB16, iB17, zY8, iB18, iB19, e3VarArr, zY9, zY10, zY11, zY12, zY13, zY14, zY15, zY16, zY17);
            case 10:
                int iL11 = cf.e1.L(parcel);
                long jC4 = 0;
                String strL15 = null;
                int iB20 = 0;
                int iB21 = 0;
                while (parcel.dataPosition() < iL11) {
                    int i19 = parcel.readInt();
                    char c16 = (char) i19;
                    if (c16 == 1) {
                        iB20 = cf.e1.B(parcel, i19);
                    } else if (c16 == 2) {
                        iB21 = cf.e1.B(parcel, i19);
                    } else if (c16 == 3) {
                        strL15 = cf.e1.l(parcel, i19);
                    } else if (c16 != 4) {
                        cf.e1.H(parcel, i19);
                    } else {
                        jC4 = cf.e1.C(parcel, i19);
                    }
                }
                cf.e1.t(parcel, iL11);
                return new f3(iB20, iB21, jC4, strL15);
            case 11:
                int iL12 = cf.e1.L(parcel);
                String strL16 = null;
                z1 z1Var2 = null;
                Bundle bundleE4 = null;
                String strL17 = null;
                String strL18 = null;
                String strL19 = null;
                String strL20 = null;
                long jC5 = 0;
                while (parcel.dataPosition() < iL12) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 1:
                            strL16 = cf.e1.l(parcel, i20);
                            break;
                        case 2:
                            jC5 = cf.e1.C(parcel, i20);
                            break;
                        case 3:
                            z1Var2 = (z1) cf.e1.k(parcel, i20, z1.CREATOR);
                            break;
                        case 4:
                            bundleE4 = cf.e1.e(parcel, i20);
                            break;
                        case 5:
                            strL17 = cf.e1.l(parcel, i20);
                            break;
                        case 6:
                            strL18 = cf.e1.l(parcel, i20);
                            break;
                        case 7:
                            strL19 = cf.e1.l(parcel, i20);
                            break;
                        case '\b':
                            strL20 = cf.e1.l(parcel, i20);
                            break;
                        default:
                            cf.e1.H(parcel, i20);
                            break;
                    }
                }
                cf.e1.t(parcel, iL12);
                return new g3(strL16, jC5, z1Var2, bundleE4, strL17, strL18, strL19, strL20);
            default:
                int iL13 = cf.e1.L(parcel);
                int iB22 = 0;
                while (parcel.dataPosition() < iL13) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 2) {
                        cf.e1.H(parcel, i21);
                    } else {
                        iB22 = cf.e1.B(parcel, i21);
                    }
                }
                cf.e1.t(parcel, iL13);
                return new h3(iB22);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f34113a) {
            case 0:
                return new o0[i4];
            case 1:
                return new c2[i4];
            case 2:
                return new z1[i4];
            case 3:
                return new n2[i4];
            case 4:
                return new v2[i4];
            case 5:
                return new w2[i4];
            case 6:
                return new x2[i4];
            case 7:
                return new y2[i4];
            case 8:
                return new b3[i4];
            case 9:
                return new e3[i4];
            case 10:
                return new f3[i4];
            case 11:
                return new g3[i4];
            default:
                return new h3[i4];
        }
    }
}
