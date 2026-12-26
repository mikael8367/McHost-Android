package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hj implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8666a;

    public /* synthetic */ hj(int i4) {
        this.f8666a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f8666a) {
            case 0:
                int iL = cf.e1.L(parcel);
                boolean zY = false;
                boolean zY2 = false;
                boolean zY3 = false;
                long jC = 0;
                ParcelFileDescriptor parcelFileDescriptor = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 2) {
                        parcelFileDescriptor = (ParcelFileDescriptor) cf.e1.k(parcel, i4, ParcelFileDescriptor.CREATOR);
                    } else if (c10 == 3) {
                        zY = cf.e1.y(parcel, i4);
                    } else if (c10 == 4) {
                        zY2 = cf.e1.y(parcel, i4);
                    } else if (c10 == 5) {
                        jC = cf.e1.C(parcel, i4);
                    } else if (c10 != 6) {
                        cf.e1.H(parcel, i4);
                    } else {
                        zY3 = cf.e1.y(parcel, i4);
                    }
                }
                cf.e1.t(parcel, iL);
                return new gj(parcelFileDescriptor, zY, zY2, jC, zY3);
            case 1:
                int iL2 = cf.e1.L(parcel);
                boolean zY4 = false;
                int iB = 0;
                String strL = null;
                String strL2 = null;
                String strL3 = null;
                String strL4 = null;
                Bundle bundleE = null;
                String strL5 = null;
                long jC2 = 0;
                long jC3 = 0;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 2:
                            strL = cf.e1.l(parcel, i10);
                            break;
                        case 3:
                            jC2 = cf.e1.C(parcel, i10);
                            break;
                        case 4:
                            strL2 = cf.e1.l(parcel, i10);
                            break;
                        case 5:
                            strL3 = cf.e1.l(parcel, i10);
                            break;
                        case 6:
                            strL4 = cf.e1.l(parcel, i10);
                            break;
                        case 7:
                            bundleE = cf.e1.e(parcel, i10);
                            break;
                        case '\b':
                            zY4 = cf.e1.y(parcel, i10);
                            break;
                        case '\t':
                            jC3 = cf.e1.C(parcel, i10);
                            break;
                        case '\n':
                            strL5 = cf.e1.l(parcel, i10);
                            break;
                        case 11:
                            iB = cf.e1.B(parcel, i10);
                            break;
                        default:
                            cf.e1.H(parcel, i10);
                            break;
                    }
                }
                cf.e1.t(parcel, iL2);
                return new jj(strL, jC2, strL2, strL3, strL4, bundleE, zY4, jC3, strL5, iB);
            case 2:
                int iL3 = cf.e1.L(parcel);
                int iB2 = 0;
                boolean zY5 = false;
                int iB3 = 0;
                boolean zY6 = false;
                int iB4 = 0;
                boolean zY7 = false;
                int iB5 = 0;
                int iB6 = 0;
                boolean zY8 = false;
                int iB7 = 0;
                v7.y2 y2Var = null;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iB2 = cf.e1.B(parcel, i11);
                            break;
                        case 2:
                            zY5 = cf.e1.y(parcel, i11);
                            break;
                        case 3:
                            iB3 = cf.e1.B(parcel, i11);
                            break;
                        case 4:
                            zY6 = cf.e1.y(parcel, i11);
                            break;
                        case 5:
                            iB4 = cf.e1.B(parcel, i11);
                            break;
                        case 6:
                            y2Var = (v7.y2) cf.e1.k(parcel, i11, v7.y2.CREATOR);
                            break;
                        case 7:
                            zY7 = cf.e1.y(parcel, i11);
                            break;
                        case '\b':
                            iB5 = cf.e1.B(parcel, i11);
                            break;
                        case '\t':
                            iB6 = cf.e1.B(parcel, i11);
                            break;
                        case '\n':
                            zY8 = cf.e1.y(parcel, i11);
                            break;
                        case 11:
                            iB7 = cf.e1.B(parcel, i11);
                            break;
                        default:
                            cf.e1.H(parcel, i11);
                            break;
                    }
                }
                cf.e1.t(parcel, iL3);
                return new xn(iB2, zY5, iB3, zY6, iB4, y2Var, zY7, iB5, iB6, zY8, iB7);
            case 3:
                int iL4 = cf.e1.L(parcel);
                String strL6 = null;
                String[] strArrM = null;
                String[] strArrM2 = null;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    char c11 = (char) i12;
                    if (c11 == 1) {
                        strL6 = cf.e1.l(parcel, i12);
                    } else if (c11 == 2) {
                        strArrM = cf.e1.m(parcel, i12);
                    } else if (c11 != 3) {
                        cf.e1.H(parcel, i12);
                    } else {
                        strArrM2 = cf.e1.m(parcel, i12);
                    }
                }
                cf.e1.t(parcel, iL4);
                return new iq(strL6, strArrM, strArrM2);
            case 4:
                int iL5 = cf.e1.L(parcel);
                long jC4 = 0;
                boolean zY9 = false;
                int iB8 = 0;
                boolean zY10 = false;
                String strL7 = null;
                byte[] bArrF = null;
                String[] strArrM3 = null;
                String[] strArrM4 = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            zY9 = cf.e1.y(parcel, i13);
                            break;
                        case 2:
                            strL7 = cf.e1.l(parcel, i13);
                            break;
                        case 3:
                            iB8 = cf.e1.B(parcel, i13);
                            break;
                        case 4:
                            bArrF = cf.e1.f(parcel, i13);
                            break;
                        case 5:
                            strArrM3 = cf.e1.m(parcel, i13);
                            break;
                        case 6:
                            strArrM4 = cf.e1.m(parcel, i13);
                            break;
                        case 7:
                            zY10 = cf.e1.y(parcel, i13);
                            break;
                        case '\b':
                            jC4 = cf.e1.C(parcel, i13);
                            break;
                        default:
                            cf.e1.H(parcel, i13);
                            break;
                    }
                }
                cf.e1.t(parcel, iL5);
                return new jq(zY9, strL7, iB8, bArrF, strArrM3, strArrM4, zY10, jC4);
            case 5:
                int iL6 = cf.e1.L(parcel);
                String strL8 = null;
                boolean zY11 = false;
                int iB9 = 0;
                String strL9 = null;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    char c12 = (char) i14;
                    if (c12 == 1) {
                        strL8 = cf.e1.l(parcel, i14);
                    } else if (c12 == 2) {
                        zY11 = cf.e1.y(parcel, i14);
                    } else if (c12 == 3) {
                        iB9 = cf.e1.B(parcel, i14);
                    } else if (c12 != 4) {
                        cf.e1.H(parcel, i14);
                    } else {
                        strL9 = cf.e1.l(parcel, i14);
                    }
                }
                cf.e1.t(parcel, iL6);
                return new nq(strL8, iB9, strL9, zY11);
            case 6:
                int iL7 = cf.e1.L(parcel);
                String strL10 = null;
                Bundle bundleE2 = null;
                while (parcel.dataPosition() < iL7) {
                    int i15 = parcel.readInt();
                    char c13 = (char) i15;
                    if (c13 == 1) {
                        strL10 = cf.e1.l(parcel, i15);
                    } else if (c13 != 2) {
                        cf.e1.H(parcel, i15);
                    } else {
                        bundleE2 = cf.e1.e(parcel, i15);
                    }
                }
                cf.e1.t(parcel, iL7);
                return new tq(bundleE2, strL10);
            case 7:
                int iL8 = cf.e1.L(parcel);
                int iB10 = 0;
                int iB11 = 0;
                String strL11 = null;
                int iB12 = 0;
                while (parcel.dataPosition() < iL8) {
                    int i16 = parcel.readInt();
                    char c14 = (char) i16;
                    if (c14 == 1) {
                        iB12 = cf.e1.B(parcel, i16);
                    } else if (c14 == 2) {
                        strL11 = cf.e1.l(parcel, i16);
                    } else if (c14 == 3) {
                        iB11 = cf.e1.B(parcel, i16);
                    } else if (c14 != 1000) {
                        cf.e1.H(parcel, i16);
                    } else {
                        iB10 = cf.e1.B(parcel, i16);
                    }
                }
                cf.e1.t(parcel, iL8);
                return new uq(iB10, iB12, iB11, strL11);
            case 8:
                int iL9 = cf.e1.L(parcel);
                int iB13 = 0;
                int iB14 = 0;
                int iB15 = 0;
                while (parcel.dataPosition() < iL9) {
                    int i17 = parcel.readInt();
                    char c15 = (char) i17;
                    if (c15 == 1) {
                        iB13 = cf.e1.B(parcel, i17);
                    } else if (c15 == 2) {
                        iB14 = cf.e1.B(parcel, i17);
                    } else if (c15 != 3) {
                        cf.e1.H(parcel, i17);
                    } else {
                        iB15 = cf.e1.B(parcel, i17);
                    }
                }
                cf.e1.t(parcel, iL9);
                return new wt(iB13, iB14, iB15);
            case 9:
                int iL10 = cf.e1.L(parcel);
                IBinder iBinderA = null;
                IBinder iBinderA2 = null;
                while (parcel.dataPosition() < iL10) {
                    int i18 = parcel.readInt();
                    char c16 = (char) i18;
                    if (c16 == 1) {
                        iBinderA = cf.e1.A(parcel, i18);
                    } else if (c16 != 2) {
                        cf.e1.H(parcel, i18);
                    } else {
                        iBinderA2 = cf.e1.A(parcel, i18);
                    }
                }
                cf.e1.t(parcel, iL10);
                return new av(iBinderA, iBinderA2);
            case 10:
                int iL11 = cf.e1.L(parcel);
                Bundle bundleE3 = null;
                v7.b3 b3Var = null;
                v7.e3 e3Var = null;
                String strL12 = null;
                ApplicationInfo applicationInfo = null;
                PackageInfo packageInfo = null;
                String strL13 = null;
                String strL14 = null;
                String strL15 = null;
                a8.a aVar = null;
                Bundle bundleE4 = null;
                ArrayList arrayListN = null;
                Bundle bundleE5 = null;
                String strL16 = null;
                String strL17 = null;
                ArrayList arrayListN2 = null;
                String strL18 = null;
                xn xnVar = null;
                ArrayList arrayListN3 = null;
                String strL19 = null;
                String strL20 = null;
                String strL21 = null;
                Bundle bundleE6 = null;
                String strL22 = null;
                v7.c2 c2Var = null;
                Bundle bundleE7 = null;
                String strL23 = null;
                String strL24 = null;
                String strL25 = null;
                ArrayList arrayListJ = null;
                String strL26 = null;
                ArrayList arrayListN4 = null;
                ArrayList arrayListN5 = null;
                String strL27 = null;
                uq uqVar = null;
                String strL28 = null;
                Bundle bundleE8 = null;
                int iB16 = 0;
                int iB17 = 0;
                boolean zY12 = false;
                int iB18 = 0;
                int iB19 = 0;
                boolean zY13 = false;
                int iB20 = 0;
                int iB21 = 0;
                boolean zY14 = false;
                boolean zY15 = false;
                int iB22 = 0;
                boolean zY16 = false;
                boolean zY17 = false;
                int iB23 = 0;
                boolean zY18 = false;
                boolean zY19 = false;
                boolean zY20 = false;
                float f10 = 0.0f;
                float f11 = 0.0f;
                long jC5 = 0;
                long jC6 = 0;
                while (parcel.dataPosition() < iL11) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            iB16 = cf.e1.B(parcel, i19);
                            break;
                        case 2:
                            bundleE3 = cf.e1.e(parcel, i19);
                            break;
                        case 3:
                            b3Var = (v7.b3) cf.e1.k(parcel, i19, v7.b3.CREATOR);
                            break;
                        case 4:
                            e3Var = (v7.e3) cf.e1.k(parcel, i19, v7.e3.CREATOR);
                            break;
                        case 5:
                            strL12 = cf.e1.l(parcel, i19);
                            break;
                        case 6:
                            applicationInfo = (ApplicationInfo) cf.e1.k(parcel, i19, ApplicationInfo.CREATOR);
                            break;
                        case 7:
                            packageInfo = (PackageInfo) cf.e1.k(parcel, i19, PackageInfo.CREATOR);
                            break;
                        case '\b':
                            strL13 = cf.e1.l(parcel, i19);
                            break;
                        case '\t':
                            strL14 = cf.e1.l(parcel, i19);
                            break;
                        case '\n':
                            strL15 = cf.e1.l(parcel, i19);
                            break;
                        case 11:
                            aVar = (a8.a) cf.e1.k(parcel, i19, a8.a.CREATOR);
                            break;
                        case '\f':
                            bundleE4 = cf.e1.e(parcel, i19);
                            break;
                        case '\r':
                            iB17 = cf.e1.B(parcel, i19);
                            break;
                        case 14:
                            arrayListN = cf.e1.n(parcel, i19);
                            break;
                        case 15:
                            bundleE5 = cf.e1.e(parcel, i19);
                            break;
                        case 16:
                            zY12 = cf.e1.y(parcel, i19);
                            break;
                        case 17:
                        case 22:
                        case 23:
                        case 24:
                        case ' ':
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                        default:
                            cf.e1.H(parcel, i19);
                            break;
                        case 18:
                            iB18 = cf.e1.B(parcel, i19);
                            break;
                        case 19:
                            iB19 = cf.e1.B(parcel, i19);
                            break;
                        case 20:
                            cf.e1.N(parcel, i19, 4);
                            f10 = parcel.readFloat();
                            break;
                        case 21:
                            strL16 = cf.e1.l(parcel, i19);
                            break;
                        case 25:
                            jC5 = cf.e1.C(parcel, i19);
                            break;
                        case 26:
                            strL17 = cf.e1.l(parcel, i19);
                            break;
                        case 27:
                            arrayListN2 = cf.e1.n(parcel, i19);
                            break;
                        case 28:
                            strL18 = cf.e1.l(parcel, i19);
                            break;
                        case 29:
                            xnVar = (xn) cf.e1.k(parcel, i19, xn.CREATOR);
                            break;
                        case 30:
                            arrayListN3 = cf.e1.n(parcel, i19);
                            break;
                        case 31:
                            jC6 = cf.e1.C(parcel, i19);
                            break;
                        case '!':
                            strL19 = cf.e1.l(parcel, i19);
                            break;
                        case '\"':
                            cf.e1.N(parcel, i19, 4);
                            f11 = parcel.readFloat();
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                            iB20 = cf.e1.B(parcel, i19);
                            break;
                        case '$':
                            iB21 = cf.e1.B(parcel, i19);
                            break;
                        case '%':
                            zY14 = cf.e1.y(parcel, i19);
                            break;
                        case '\'':
                            strL20 = cf.e1.l(parcel, i19);
                            break;
                        case '(':
                            zY13 = cf.e1.y(parcel, i19);
                            break;
                        case ')':
                            strL21 = cf.e1.l(parcel, i19);
                            break;
                        case '*':
                            zY15 = cf.e1.y(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                            iB22 = cf.e1.B(parcel, i19);
                            break;
                        case ',':
                            bundleE6 = cf.e1.e(parcel, i19);
                            break;
                        case '-':
                            strL22 = cf.e1.l(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                            c2Var = (v7.c2) cf.e1.k(parcel, i19, v7.c2.CREATOR);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                            zY16 = cf.e1.y(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                            bundleE7 = cf.e1.e(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                            strL23 = cf.e1.l(parcel, i19);
                            break;
                        case '2':
                            strL24 = cf.e1.l(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                            strL25 = cf.e1.l(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                            zY17 = cf.e1.y(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                            arrayListJ = cf.e1.j(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                            strL26 = cf.e1.l(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                            arrayListN4 = cf.e1.n(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                            iB23 = cf.e1.B(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                            zY18 = cf.e1.y(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                            zY19 = cf.e1.y(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                            zY20 = cf.e1.y(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                            arrayListN5 = cf.e1.n(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                            strL27 = cf.e1.l(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                            uqVar = (uq) cf.e1.k(parcel, i19, uq.CREATOR);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                            strL28 = cf.e1.l(parcel, i19);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                            bundleE8 = cf.e1.e(parcel, i19);
                            break;
                    }
                }
                cf.e1.t(parcel, iL11);
                return new gv(iB16, bundleE3, b3Var, e3Var, strL12, applicationInfo, packageInfo, strL13, strL14, strL15, aVar, bundleE4, iB17, arrayListN, bundleE5, zY12, iB18, iB19, f10, strL16, jC5, strL17, arrayListN2, strL18, xnVar, arrayListN3, jC6, strL19, f11, zY13, iB20, iB21, zY14, strL20, strL21, zY15, iB22, bundleE6, strL22, c2Var, zY16, bundleE7, strL23, strL24, strL25, zY17, arrayListJ, strL26, arrayListN4, iB23, zY18, zY19, zY20, arrayListN5, strL27, uqVar, strL28, bundleE8);
            case 11:
                int iL12 = cf.e1.L(parcel);
                ArrayList arrayListN6 = null;
                boolean zY21 = false;
                while (parcel.dataPosition() < iL12) {
                    int i20 = parcel.readInt();
                    char c17 = (char) i20;
                    if (c17 == 2) {
                        zY21 = cf.e1.y(parcel, i20);
                    } else if (c17 != 3) {
                        cf.e1.H(parcel, i20);
                    } else {
                        arrayListN6 = cf.e1.n(parcel, i20);
                    }
                }
                cf.e1.t(parcel, iL12);
                return new hv(arrayListN6, zY21);
            case 12:
                int iL13 = cf.e1.L(parcel);
                String strL29 = null;
                while (parcel.dataPosition() < iL13) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 1) {
                        cf.e1.H(parcel, i21);
                    } else {
                        strL29 = cf.e1.l(parcel, i21);
                    }
                }
                cf.e1.t(parcel, iL13);
                return new iv(strL29);
            case 13:
                int iL14 = cf.e1.L(parcel);
                Bundle bundleE9 = null;
                a8.a aVar2 = null;
                ApplicationInfo applicationInfo2 = null;
                String strL30 = null;
                ArrayList arrayListN7 = null;
                PackageInfo packageInfo2 = null;
                String strL31 = null;
                String strL32 = null;
                jr0 jr0Var = null;
                String strL33 = null;
                Bundle bundleE10 = null;
                boolean zY22 = false;
                boolean zY23 = false;
                while (parcel.dataPosition() < iL14) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            bundleE9 = cf.e1.e(parcel, i22);
                            break;
                        case 2:
                            aVar2 = (a8.a) cf.e1.k(parcel, i22, a8.a.CREATOR);
                            break;
                        case 3:
                            applicationInfo2 = (ApplicationInfo) cf.e1.k(parcel, i22, ApplicationInfo.CREATOR);
                            break;
                        case 4:
                            strL30 = cf.e1.l(parcel, i22);
                            break;
                        case 5:
                            arrayListN7 = cf.e1.n(parcel, i22);
                            break;
                        case 6:
                            packageInfo2 = (PackageInfo) cf.e1.k(parcel, i22, PackageInfo.CREATOR);
                            break;
                        case 7:
                            strL31 = cf.e1.l(parcel, i22);
                            break;
                        case '\b':
                        default:
                            cf.e1.H(parcel, i22);
                            break;
                        case '\t':
                            strL32 = cf.e1.l(parcel, i22);
                            break;
                        case '\n':
                            jr0Var = (jr0) cf.e1.k(parcel, i22, jr0.CREATOR);
                            break;
                        case 11:
                            strL33 = cf.e1.l(parcel, i22);
                            break;
                        case '\f':
                            zY22 = cf.e1.y(parcel, i22);
                            break;
                        case '\r':
                            zY23 = cf.e1.y(parcel, i22);
                            break;
                        case 14:
                            bundleE10 = cf.e1.e(parcel, i22);
                            break;
                    }
                }
                cf.e1.t(parcel, iL14);
                return new qv(bundleE9, aVar2, applicationInfo2, strL30, arrayListN7, packageInfo2, strL31, strL32, jr0Var, strL33, zY22, zY23, bundleE10);
            case 14:
                int iL15 = cf.e1.L(parcel);
                v7.b3 b3Var2 = null;
                String strL34 = null;
                while (parcel.dataPosition() < iL15) {
                    int i23 = parcel.readInt();
                    char c18 = (char) i23;
                    if (c18 == 2) {
                        b3Var2 = (v7.b3) cf.e1.k(parcel, i23, v7.b3.CREATOR);
                    } else if (c18 != 3) {
                        cf.e1.H(parcel, i23);
                    } else {
                        strL34 = cf.e1.l(parcel, i23);
                    }
                }
                cf.e1.t(parcel, iL15);
                return new aw(strL34, b3Var2);
            case 15:
                int iL16 = cf.e1.L(parcel);
                int iB24 = 0;
                String strL35 = null;
                while (parcel.dataPosition() < iL16) {
                    int i24 = parcel.readInt();
                    char c19 = (char) i24;
                    if (c19 == 2) {
                        strL35 = cf.e1.l(parcel, i24);
                    } else if (c19 != 3) {
                        cf.e1.H(parcel, i24);
                    } else {
                        iB24 = cf.e1.B(parcel, i24);
                    }
                }
                cf.e1.t(parcel, iL16);
                return new ew(strL35, iB24);
            case 16:
                int iL17 = cf.e1.L(parcel);
                String strL36 = null;
                String strL37 = null;
                while (parcel.dataPosition() < iL17) {
                    int i25 = parcel.readInt();
                    char c20 = (char) i25;
                    if (c20 == 1) {
                        strL36 = cf.e1.l(parcel, i25);
                    } else if (c20 != 2) {
                        cf.e1.H(parcel, i25);
                    } else {
                        strL37 = cf.e1.l(parcel, i25);
                    }
                }
                cf.e1.t(parcel, iL17);
                return new uw(strL36, strL37);
            case 17:
                int iL18 = cf.e1.L(parcel);
                String strL38 = null;
                String strL39 = null;
                ArrayList arrayListN8 = null;
                ArrayList arrayListN9 = null;
                boolean zY24 = false;
                boolean zY25 = false;
                boolean zY26 = false;
                boolean zY27 = false;
                while (parcel.dataPosition() < iL18) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            strL38 = cf.e1.l(parcel, i26);
                            break;
                        case 3:
                            strL39 = cf.e1.l(parcel, i26);
                            break;
                        case 4:
                            zY24 = cf.e1.y(parcel, i26);
                            break;
                        case 5:
                            zY25 = cf.e1.y(parcel, i26);
                            break;
                        case 6:
                            arrayListN8 = cf.e1.n(parcel, i26);
                            break;
                        case 7:
                            zY26 = cf.e1.y(parcel, i26);
                            break;
                        case '\b':
                            zY27 = cf.e1.y(parcel, i26);
                            break;
                        case '\t':
                            arrayListN9 = cf.e1.n(parcel, i26);
                            break;
                        default:
                            cf.e1.H(parcel, i26);
                            break;
                    }
                }
                cf.e1.t(parcel, iL18);
                return new ax(strL38, strL39, zY24, zY25, arrayListN8, zY26, zY27, arrayListN9);
            case 18:
                int iL19 = cf.e1.L(parcel);
                String strL40 = null;
                String strL41 = null;
                v7.e3 e3Var2 = null;
                v7.b3 b3Var3 = null;
                while (parcel.dataPosition() < iL19) {
                    int i27 = parcel.readInt();
                    char c21 = (char) i27;
                    if (c21 == 1) {
                        strL40 = cf.e1.l(parcel, i27);
                    } else if (c21 == 2) {
                        strL41 = cf.e1.l(parcel, i27);
                    } else if (c21 == 3) {
                        e3Var2 = (v7.e3) cf.e1.k(parcel, i27, v7.e3.CREATOR);
                    } else if (c21 != 4) {
                        cf.e1.H(parcel, i27);
                    } else {
                        b3Var3 = (v7.b3) cf.e1.k(parcel, i27, v7.b3.CREATOR);
                    }
                }
                cf.e1.t(parcel, iL19);
                return new xx(strL40, strL41, e3Var2, b3Var3);
            case 19:
                int iL20 = cf.e1.L(parcel);
                int iB25 = 0;
                int iB26 = 0;
                int iB27 = 0;
                int iB28 = 0;
                int iB29 = 0;
                int iB30 = 0;
                String strL42 = null;
                while (parcel.dataPosition() < iL20) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iB25 = cf.e1.B(parcel, i28);
                            break;
                        case 2:
                            iB26 = cf.e1.B(parcel, i28);
                            break;
                        case 3:
                            iB27 = cf.e1.B(parcel, i28);
                            break;
                        case 4:
                            iB28 = cf.e1.B(parcel, i28);
                            break;
                        case 5:
                            strL42 = cf.e1.l(parcel, i28);
                            break;
                        case 6:
                            iB29 = cf.e1.B(parcel, i28);
                            break;
                        case 7:
                            iB30 = cf.e1.B(parcel, i28);
                            break;
                        default:
                            cf.e1.H(parcel, i28);
                            break;
                    }
                }
                cf.e1.t(parcel, iL20);
                return new jr0(iB25, iB26, iB27, iB28, strL42, iB29, iB30);
            case 20:
                int iL21 = cf.e1.L(parcel);
                byte[] bArrF2 = null;
                int iB31 = 0;
                while (parcel.dataPosition() < iL21) {
                    int i29 = parcel.readInt();
                    char c22 = (char) i29;
                    if (c22 == 1) {
                        iB31 = cf.e1.B(parcel, i29);
                    } else if (c22 != 2) {
                        cf.e1.H(parcel, i29);
                    } else {
                        bArrF2 = cf.e1.f(parcel, i29);
                    }
                }
                cf.e1.t(parcel, iL21);
                return new yw0(iB31, bArrF2);
            case 21:
                int iL22 = cf.e1.L(parcel);
                String strL43 = null;
                int iB32 = 0;
                String strL44 = null;
                while (parcel.dataPosition() < iL22) {
                    int i30 = parcel.readInt();
                    char c23 = (char) i30;
                    if (c23 == 1) {
                        iB32 = cf.e1.B(parcel, i30);
                    } else if (c23 == 2) {
                        strL43 = cf.e1.l(parcel, i30);
                    } else if (c23 != 3) {
                        cf.e1.H(parcel, i30);
                    } else {
                        strL44 = cf.e1.l(parcel, i30);
                    }
                }
                cf.e1.t(parcel, iL22);
                return new bx0(strL43, iB32, strL44);
            case 22:
                int iL23 = cf.e1.L(parcel);
                byte[] bArrF3 = null;
                int iB33 = 0;
                while (parcel.dataPosition() < iL23) {
                    int i31 = parcel.readInt();
                    char c24 = (char) i31;
                    if (c24 == 1) {
                        iB33 = cf.e1.B(parcel, i31);
                    } else if (c24 != 2) {
                        cf.e1.H(parcel, i31);
                    } else {
                        bArrF3 = cf.e1.f(parcel, i31);
                    }
                }
                cf.e1.t(parcel, iL23);
                return new cx0(iB33, bArrF3);
            case 23:
                int iL24 = cf.e1.L(parcel);
                String strL45 = null;
                String strL46 = null;
                int iB34 = 0;
                int iB35 = 0;
                int iB36 = 0;
                while (parcel.dataPosition() < iL24) {
                    int i32 = parcel.readInt();
                    char c25 = (char) i32;
                    if (c25 == 1) {
                        iB34 = cf.e1.B(parcel, i32);
                    } else if (c25 == 2) {
                        iB35 = cf.e1.B(parcel, i32);
                    } else if (c25 == 3) {
                        strL45 = cf.e1.l(parcel, i32);
                    } else if (c25 == 4) {
                        strL46 = cf.e1.l(parcel, i32);
                    } else if (c25 != 5) {
                        cf.e1.H(parcel, i32);
                    } else {
                        iB36 = cf.e1.B(parcel, i32);
                    }
                }
                cf.e1.t(parcel, iL24);
                return new fx0(iB34, iB35, iB36, strL45, strL46);
            case 24:
                int iL25 = cf.e1.L(parcel);
                int iB37 = 0;
                byte[] bArrF4 = null;
                int iB38 = 0;
                while (parcel.dataPosition() < iL25) {
                    int i33 = parcel.readInt();
                    char c26 = (char) i33;
                    if (c26 == 1) {
                        iB37 = cf.e1.B(parcel, i33);
                    } else if (c26 == 2) {
                        bArrF4 = cf.e1.f(parcel, i33);
                    } else if (c26 != 3) {
                        cf.e1.H(parcel, i33);
                    } else {
                        iB38 = cf.e1.B(parcel, i33);
                    }
                }
                cf.e1.t(parcel, iL25);
                return new gx0(bArrF4, iB37, iB38);
            case 25:
                return new kw1(parcel);
            default:
                return new iw1(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f8666a) {
            case 0:
                return new gj[i4];
            case 1:
                return new jj[i4];
            case 2:
                return new xn[i4];
            case 3:
                return new iq[i4];
            case 4:
                return new jq[i4];
            case 5:
                return new nq[i4];
            case 6:
                return new tq[i4];
            case 7:
                return new uq[i4];
            case 8:
                return new wt[i4];
            case 9:
                return new av[i4];
            case 10:
                return new gv[i4];
            case 11:
                return new hv[i4];
            case 12:
                return new iv[i4];
            case 13:
                return new qv[i4];
            case 14:
                return new aw[i4];
            case 15:
                return new ew[i4];
            case 16:
                return new uw[i4];
            case 17:
                return new ax[i4];
            case 18:
                return new xx[i4];
            case 19:
                return new jr0[i4];
            case 20:
                return new yw0[i4];
            case 21:
                return new bx0[i4];
            case 22:
                return new cx0[i4];
            case 23:
                return new fx0[i4];
            case 24:
                return new gx0[i4];
            case 25:
                return new kw1[i4];
            default:
                return new iw1[i4];
        }
    }
}
