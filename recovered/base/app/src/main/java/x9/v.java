package x9;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35774a;

    public /* synthetic */ v(int i4) {
        this.f35774a = i4;
    }

    public static void a(u uVar, Parcel parcel, int i4) {
        String str = uVar.f35758a;
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, str);
        cf.g1.C(parcel, 3, uVar.f35759b, i4);
        cf.g1.D(parcel, 4, uVar.f35760c);
        long j = uVar.f35761d;
        cf.g1.J(parcel, 5, 8);
        parcel.writeLong(j);
        long j10 = uVar.f35762e;
        cf.g1.J(parcel, 6, 8);
        parcel.writeLong(j10);
        cf.g1.L(parcel, iK);
    }

    public static void b(c4 c4Var, Parcel parcel) {
        int i4 = c4Var.f35414a;
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(i4);
        cf.g1.D(parcel, 2, c4Var.f35415b);
        long j = c4Var.f35416c;
        cf.g1.J(parcel, 3, 8);
        parcel.writeLong(j);
        cf.g1.B(parcel, 4, c4Var.f35417d);
        cf.g1.D(parcel, 6, c4Var.f35418e);
        cf.g1.D(parcel, 7, c4Var.f35419f);
        Double d10 = c4Var.C;
        if (d10 != null) {
            cf.g1.J(parcel, 8, 8);
            parcel.writeDouble(d10.doubleValue());
        }
        cf.g1.L(parcel, iK);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f35774a) {
            case 0:
                int iL = cf.e1.L(parcel);
                long jC = 0;
                long jC2 = 0;
                String strL = null;
                t tVar = null;
                String strL2 = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 2) {
                        strL = cf.e1.l(parcel, i4);
                    } else if (c10 == 3) {
                        tVar = (t) cf.e1.k(parcel, i4, t.CREATOR);
                    } else if (c10 == 4) {
                        strL2 = cf.e1.l(parcel, i4);
                    } else if (c10 == 5) {
                        jC = cf.e1.C(parcel, i4);
                    } else if (c10 != 6) {
                        cf.e1.H(parcel, i4);
                    } else {
                        jC2 = cf.e1.C(parcel, i4);
                    }
                }
                cf.e1.t(parcel, iL);
                return new u(strL, tVar, strL2, jC, jC2);
            case 1:
                int iL2 = cf.e1.L(parcel);
                int iB = 0;
                long jC3 = 0;
                String strL3 = null;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    char c11 = (char) i10;
                    if (c11 == 1) {
                        strL3 = cf.e1.l(parcel, i10);
                    } else if (c11 == 2) {
                        jC3 = cf.e1.C(parcel, i10);
                    } else if (c11 != 3) {
                        cf.e1.H(parcel, i10);
                    } else {
                        iB = cf.e1.B(parcel, i10);
                    }
                }
                cf.e1.t(parcel, iL2);
                return new o3(strL3, jC3, iB);
            case 2:
                int iL3 = cf.e1.L(parcel);
                byte[] bArrF = null;
                String strL4 = null;
                Bundle bundleE = null;
                String strL5 = null;
                long jC4 = 0;
                long jC5 = 0;
                int iB2 = 0;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            jC4 = cf.e1.C(parcel, i11);
                            break;
                        case 2:
                            bArrF = cf.e1.f(parcel, i11);
                            break;
                        case 3:
                            strL4 = cf.e1.l(parcel, i11);
                            break;
                        case 4:
                            bundleE = cf.e1.e(parcel, i11);
                            break;
                        case 5:
                            iB2 = cf.e1.B(parcel, i11);
                            break;
                        case 6:
                            jC5 = cf.e1.C(parcel, i11);
                            break;
                        case 7:
                            strL5 = cf.e1.l(parcel, i11);
                            break;
                        default:
                            cf.e1.H(parcel, i11);
                            break;
                    }
                }
                cf.e1.t(parcel, iL3);
                return new r3(jC4, bArrF, strL4, bundleE, iB2, jC5, strL5);
            case 3:
                int iL4 = cf.e1.L(parcel);
                ArrayList arrayListJ = null;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        cf.e1.H(parcel, i12);
                    } else {
                        arrayListJ = cf.e1.j(parcel, i12);
                    }
                }
                cf.e1.t(parcel, iL4);
                return new s3(arrayListJ);
            case 4:
                int iL5 = cf.e1.L(parcel);
                ArrayList arrayListP = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        cf.e1.H(parcel, i13);
                    } else {
                        arrayListP = cf.e1.p(parcel, i13, r3.CREATOR);
                    }
                }
                cf.e1.t(parcel, iL5);
                return new t3(arrayListP);
            case 5:
                int iL6 = cf.e1.L(parcel);
                String strL6 = null;
                Long lD = null;
                Float fValueOf = null;
                String strL7 = null;
                String strL8 = null;
                Double dValueOf = null;
                long jC6 = 0;
                int iB3 = 0;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iB3 = cf.e1.B(parcel, i14);
                            break;
                        case 2:
                            strL6 = cf.e1.l(parcel, i14);
                            break;
                        case 3:
                            jC6 = cf.e1.C(parcel, i14);
                            break;
                        case 4:
                            lD = cf.e1.D(parcel, i14);
                            break;
                        case 5:
                            int iE = cf.e1.E(parcel, i14);
                            if (iE != 0) {
                                cf.e1.O(parcel, iE, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            } else {
                                fValueOf = null;
                            }
                            break;
                        case 6:
                            strL7 = cf.e1.l(parcel, i14);
                            break;
                        case 7:
                            strL8 = cf.e1.l(parcel, i14);
                            break;
                        case '\b':
                            int iE2 = cf.e1.E(parcel, i14);
                            if (iE2 != 0) {
                                cf.e1.O(parcel, iE2, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            } else {
                                dValueOf = null;
                            }
                            break;
                        default:
                            cf.e1.H(parcel, i14);
                            break;
                    }
                }
                cf.e1.t(parcel, iL6);
                return new c4(iB3, strL6, jC6, lD, fValueOf, strL7, strL8, dValueOf);
            case 6:
                int iL7 = cf.e1.L(parcel);
                long jC7 = 0;
                long jC8 = 0;
                long jC9 = 0;
                long jC10 = 0;
                long jC11 = 0;
                long jC12 = 0;
                long jC13 = 0;
                long jC14 = 0;
                boolean zY = false;
                int iB4 = 0;
                boolean zY2 = false;
                boolean zY3 = false;
                int iB5 = 0;
                int iB6 = 0;
                String strL9 = "";
                String strL10 = strL9;
                String strL11 = strL10;
                String strL12 = strL11;
                String strL13 = null;
                String strL14 = null;
                String strL15 = null;
                String strL16 = null;
                String strL17 = null;
                String strL18 = null;
                Boolean boolZ = null;
                ArrayList arrayListN = null;
                String strL19 = null;
                String strL20 = null;
                int iB7 = 100;
                boolean zY4 = true;
                boolean zY5 = true;
                long jC15 = -2147483648L;
                while (parcel.dataPosition() < iL7) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 2:
                            strL13 = cf.e1.l(parcel, i15);
                            break;
                        case 3:
                            strL14 = cf.e1.l(parcel, i15);
                            break;
                        case 4:
                            strL15 = cf.e1.l(parcel, i15);
                            break;
                        case 5:
                            strL16 = cf.e1.l(parcel, i15);
                            break;
                        case 6:
                            jC7 = cf.e1.C(parcel, i15);
                            break;
                        case 7:
                            jC8 = cf.e1.C(parcel, i15);
                            break;
                        case '\b':
                            strL17 = cf.e1.l(parcel, i15);
                            break;
                        case '\t':
                            zY4 = cf.e1.y(parcel, i15);
                            break;
                        case '\n':
                            zY = cf.e1.y(parcel, i15);
                            break;
                        case 11:
                            jC15 = cf.e1.C(parcel, i15);
                            break;
                        case '\f':
                            strL18 = cf.e1.l(parcel, i15);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            cf.e1.H(parcel, i15);
                            break;
                        case 14:
                            jC9 = cf.e1.C(parcel, i15);
                            break;
                        case 15:
                            iB4 = cf.e1.B(parcel, i15);
                            break;
                        case 16:
                            zY5 = cf.e1.y(parcel, i15);
                            break;
                        case 18:
                            zY2 = cf.e1.y(parcel, i15);
                            break;
                        case 21:
                            boolZ = cf.e1.z(parcel, i15);
                            break;
                        case 22:
                            jC10 = cf.e1.C(parcel, i15);
                            break;
                        case 23:
                            arrayListN = cf.e1.n(parcel, i15);
                            break;
                        case 25:
                            strL9 = cf.e1.l(parcel, i15);
                            break;
                        case 26:
                            strL10 = cf.e1.l(parcel, i15);
                            break;
                        case 27:
                            strL19 = cf.e1.l(parcel, i15);
                            break;
                        case 28:
                            zY3 = cf.e1.y(parcel, i15);
                            break;
                        case 29:
                            jC11 = cf.e1.C(parcel, i15);
                            break;
                        case 30:
                            iB7 = cf.e1.B(parcel, i15);
                            break;
                        case 31:
                            strL11 = cf.e1.l(parcel, i15);
                            break;
                        case ' ':
                            iB5 = cf.e1.B(parcel, i15);
                            break;
                        case '\"':
                            jC12 = cf.e1.C(parcel, i15);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                            strL20 = cf.e1.l(parcel, i15);
                            break;
                        case '$':
                            strL12 = cf.e1.l(parcel, i15);
                            break;
                        case '%':
                            jC13 = cf.e1.C(parcel, i15);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                            iB6 = cf.e1.B(parcel, i15);
                            break;
                        case '\'':
                            jC14 = cf.e1.C(parcel, i15);
                            break;
                    }
                }
                cf.e1.t(parcel, iL7);
                return new g4(strL13, strL14, strL15, strL16, jC7, jC8, strL17, zY4, zY, jC15, strL18, jC9, iB4, zY5, zY2, boolZ, jC10, arrayListN, strL9, strL10, strL19, zY3, jC11, iB7, strL11, iB5, jC12, strL20, strL12, jC13, iB6, jC14);
            case 7:
                int iL8 = cf.e1.L(parcel);
                String strL21 = null;
                String strL22 = null;
                String strL23 = null;
                String strL24 = null;
                String strL25 = null;
                String strL26 = null;
                String strL27 = null;
                Intent intent = null;
                IBinder iBinderA = null;
                Bundle bundleE2 = null;
                boolean zY6 = false;
                while (parcel.dataPosition() < iL8) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 2:
                            strL21 = cf.e1.l(parcel, i16);
                            break;
                        case 3:
                            strL22 = cf.e1.l(parcel, i16);
                            break;
                        case 4:
                            strL23 = cf.e1.l(parcel, i16);
                            break;
                        case 5:
                            strL24 = cf.e1.l(parcel, i16);
                            break;
                        case 6:
                            strL25 = cf.e1.l(parcel, i16);
                            break;
                        case 7:
                            strL26 = cf.e1.l(parcel, i16);
                            break;
                        case '\b':
                            strL27 = cf.e1.l(parcel, i16);
                            break;
                        case '\t':
                            intent = (Intent) cf.e1.k(parcel, i16, Intent.CREATOR);
                            break;
                        case '\n':
                            iBinderA = cf.e1.A(parcel, i16);
                            break;
                        case 11:
                            zY6 = cf.e1.y(parcel, i16);
                            break;
                        case '\f':
                            bundleE2 = cf.e1.e(parcel, i16);
                            break;
                        default:
                            cf.e1.H(parcel, i16);
                            break;
                    }
                }
                cf.e1.t(parcel, iL8);
                return new y7.e(strL21, strL22, strL23, strL24, strL25, strL26, strL27, intent, iBinderA, zY6, bundleE2);
            case 8:
                int iL9 = cf.e1.L(parcel);
                long jC16 = 0;
                boolean zY7 = false;
                int iB8 = 0;
                int iB9 = 0;
                boolean zY8 = false;
                y7.e eVar = null;
                IBinder iBinderA2 = null;
                IBinder iBinderA3 = null;
                IBinder iBinderA4 = null;
                IBinder iBinderA5 = null;
                String strL28 = null;
                String strL29 = null;
                IBinder iBinderA6 = null;
                String strL30 = null;
                a8.a aVar = null;
                String strL31 = null;
                u7.f fVar = null;
                IBinder iBinderA7 = null;
                String strL32 = null;
                String strL33 = null;
                String strL34 = null;
                IBinder iBinderA8 = null;
                IBinder iBinderA9 = null;
                IBinder iBinderA10 = null;
                while (parcel.dataPosition() < iL9) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            eVar = (y7.e) cf.e1.k(parcel, i17, y7.e.CREATOR);
                            break;
                        case 3:
                            iBinderA2 = cf.e1.A(parcel, i17);
                            break;
                        case 4:
                            iBinderA3 = cf.e1.A(parcel, i17);
                            break;
                        case 5:
                            iBinderA4 = cf.e1.A(parcel, i17);
                            break;
                        case 6:
                            iBinderA5 = cf.e1.A(parcel, i17);
                            break;
                        case 7:
                            strL28 = cf.e1.l(parcel, i17);
                            break;
                        case '\b':
                            zY7 = cf.e1.y(parcel, i17);
                            break;
                        case '\t':
                            strL29 = cf.e1.l(parcel, i17);
                            break;
                        case '\n':
                            iBinderA6 = cf.e1.A(parcel, i17);
                            break;
                        case 11:
                            iB8 = cf.e1.B(parcel, i17);
                            break;
                        case '\f':
                            iB9 = cf.e1.B(parcel, i17);
                            break;
                        case '\r':
                            strL30 = cf.e1.l(parcel, i17);
                            break;
                        case 14:
                            aVar = (a8.a) cf.e1.k(parcel, i17, a8.a.CREATOR);
                            break;
                        case 15:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        default:
                            cf.e1.H(parcel, i17);
                            break;
                        case 16:
                            strL31 = cf.e1.l(parcel, i17);
                            break;
                        case 17:
                            fVar = (u7.f) cf.e1.k(parcel, i17, u7.f.CREATOR);
                            break;
                        case 18:
                            iBinderA7 = cf.e1.A(parcel, i17);
                            break;
                        case 19:
                            strL32 = cf.e1.l(parcel, i17);
                            break;
                        case 24:
                            strL33 = cf.e1.l(parcel, i17);
                            break;
                        case 25:
                            strL34 = cf.e1.l(parcel, i17);
                            break;
                        case 26:
                            iBinderA8 = cf.e1.A(parcel, i17);
                            break;
                        case 27:
                            iBinderA9 = cf.e1.A(parcel, i17);
                            break;
                        case 28:
                            iBinderA10 = cf.e1.A(parcel, i17);
                            break;
                        case 29:
                            zY8 = cf.e1.y(parcel, i17);
                            break;
                        case 30:
                            jC16 = cf.e1.C(parcel, i17);
                            break;
                    }
                }
                cf.e1.t(parcel, iL9);
                return new AdOverlayInfoParcel(eVar, iBinderA2, iBinderA3, iBinderA4, iBinderA5, strL28, zY7, strL29, iBinderA6, iB8, iB9, strL30, aVar, strL31, fVar, iBinderA7, strL32, strL33, strL34, iBinderA8, iBinderA9, iBinderA10, zY8, jC16);
            case 9:
                int iL10 = cf.e1.L(parcel);
                int iB10 = 0;
                String strL35 = null;
                while (parcel.dataPosition() < iL10) {
                    int i18 = parcel.readInt();
                    char c12 = (char) i18;
                    if (c12 == 1) {
                        strL35 = cf.e1.l(parcel, i18);
                    } else if (c12 != 2) {
                        cf.e1.H(parcel, i18);
                    } else {
                        iB10 = cf.e1.B(parcel, i18);
                    }
                }
                cf.e1.t(parcel, iL10);
                return new z7.m(strL35, iB10);
            case 10:
                int iL11 = cf.e1.L(parcel);
                String strL36 = null;
                while (parcel.dataPosition() < iL11) {
                    int i19 = parcel.readInt();
                    if (((char) i19) != 1) {
                        cf.e1.H(parcel, i19);
                    } else {
                        strL36 = cf.e1.l(parcel, i19);
                    }
                }
                cf.e1.t(parcel, iL11);
                return new za.l(strL36);
            case 11:
                int iL12 = cf.e1.L(parcel);
                String strL37 = null;
                String strL38 = null;
                while (parcel.dataPosition() < iL12) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 1) {
                        strL37 = cf.e1.l(parcel, i20);
                    } else if (c13 != 2) {
                        cf.e1.H(parcel, i20);
                    } else {
                        strL38 = cf.e1.l(parcel, i20);
                    }
                }
                cf.e1.t(parcel, iL12);
                return new za.m(strL37, strL38);
            case 12:
                int iL13 = cf.e1.L(parcel);
                String strL39 = null;
                String strL40 = null;
                String strL41 = null;
                while (parcel.dataPosition() < iL13) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 1) {
                        strL39 = cf.e1.l(parcel, i21);
                    } else if (c14 == 2) {
                        strL40 = cf.e1.l(parcel, i21);
                    } else if (c14 != 3) {
                        cf.e1.H(parcel, i21);
                    } else {
                        strL41 = cf.e1.l(parcel, i21);
                    }
                }
                cf.e1.t(parcel, iL13);
                return new za.y(strL39, strL40, strL41);
            case 13:
                int iL14 = cf.e1.L(parcel);
                String strL42 = null;
                String strL43 = null;
                String strL44 = null;
                String strL45 = null;
                boolean zY9 = false;
                while (parcel.dataPosition() < iL14) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 1) {
                        strL42 = cf.e1.l(parcel, i22);
                    } else if (c15 == 2) {
                        strL43 = cf.e1.l(parcel, i22);
                    } else if (c15 == 4) {
                        strL44 = cf.e1.l(parcel, i22);
                    } else if (c15 == 5) {
                        zY9 = cf.e1.y(parcel, i22);
                    } else if (c15 != 6) {
                        cf.e1.H(parcel, i22);
                    } else {
                        strL45 = cf.e1.l(parcel, i22);
                    }
                }
                cf.e1.t(parcel, iL14);
                return new za.o(strL42, strL43, strL44, strL45, zY9);
            case 14:
                int iL15 = cf.e1.L(parcel);
                String strL46 = null;
                String strL47 = null;
                String strL48 = null;
                long jC17 = 0;
                while (parcel.dataPosition() < iL15) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        strL46 = cf.e1.l(parcel, i23);
                    } else if (c16 == 2) {
                        strL47 = cf.e1.l(parcel, i23);
                    } else if (c16 == 3) {
                        jC17 = cf.e1.C(parcel, i23);
                    } else if (c16 != 4) {
                        cf.e1.H(parcel, i23);
                    } else {
                        strL48 = cf.e1.l(parcel, i23);
                    }
                }
                cf.e1.t(parcel, iL15);
                return new za.p(jC17, strL46, strL47, strL48);
            case 15:
                int iL16 = cf.e1.L(parcel);
                String strL49 = null;
                while (parcel.dataPosition() < iL16) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 1) {
                        cf.e1.H(parcel, i24);
                    } else {
                        strL49 = cf.e1.l(parcel, i24);
                    }
                }
                cf.e1.t(parcel, iL16);
                return new za.q(strL49);
            case 16:
                int iL17 = cf.e1.L(parcel);
                String strL50 = null;
                String strL51 = null;
                com.google.android.gms.internal.p000firebaseauthapi.x0 x0Var = null;
                long jC18 = 0;
                while (parcel.dataPosition() < iL17) {
                    int i25 = parcel.readInt();
                    char c17 = (char) i25;
                    if (c17 == 1) {
                        strL50 = cf.e1.l(parcel, i25);
                    } else if (c17 == 2) {
                        strL51 = cf.e1.l(parcel, i25);
                    } else if (c17 == 3) {
                        jC18 = cf.e1.C(parcel, i25);
                    } else if (c17 != 4) {
                        cf.e1.H(parcel, i25);
                    } else {
                        x0Var = (com.google.android.gms.internal.p000firebaseauthapi.x0) cf.e1.k(parcel, i25, com.google.android.gms.internal.p000firebaseauthapi.x0.CREATOR);
                    }
                }
                cf.e1.t(parcel, iL17);
                return new za.r(strL50, strL51, jC18, x0Var);
            case 17:
                int iL18 = cf.e1.L(parcel);
                String strL52 = null;
                String strL53 = null;
                while (parcel.dataPosition() < iL18) {
                    int i26 = parcel.readInt();
                    char c18 = (char) i26;
                    if (c18 == 1) {
                        strL52 = cf.e1.l(parcel, i26);
                    } else if (c18 != 2) {
                        cf.e1.H(parcel, i26);
                    } else {
                        strL53 = cf.e1.l(parcel, i26);
                    }
                }
                cf.e1.t(parcel, iL18);
                return new za.s(strL52, strL53);
            case 18:
                int iL19 = cf.e1.L(parcel);
                String strL54 = null;
                boolean zY10 = false;
                boolean zY11 = false;
                String strL55 = null;
                while (parcel.dataPosition() < iL19) {
                    int i27 = parcel.readInt();
                    char c19 = (char) i27;
                    if (c19 == 2) {
                        strL54 = cf.e1.l(parcel, i27);
                    } else if (c19 == 3) {
                        strL55 = cf.e1.l(parcel, i27);
                    } else if (c19 == 4) {
                        zY10 = cf.e1.y(parcel, i27);
                    } else if (c19 != 5) {
                        cf.e1.H(parcel, i27);
                    } else {
                        zY11 = cf.e1.y(parcel, i27);
                    }
                }
                cf.e1.t(parcel, iL19);
                return new za.u(strL54, strL55, zY10, zY11);
            case 19:
                int iL20 = cf.e1.L(parcel);
                String strL56 = null;
                String strL57 = null;
                String strL58 = null;
                String strL59 = null;
                String strL60 = null;
                String strL61 = null;
                String strL62 = null;
                String strL63 = null;
                boolean zY12 = false;
                boolean zY13 = false;
                int iB11 = 0;
                while (parcel.dataPosition() < iL20) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            strL56 = cf.e1.l(parcel, i28);
                            break;
                        case 2:
                            strL57 = cf.e1.l(parcel, i28);
                            break;
                        case 3:
                            strL58 = cf.e1.l(parcel, i28);
                            break;
                        case 4:
                            strL59 = cf.e1.l(parcel, i28);
                            break;
                        case 5:
                            zY12 = cf.e1.y(parcel, i28);
                            break;
                        case 6:
                            strL60 = cf.e1.l(parcel, i28);
                            break;
                        case 7:
                            zY13 = cf.e1.y(parcel, i28);
                            break;
                        case '\b':
                            strL61 = cf.e1.l(parcel, i28);
                            break;
                        case '\t':
                            iB11 = cf.e1.B(parcel, i28);
                            break;
                        case '\n':
                            strL62 = cf.e1.l(parcel, i28);
                            break;
                        case 11:
                            strL63 = cf.e1.l(parcel, i28);
                            break;
                        default:
                            cf.e1.H(parcel, i28);
                            break;
                    }
                }
                cf.e1.t(parcel, iL20);
                return new za.a(strL56, strL57, strL58, strL59, zY12, strL60, zY13, strL61, iB11, strL62, strL63);
            case 20:
                int iL21 = cf.e1.L(parcel);
                String strL64 = null;
                String strL65 = null;
                String strL66 = null;
                com.google.android.gms.internal.p000firebaseauthapi.y0 y0Var = null;
                String strL67 = null;
                String strL68 = null;
                String strL69 = null;
                while (parcel.dataPosition() < iL21) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            strL64 = cf.e1.l(parcel, i29);
                            break;
                        case 2:
                            strL65 = cf.e1.l(parcel, i29);
                            break;
                        case 3:
                            strL66 = cf.e1.l(parcel, i29);
                            break;
                        case 4:
                            y0Var = (com.google.android.gms.internal.p000firebaseauthapi.y0) cf.e1.k(parcel, i29, com.google.android.gms.internal.p000firebaseauthapi.y0.CREATOR);
                            break;
                        case 5:
                            strL67 = cf.e1.l(parcel, i29);
                            break;
                        case 6:
                            strL68 = cf.e1.l(parcel, i29);
                            break;
                        case 7:
                            strL69 = cf.e1.l(parcel, i29);
                            break;
                        default:
                            cf.e1.H(parcel, i29);
                            break;
                    }
                }
                cf.e1.t(parcel, iL21);
                return new za.z(strL64, strL65, strL66, y0Var, strL67, strL68, strL69);
            case 21:
                int iL22 = cf.e1.L(parcel);
                String strL70 = null;
                String strL71 = null;
                String strL72 = null;
                String strL73 = null;
                boolean zY14 = false;
                while (parcel.dataPosition() < iL22) {
                    int i30 = parcel.readInt();
                    char c20 = (char) i30;
                    if (c20 == 1) {
                        strL70 = cf.e1.l(parcel, i30);
                    } else if (c20 == 2) {
                        strL71 = cf.e1.l(parcel, i30);
                    } else if (c20 == 3) {
                        strL72 = cf.e1.l(parcel, i30);
                    } else if (c20 == 4) {
                        strL73 = cf.e1.l(parcel, i30);
                    } else if (c20 != 5) {
                        cf.e1.H(parcel, i30);
                    } else {
                        zY14 = cf.e1.y(parcel, i30);
                    }
                }
                cf.e1.t(parcel, iL22);
                return new za.c(strL70, strL71, strL72, strL73, zY14);
            default:
                int iL23 = cf.e1.L(parcel);
                String strL74 = null;
                while (parcel.dataPosition() < iL23) {
                    int i31 = parcel.readInt();
                    if (((char) i31) != 1) {
                        cf.e1.H(parcel, i31);
                    } else {
                        strL74 = cf.e1.l(parcel, i31);
                    }
                }
                cf.e1.t(parcel, iL23);
                return new za.d(strL74);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f35774a) {
            case 0:
                return new u[i4];
            case 1:
                return new o3[i4];
            case 2:
                return new r3[i4];
            case 3:
                return new s3[i4];
            case 4:
                return new t3[i4];
            case 5:
                return new c4[i4];
            case 6:
                return new g4[i4];
            case 7:
                return new y7.e[i4];
            case 8:
                return new AdOverlayInfoParcel[i4];
            case 9:
                return new z7.m[i4];
            case 10:
                return new za.l[i4];
            case 11:
                return new za.m[i4];
            case 12:
                return new za.y[i4];
            case 13:
                return new za.o[i4];
            case 14:
                return new za.p[i4];
            case 15:
                return new za.q[i4];
            case 16:
                return new za.r[i4];
            case 17:
                return new za.s[i4];
            case 18:
                return new za.u[i4];
            case 19:
                return new za.a[i4];
            case 20:
                return new za.z[i4];
            case 21:
                return new za.c[i4];
            default:
                return new za.d[i4];
        }
    }
}
