package q8;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import cf.e1;
import cf.g1;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import kotlin.jvm.internal.m;
import r4.l;
import u7.f;
import v8.s;
import vc.h;
import w8.g;
import w8.h0;
import w8.k;
import w8.n;
import w8.p;
import w8.t;
import x9.c4;
import x9.e;
import x9.i;
import x9.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30376a;

    public /* synthetic */ d(int i4) {
        this.f30376a = i4;
    }

    public static void a(g gVar, Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        int i10 = gVar.f34777a;
        g1.J(parcel, 1, 4);
        parcel.writeInt(i10);
        int i11 = gVar.f34778b;
        g1.J(parcel, 2, 4);
        parcel.writeInt(i11);
        int i12 = gVar.f34779c;
        g1.J(parcel, 3, 4);
        parcel.writeInt(i12);
        g1.D(parcel, 4, gVar.f34780d);
        g1.y(parcel, 5, gVar.f34781e);
        g1.G(parcel, 6, gVar.f34782f, i4);
        g1.v(parcel, 7, gVar.C);
        g1.C(parcel, 8, gVar.D, i4);
        g1.G(parcel, 10, gVar.E, i4);
        g1.G(parcel, 11, gVar.F, i4);
        boolean z2 = gVar.G;
        g1.J(parcel, 12, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i13 = gVar.H;
        g1.J(parcel, 13, 4);
        parcel.writeInt(i13);
        boolean z8 = gVar.I;
        g1.J(parcel, 14, 4);
        parcel.writeInt(z8 ? 1 : 0);
        g1.D(parcel, 15, gVar.J);
        g1.L(parcel, iK);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel inParcel) {
        Integer numValueOf;
        switch (this.f30376a) {
            case 0:
                int iL = e1.L(inParcel);
                String strL = "";
                GoogleSignInAccount googleSignInAccount = null;
                String strL2 = "";
                while (inParcel.dataPosition() < iL) {
                    int i4 = inParcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 4) {
                        strL = e1.l(inParcel, i4);
                    } else if (c10 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) e1.k(inParcel, i4, GoogleSignInAccount.CREATOR);
                    } else if (c10 != '\b') {
                        e1.H(inParcel, i4);
                    } else {
                        strL2 = e1.l(inParcel, i4);
                    }
                }
                e1.t(inParcel, iL);
                return new SignInAccount(strL, googleSignInAccount, strL2);
            case 1:
                m.f(inParcel, "inParcel");
                return new l(inParcel);
            case 2:
                int iL2 = e1.L(inParcel);
                Bundle bundleE = null;
                int iB = 0;
                int iB2 = 0;
                while (inParcel.dataPosition() < iL2) {
                    int i10 = inParcel.readInt();
                    char c11 = (char) i10;
                    if (c11 == 1) {
                        iB = e1.B(inParcel, i10);
                    } else if (c11 == 2) {
                        iB2 = e1.B(inParcel, i10);
                    } else if (c11 != 3) {
                        e1.H(inParcel, i10);
                    } else {
                        bundleE = e1.e(inParcel, i10);
                    }
                }
                e1.t(inParcel, iL2);
                return new r8.a(iB, iB2, bundleE);
            case 3:
                int iL3 = e1.L(inParcel);
                String strL3 = null;
                GoogleSignInOptions googleSignInOptions = null;
                while (inParcel.dataPosition() < iL3) {
                    int i11 = inParcel.readInt();
                    char c12 = (char) i11;
                    if (c12 == 2) {
                        strL3 = e1.l(inParcel, i11);
                    } else if (c12 != 5) {
                        e1.H(inParcel, i11);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) e1.k(inParcel, i11, GoogleSignInOptions.CREATOR);
                    }
                }
                e1.t(inParcel, iL3);
                return new SignInConfiguration(strL3, googleSignInOptions);
            case 4:
                int iL4 = e1.L(inParcel);
                boolean zY = false;
                while (inParcel.dataPosition() < iL4) {
                    int i12 = inParcel.readInt();
                    if (((char) i12) != 1) {
                        e1.H(inParcel, i12);
                    } else {
                        zY = e1.y(inParcel, i12);
                    }
                }
                e1.t(inParcel, iL4);
                return new s7.a(zY);
            case 5:
                int iL5 = e1.L(inParcel);
                IBinder iBinderA = null;
                boolean zY2 = false;
                IBinder iBinderA2 = null;
                while (inParcel.dataPosition() < iL5) {
                    int i13 = inParcel.readInt();
                    char c13 = (char) i13;
                    if (c13 == 1) {
                        zY2 = e1.y(inParcel, i13);
                    } else if (c13 == 2) {
                        iBinderA = e1.A(inParcel, i13);
                    } else if (c13 != 3) {
                        e1.H(inParcel, i13);
                    } else {
                        iBinderA2 = e1.A(inParcel, i13);
                    }
                }
                e1.t(inParcel, iL5);
                return new s7.d(zY2, iBinderA, iBinderA2);
            case 6:
                int iL6 = e1.L(inParcel);
                Bundle bundleE2 = null;
                while (inParcel.dataPosition() < iL6) {
                    int i14 = inParcel.readInt();
                    if (((char) i14) != 1) {
                        e1.H(inParcel, i14);
                    } else {
                        bundleE2 = e1.e(inParcel, i14);
                    }
                }
                e1.t(inParcel, iL6);
                return new s8.a(bundleE2);
            case 7:
                return new sc.a(inParcel);
            case 8:
                int iL7 = e1.L(inParcel);
                boolean zY3 = false;
                boolean zY4 = false;
                boolean zY5 = false;
                int iB3 = 0;
                boolean zY6 = false;
                boolean zY7 = false;
                boolean zY8 = false;
                float f10 = 0.0f;
                String strL4 = null;
                while (inParcel.dataPosition() < iL7) {
                    int i15 = inParcel.readInt();
                    switch ((char) i15) {
                        case 2:
                            zY3 = e1.y(inParcel, i15);
                            break;
                        case 3:
                            zY4 = e1.y(inParcel, i15);
                            break;
                        case 4:
                            strL4 = e1.l(inParcel, i15);
                            break;
                        case 5:
                            zY5 = e1.y(inParcel, i15);
                            break;
                        case 6:
                            e1.N(inParcel, i15, 4);
                            f10 = inParcel.readFloat();
                            break;
                        case 7:
                            iB3 = e1.B(inParcel, i15);
                            break;
                        case '\b':
                            zY6 = e1.y(inParcel, i15);
                            break;
                        case '\t':
                            zY7 = e1.y(inParcel, i15);
                            break;
                        case '\n':
                            zY8 = e1.y(inParcel, i15);
                            break;
                        default:
                            e1.H(inParcel, i15);
                            break;
                    }
                }
                e1.t(inParcel, iL7);
                return new f(zY3, zY4, strL4, zY5, f10, iB3, zY6, zY7, zY8);
            case 9:
                int iL8 = e1.L(inParcel);
                Intent intent = null;
                while (inParcel.dataPosition() < iL8) {
                    int i16 = inParcel.readInt();
                    if (((char) i16) != 1) {
                        e1.H(inParcel, i16);
                    } else {
                        intent = (Intent) e1.k(inParcel, i16, Intent.CREATOR);
                    }
                }
                e1.t(inParcel, iL8);
                return new u8.a(intent);
            case 10:
                return new u8.f(inParcel.readStrongBinder());
            case 11:
                int iL9 = e1.L(inParcel);
                String strL5 = null;
                String strL6 = null;
                String strL7 = null;
                String strL8 = null;
                String strL9 = null;
                String strL10 = null;
                int iB4 = 0;
                while (inParcel.dataPosition() < iL9) {
                    int i17 = inParcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            strL5 = e1.l(inParcel, i17);
                            break;
                        case 2:
                            strL6 = e1.l(inParcel, i17);
                            break;
                        case 3:
                            strL7 = e1.l(inParcel, i17);
                            break;
                        case 4:
                            strL8 = e1.l(inParcel, i17);
                            break;
                        case 5:
                            strL9 = e1.l(inParcel, i17);
                            break;
                        case 6:
                            iB4 = e1.B(inParcel, i17);
                            break;
                        case 7:
                            strL10 = e1.l(inParcel, i17);
                            break;
                        default:
                            e1.H(inParcel, i17);
                            break;
                    }
                }
                e1.t(inParcel, iL9);
                return new u8.b(strL5, strL6, strL7, strL8, strL9, iB4, strL10);
            case 12:
                int iL10 = e1.L(inParcel);
                PendingIntent pendingIntent = null;
                String strL11 = null;
                Integer num = null;
                int iB5 = 0;
                int iB6 = 0;
                while (inParcel.dataPosition() < iL10) {
                    int i18 = inParcel.readInt();
                    char c14 = (char) i18;
                    if (c14 == 1) {
                        iB5 = e1.B(inParcel, i18);
                    } else if (c14 == 2) {
                        iB6 = e1.B(inParcel, i18);
                    } else if (c14 == 3) {
                        pendingIntent = (PendingIntent) e1.k(inParcel, i18, PendingIntent.CREATOR);
                    } else if (c14 == 4) {
                        strL11 = e1.l(inParcel, i18);
                    } else if (c14 != 5) {
                        e1.H(inParcel, i18);
                    } else {
                        int iE = e1.E(inParcel, i18);
                        if (iE == 0) {
                            numValueOf = null;
                        } else {
                            e1.O(inParcel, iE, 4);
                            numValueOf = Integer.valueOf(inParcel.readInt());
                        }
                        num = numValueOf;
                    }
                }
                e1.t(inParcel, iL10);
                return new v8.b(iB5, iB6, pendingIntent, strL11, num);
            case 13:
                int iL11 = e1.L(inParcel);
                int iB7 = 0;
                boolean zY9 = false;
                long jC = -1;
                String strL12 = null;
                while (inParcel.dataPosition() < iL11) {
                    int i19 = inParcel.readInt();
                    char c15 = (char) i19;
                    if (c15 == 1) {
                        strL12 = e1.l(inParcel, i19);
                    } else if (c15 == 2) {
                        iB7 = e1.B(inParcel, i19);
                    } else if (c15 == 3) {
                        jC = e1.C(inParcel, i19);
                    } else if (c15 != 4) {
                        e1.H(inParcel, i19);
                    } else {
                        zY9 = e1.y(inParcel, i19);
                    }
                }
                e1.t(inParcel, iL11);
                return new v8.d(strL12, iB7, jC, zY9);
            case 14:
                int iL12 = e1.L(inParcel);
                long jC2 = -1;
                int iB8 = 0;
                int iB9 = 0;
                boolean zY10 = false;
                String strL13 = null;
                while (inParcel.dataPosition() < iL12) {
                    int i20 = inParcel.readInt();
                    char c16 = (char) i20;
                    if (c16 == 1) {
                        zY10 = e1.y(inParcel, i20);
                    } else if (c16 == 2) {
                        strL13 = e1.l(inParcel, i20);
                    } else if (c16 == 3) {
                        iB8 = e1.B(inParcel, i20);
                    } else if (c16 == 4) {
                        iB9 = e1.B(inParcel, i20);
                    } else if (c16 != 5) {
                        e1.H(inParcel, i20);
                    } else {
                        jC2 = e1.C(inParcel, i20);
                    }
                }
                e1.t(inParcel, iL12);
                return new s(iB8, iB9, jC2, strL13, zY10);
            case 15:
                return new h(inParcel.readLong(), inParcel.readLong());
            case 16:
                int iL13 = e1.L(inParcel);
                ArrayList arrayListP = null;
                int iB10 = 0;
                while (inParcel.dataPosition() < iL13) {
                    int i21 = inParcel.readInt();
                    char c17 = (char) i21;
                    if (c17 == 1) {
                        iB10 = e1.B(inParcel, i21);
                    } else if (c17 != 2) {
                        e1.H(inParcel, i21);
                    } else {
                        arrayListP = e1.p(inParcel, i21, k.CREATOR);
                    }
                }
                e1.t(inParcel, iL13);
                return new n(iB10, arrayListP);
            case 17:
                int iL14 = e1.L(inParcel);
                int iB11 = 0;
                int iB12 = 0;
                boolean zY11 = false;
                long jC3 = 0;
                String strL14 = null;
                while (inParcel.dataPosition() < iL14) {
                    int i22 = inParcel.readInt();
                    char c18 = (char) i22;
                    if (c18 == 1) {
                        iB11 = e1.B(inParcel, i22);
                    } else if (c18 == 2) {
                        strL14 = e1.l(inParcel, i22);
                    } else if (c18 == 3) {
                        jC3 = e1.C(inParcel, i22);
                    } else if (c18 == 4) {
                        iB12 = e1.B(inParcel, i22);
                    } else if (c18 != 5) {
                        e1.H(inParcel, i22);
                    } else {
                        zY11 = e1.y(inParcel, i22);
                    }
                }
                e1.t(inParcel, iL14);
                return new p(iB11, iB12, jC3, strL14, zY11);
            case 18:
                int iL15 = e1.L(inParcel);
                int iB13 = -1;
                int iB14 = 0;
                int iB15 = 0;
                int iB16 = 0;
                int iB17 = 0;
                String strL15 = null;
                String strL16 = null;
                long jC4 = 0;
                long jC5 = 0;
                while (inParcel.dataPosition() < iL15) {
                    int i23 = inParcel.readInt();
                    switch ((char) i23) {
                        case 1:
                            iB14 = e1.B(inParcel, i23);
                            break;
                        case 2:
                            iB15 = e1.B(inParcel, i23);
                            break;
                        case 3:
                            iB16 = e1.B(inParcel, i23);
                            break;
                        case 4:
                            jC4 = e1.C(inParcel, i23);
                            break;
                        case 5:
                            jC5 = e1.C(inParcel, i23);
                            break;
                        case 6:
                            strL15 = e1.l(inParcel, i23);
                            break;
                        case 7:
                            strL16 = e1.l(inParcel, i23);
                            break;
                        case '\b':
                            iB17 = e1.B(inParcel, i23);
                            break;
                        case '\t':
                            iB13 = e1.B(inParcel, i23);
                            break;
                        default:
                            e1.H(inParcel, i23);
                            break;
                    }
                }
                e1.t(inParcel, iL15);
                return new k(iB14, iB15, iB16, jC4, jC5, strL15, strL16, iB17, iB13);
            case 19:
                int iL16 = e1.L(inParcel);
                Account account = null;
                int iB18 = 0;
                int iB19 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (inParcel.dataPosition() < iL16) {
                    int i24 = inParcel.readInt();
                    char c19 = (char) i24;
                    if (c19 == 1) {
                        iB18 = e1.B(inParcel, i24);
                    } else if (c19 == 2) {
                        account = (Account) e1.k(inParcel, i24, Account.CREATOR);
                    } else if (c19 == 3) {
                        iB19 = e1.B(inParcel, i24);
                    } else if (c19 != 4) {
                        e1.H(inParcel, i24);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) e1.k(inParcel, i24, GoogleSignInAccount.CREATOR);
                    }
                }
                e1.t(inParcel, iL16);
                return new w8.s(iB18, account, iB19, googleSignInAccount2);
            case 20:
                int iL17 = e1.L(inParcel);
                int iB20 = 0;
                boolean zY12 = false;
                boolean zY13 = false;
                IBinder iBinderA3 = null;
                v8.b bVar = null;
                while (inParcel.dataPosition() < iL17) {
                    int i25 = inParcel.readInt();
                    char c20 = (char) i25;
                    if (c20 == 1) {
                        iB20 = e1.B(inParcel, i25);
                    } else if (c20 == 2) {
                        iBinderA3 = e1.A(inParcel, i25);
                    } else if (c20 == 3) {
                        bVar = (v8.b) e1.k(inParcel, i25, v8.b.CREATOR);
                    } else if (c20 == 4) {
                        zY12 = e1.y(inParcel, i25);
                    } else if (c20 != 5) {
                        e1.H(inParcel, i25);
                    } else {
                        zY13 = e1.y(inParcel, i25);
                    }
                }
                e1.t(inParcel, iL17);
                return new t(iB20, iBinderA3, bVar, zY12, zY13);
            case 21:
                int iL18 = e1.L(inParcel);
                int iB21 = 0;
                int iB22 = 0;
                int iB23 = 0;
                boolean zY14 = false;
                boolean zY15 = false;
                while (inParcel.dataPosition() < iL18) {
                    int i26 = inParcel.readInt();
                    char c21 = (char) i26;
                    if (c21 == 1) {
                        iB21 = e1.B(inParcel, i26);
                    } else if (c21 == 2) {
                        zY14 = e1.y(inParcel, i26);
                    } else if (c21 == 3) {
                        zY15 = e1.y(inParcel, i26);
                    } else if (c21 == 4) {
                        iB22 = e1.B(inParcel, i26);
                    } else if (c21 != 5) {
                        e1.H(inParcel, i26);
                    } else {
                        iB23 = e1.B(inParcel, i26);
                    }
                }
                e1.t(inParcel, iL18);
                return new w8.m(iB21, iB22, iB23, zY14, zY15);
            case 22:
                int iL19 = e1.L(inParcel);
                Bundle bundleE3 = null;
                w8.f fVar = null;
                int iB24 = 0;
                v8.d[] dVarArr = null;
                while (inParcel.dataPosition() < iL19) {
                    int i27 = inParcel.readInt();
                    char c22 = (char) i27;
                    if (c22 == 1) {
                        bundleE3 = e1.e(inParcel, i27);
                    } else if (c22 == 2) {
                        dVarArr = (v8.d[]) e1.o(inParcel, i27, v8.d.CREATOR);
                    } else if (c22 == 3) {
                        iB24 = e1.B(inParcel, i27);
                    } else if (c22 != 4) {
                        e1.H(inParcel, i27);
                    } else {
                        fVar = (w8.f) e1.k(inParcel, i27, w8.f.CREATOR);
                    }
                }
                e1.t(inParcel, iL19);
                h0 h0Var = new h0();
                h0Var.f34785a = bundleE3;
                h0Var.f34786b = dVarArr;
                h0Var.f34787c = iB24;
                h0Var.f34788d = fVar;
                return h0Var;
            case 23:
                int iL20 = e1.L(inParcel);
                w8.m mVar = null;
                int[] iArrI = null;
                int[] iArrI2 = null;
                boolean zY16 = false;
                boolean zY17 = false;
                int iB25 = 0;
                while (inParcel.dataPosition() < iL20) {
                    int i28 = inParcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            mVar = (w8.m) e1.k(inParcel, i28, w8.m.CREATOR);
                            break;
                        case 2:
                            zY16 = e1.y(inParcel, i28);
                            break;
                        case 3:
                            zY17 = e1.y(inParcel, i28);
                            break;
                        case 4:
                            iArrI = e1.i(inParcel, i28);
                            break;
                        case 5:
                            iB25 = e1.B(inParcel, i28);
                            break;
                        case 6:
                            iArrI2 = e1.i(inParcel, i28);
                            break;
                        default:
                            e1.H(inParcel, i28);
                            break;
                    }
                }
                e1.t(inParcel, iL20);
                return new w8.f(mVar, zY16, zY17, iArrI, iB25, iArrI2);
            case 24:
                int iL21 = e1.L(inParcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = g.K;
                String strL17 = null;
                IBinder iBinderA4 = null;
                Account account2 = null;
                String strL18 = null;
                int iB26 = 0;
                int iB27 = 0;
                int iB28 = 0;
                boolean zY18 = false;
                int iB29 = 0;
                boolean zY19 = false;
                v8.d[] dVarArr2 = g.L;
                v8.d[] dVarArr3 = dVarArr2;
                while (inParcel.dataPosition() < iL21) {
                    int i29 = inParcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            iB26 = e1.B(inParcel, i29);
                            break;
                        case 2:
                            iB27 = e1.B(inParcel, i29);
                            break;
                        case 3:
                            iB28 = e1.B(inParcel, i29);
                            break;
                        case 4:
                            strL17 = e1.l(inParcel, i29);
                            break;
                        case 5:
                            iBinderA4 = e1.A(inParcel, i29);
                            break;
                        case 6:
                            scopeArr = (Scope[]) e1.o(inParcel, i29, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = e1.e(inParcel, i29);
                            break;
                        case '\b':
                            account2 = (Account) e1.k(inParcel, i29, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            e1.H(inParcel, i29);
                            break;
                        case '\n':
                            dVarArr2 = (v8.d[]) e1.o(inParcel, i29, v8.d.CREATOR);
                            break;
                        case 11:
                            dVarArr3 = (v8.d[]) e1.o(inParcel, i29, v8.d.CREATOR);
                            break;
                        case '\f':
                            zY18 = e1.y(inParcel, i29);
                            break;
                        case '\r':
                            iB29 = e1.B(inParcel, i29);
                            break;
                        case 14:
                            zY19 = e1.y(inParcel, i29);
                            break;
                        case 15:
                            strL18 = e1.l(inParcel, i29);
                            break;
                    }
                }
                e1.t(inParcel, iL21);
                return new g(iB26, iB27, iB28, strL17, iBinderA4, scopeArr, bundle, account2, dVarArr2, dVarArr3, zY18, iB29, zY19, strL18);
            case 25:
                int iL22 = e1.L(inParcel);
                String strL19 = null;
                String strL20 = null;
                String strL21 = null;
                while (inParcel.dataPosition() < iL22) {
                    int i30 = inParcel.readInt();
                    char c23 = (char) i30;
                    if (c23 == 1) {
                        strL19 = e1.l(inParcel, i30);
                    } else if (c23 == 2) {
                        strL20 = e1.l(inParcel, i30);
                    } else if (c23 != 3) {
                        e1.H(inParcel, i30);
                    } else {
                        strL21 = e1.l(inParcel, i30);
                    }
                }
                e1.t(inParcel, iL22);
                return new x7.a(strL19, strL20, strL21);
            case 26:
                int iL23 = e1.L(inParcel);
                long jC6 = 0;
                long jC7 = 0;
                int iB30 = 0;
                while (inParcel.dataPosition() < iL23) {
                    int i31 = inParcel.readInt();
                    char c24 = (char) i31;
                    if (c24 == 1) {
                        jC6 = e1.C(inParcel, i31);
                    } else if (c24 == 2) {
                        iB30 = e1.B(inParcel, i31);
                    } else if (c24 != 3) {
                        e1.H(inParcel, i31);
                    } else {
                        jC7 = e1.C(inParcel, i31);
                    }
                }
                e1.t(inParcel, iL23);
                return new x9.d(iB30, jC6, jC7);
            case 27:
                int iL24 = e1.L(inParcel);
                String strL22 = null;
                String strL23 = null;
                c4 c4Var = null;
                String strL24 = null;
                u uVar = null;
                u uVar2 = null;
                u uVar3 = null;
                long jC8 = 0;
                long jC9 = 0;
                long jC10 = 0;
                boolean zY20 = false;
                while (inParcel.dataPosition() < iL24) {
                    int i32 = inParcel.readInt();
                    switch ((char) i32) {
                        case 2:
                            strL22 = e1.l(inParcel, i32);
                            break;
                        case 3:
                            strL23 = e1.l(inParcel, i32);
                            break;
                        case 4:
                            c4Var = (c4) e1.k(inParcel, i32, c4.CREATOR);
                            break;
                        case 5:
                            jC8 = e1.C(inParcel, i32);
                            break;
                        case 6:
                            zY20 = e1.y(inParcel, i32);
                            break;
                        case 7:
                            strL24 = e1.l(inParcel, i32);
                            break;
                        case '\b':
                            uVar = (u) e1.k(inParcel, i32, u.CREATOR);
                            break;
                        case '\t':
                            jC9 = e1.C(inParcel, i32);
                            break;
                        case '\n':
                            uVar2 = (u) e1.k(inParcel, i32, u.CREATOR);
                            break;
                        case 11:
                            jC10 = e1.C(inParcel, i32);
                            break;
                        case '\f':
                            uVar3 = (u) e1.k(inParcel, i32, u.CREATOR);
                            break;
                        default:
                            e1.H(inParcel, i32);
                            break;
                    }
                }
                e1.t(inParcel, iL24);
                return new e(strL22, strL23, c4Var, jC8, zY20, strL24, uVar, jC9, uVar2, jC10, uVar3);
            case 28:
                int iL25 = e1.L(inParcel);
                Bundle bundleE4 = null;
                while (inParcel.dataPosition() < iL25) {
                    int i33 = inParcel.readInt();
                    if (((char) i33) != 1) {
                        e1.H(inParcel, i33);
                    } else {
                        bundleE4 = e1.e(inParcel, i33);
                    }
                }
                e1.t(inParcel, iL25);
                return new i(bundleE4);
            default:
                int iL26 = e1.L(inParcel);
                Bundle bundleE5 = null;
                while (inParcel.dataPosition() < iL26) {
                    int i34 = inParcel.readInt();
                    if (((char) i34) != 2) {
                        e1.H(inParcel, i34);
                    } else {
                        bundleE5 = e1.e(inParcel, i34);
                    }
                }
                e1.t(inParcel, iL26);
                return new x9.t(bundleE5);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f30376a) {
            case 0:
                return new SignInAccount[i4];
            case 1:
                return new l[i4];
            case 2:
                return new r8.a[i4];
            case 3:
                return new SignInConfiguration[i4];
            case 4:
                return new s7.a[i4];
            case 5:
                return new s7.d[i4];
            case 6:
                return new s8.a[i4];
            case 7:
                return new sc.a[i4];
            case 8:
                return new f[i4];
            case 9:
                return new u8.a[i4];
            case 10:
                return new u8.f[i4];
            case 11:
                return new u8.b[i4];
            case 12:
                return new v8.b[i4];
            case 13:
                return new v8.d[i4];
            case 14:
                return new s[i4];
            case 15:
                return new h[i4];
            case 16:
                return new n[i4];
            case 17:
                return new p[i4];
            case 18:
                return new k[i4];
            case 19:
                return new w8.s[i4];
            case 20:
                return new t[i4];
            case 21:
                return new w8.m[i4];
            case 22:
                return new h0[i4];
            case 23:
                return new w8.f[i4];
            case 24:
                return new g[i4];
            case 25:
                return new x7.a[i4];
            case 26:
                return new x9.d[i4];
            case 27:
                return new e[i4];
            case 28:
                return new i[i4];
            default:
                return new x9.t[i4];
        }
    }
}
