package h9;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import cf.e1;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.firebase.perf.metrics.Trace;
import ic.u;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23233a;

    public /* synthetic */ g(int i4) {
        this.f23233a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f23233a) {
            case 0:
                int iL = e1.L(parcel);
                PendingIntent pendingIntent = null;
                h hVar = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 1) {
                        pendingIntent = (PendingIntent) e1.k(parcel, i4, PendingIntent.CREATOR);
                    } else if (c10 != 2) {
                        e1.H(parcel, i4);
                    } else {
                        hVar = (h) e1.k(parcel, i4, h.CREATOR);
                    }
                }
                e1.t(parcel, iL);
                return new f(pendingIntent, hVar);
            case 1:
                int iL2 = e1.L(parcel);
                String strL = null;
                Bundle bundleE = null;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    char c11 = (char) i10;
                    if (c11 == 1) {
                        strL = e1.l(parcel, i10);
                    } else if (c11 != 2) {
                        e1.H(parcel, i10);
                    } else {
                        bundleE = e1.e(parcel, i10);
                    }
                }
                e1.t(parcel, iL2);
                return new h(bundleE, strL);
            case 2:
                int iL3 = e1.L(parcel);
                String strL2 = "";
                String strL3 = strL2;
                String strL4 = strL3;
                Bundle bundleE2 = null;
                Bundle bundleE3 = null;
                String strL5 = null;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            strL2 = e1.l(parcel, i11);
                            break;
                        case 2:
                            bundleE2 = e1.e(parcel, i11);
                            break;
                        case 3:
                            bundleE3 = e1.e(parcel, i11);
                            break;
                        case 4:
                            strL5 = e1.l(parcel, i11);
                            break;
                        case 5:
                            strL3 = e1.l(parcel, i11);
                            break;
                        case 6:
                            strL4 = e1.l(parcel, i11);
                            break;
                        default:
                            e1.H(parcel, i11);
                            break;
                    }
                }
                e1.t(parcel, iL3);
                return new i(strL2, bundleE2, bundleE3, strL5, strL3, strL4);
            case 3:
                int iL4 = e1.L(parcel);
                Bundle bundleE4 = null;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        e1.H(parcel, i12);
                    } else {
                        bundleE4 = e1.e(parcel, i12);
                    }
                }
                e1.t(parcel, iL4);
                return new j(bundleE4);
            case 4:
                int iL5 = e1.L(parcel);
                Bundle bundleE5 = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        e1.H(parcel, i13);
                    } else {
                        bundleE5 = e1.e(parcel, i13);
                    }
                }
                e1.t(parcel, iL5);
                return new k(bundleE5);
            case 5:
                int iL6 = e1.L(parcel);
                ArrayList arrayListP = null;
                Bundle bundleE6 = null;
                String strL6 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    char c12 = (char) i14;
                    if (c12 == 1) {
                        arrayListP = e1.p(parcel, i14, i.CREATOR);
                    } else if (c12 == 2) {
                        bundleE6 = e1.e(parcel, i14);
                    } else if (c12 == 3) {
                        strL6 = e1.l(parcel, i14);
                    } else if (c12 != 4) {
                        e1.H(parcel, i14);
                    } else {
                        resultReceiver = (ResultReceiver) e1.k(parcel, i14, ResultReceiver.CREATOR);
                    }
                }
                e1.t(parcel, iL6);
                return new GetCredentialRequest(arrayListP, bundleE6, strL6, resultReceiver);
            case 6:
                int iL7 = e1.L(parcel);
                Bundle bundleE7 = null;
                while (parcel.dataPosition() < iL7) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 1) {
                        e1.H(parcel, i15);
                    } else {
                        bundleE7 = e1.e(parcel, i15);
                    }
                }
                e1.t(parcel, iL7);
                return new l(bundleE7);
            case 7:
                int iL8 = e1.L(parcel);
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iL8) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        e1.H(parcel, i16);
                    } else {
                        pendingIntent2 = (PendingIntent) e1.k(parcel, i16, PendingIntent.CREATOR);
                    }
                }
                e1.t(parcel, iL8);
                return new m(pendingIntent2);
            case 8:
                int iL9 = e1.L(parcel);
                PendingIntent pendingIntent3 = null;
                while (parcel.dataPosition() < iL9) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        e1.H(parcel, i17);
                    } else {
                        pendingIntent3 = (PendingIntent) e1.k(parcel, i17, PendingIntent.CREATOR);
                    }
                }
                e1.t(parcel, iL9);
                return new n(pendingIntent3);
            case 9:
                int iL10 = e1.L(parcel);
                while (parcel.dataPosition() < iL10) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL10);
                return new o();
            case 10:
                int iL11 = e1.L(parcel);
                while (parcel.dataPosition() < iL11) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL11);
                return new p();
            case 11:
                int iL12 = e1.L(parcel);
                while (parcel.dataPosition() < iL12) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL12);
                return new q();
            case 12:
                int iL13 = e1.L(parcel);
                while (parcel.dataPosition() < iL13) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL13);
                return new r();
            case 13:
                int iL14 = e1.L(parcel);
                Bundle bundleE8 = null;
                while (parcel.dataPosition() < iL14) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 2) {
                        e1.H(parcel, i18);
                    } else {
                        bundleE8 = e1.e(parcel, i18);
                    }
                }
                e1.t(parcel, iL14);
                return new u(bundleE8);
            case 14:
                String string = parcel.readString();
                kotlin.jvm.internal.m.c(string);
                int i19 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i19);
                for (int i20 = 0; i20 < i19; i20++) {
                    String string2 = parcel.readString();
                    kotlin.jvm.internal.m.c(string2);
                    String string3 = parcel.readString();
                    kotlin.jvm.internal.m.c(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new n6.b(string, linkedHashMap);
            case 15:
                int iL15 = e1.L(parcel);
                String strL7 = null;
                int iB = 0;
                while (parcel.dataPosition() < iL15) {
                    int i21 = parcel.readInt();
                    char c13 = (char) i21;
                    if (c13 == 1) {
                        strL7 = e1.l(parcel, i21);
                    } else if (c13 != 2) {
                        e1.H(parcel, i21);
                    } else {
                        iB = e1.B(parcel, i21);
                    }
                }
                e1.t(parcel, iL15);
                return new n8.c(strL7, iB);
            case 16:
                return new ParcelImpl(parcel);
            case 17:
                int iL16 = e1.L(parcel);
                ArrayList arrayListP2 = null;
                String strL8 = null;
                Account account = null;
                String strL9 = null;
                String strL10 = null;
                Bundle bundleE9 = null;
                boolean zY = false;
                boolean zY2 = false;
                boolean zY3 = false;
                while (parcel.dataPosition() < iL16) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            arrayListP2 = e1.p(parcel, i22, Scope.CREATOR);
                            break;
                        case 2:
                            strL8 = e1.l(parcel, i22);
                            break;
                        case 3:
                            zY = e1.y(parcel, i22);
                            break;
                        case 4:
                            zY2 = e1.y(parcel, i22);
                            break;
                        case 5:
                            account = (Account) e1.k(parcel, i22, Account.CREATOR);
                            break;
                        case 6:
                            strL9 = e1.l(parcel, i22);
                            break;
                        case 7:
                            strL10 = e1.l(parcel, i22);
                            break;
                        case '\b':
                            zY3 = e1.y(parcel, i22);
                            break;
                        case '\t':
                            bundleE9 = e1.e(parcel, i22);
                            break;
                        default:
                            e1.H(parcel, i22);
                            break;
                    }
                }
                e1.t(parcel, iL16);
                return new AuthorizationRequest(arrayListP2, strL8, zY, zY2, account, strL9, strL10, zY3, bundleE9);
            case 18:
                int iL17 = e1.L(parcel);
                String strL11 = null;
                String strL12 = null;
                String strL13 = null;
                ArrayList arrayListN = null;
                GoogleSignInAccount googleSignInAccount = null;
                PendingIntent pendingIntent4 = null;
                while (parcel.dataPosition() < iL17) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 1:
                            strL11 = e1.l(parcel, i23);
                            break;
                        case 2:
                            strL12 = e1.l(parcel, i23);
                            break;
                        case 3:
                            strL13 = e1.l(parcel, i23);
                            break;
                        case 4:
                            arrayListN = e1.n(parcel, i23);
                            break;
                        case 5:
                            googleSignInAccount = (GoogleSignInAccount) e1.k(parcel, i23, GoogleSignInAccount.CREATOR);
                            break;
                        case 6:
                            pendingIntent4 = (PendingIntent) e1.k(parcel, i23, PendingIntent.CREATOR);
                            break;
                        default:
                            e1.H(parcel, i23);
                            break;
                    }
                }
                e1.t(parcel, iL17);
                return new p8.a(strL11, strL12, strL13, arrayListN, googleSignInAccount, pendingIntent4);
            case 19:
                int iL18 = e1.L(parcel);
                boolean zY4 = false;
                int iB2 = 0;
                boolean zY5 = false;
                p8.f fVar = null;
                p8.c cVar = null;
                String strL14 = null;
                p8.e eVar = null;
                p8.d dVar = null;
                while (parcel.dataPosition() < iL18) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            fVar = (p8.f) e1.k(parcel, i24, p8.f.CREATOR);
                            break;
                        case 2:
                            cVar = (p8.c) e1.k(parcel, i24, p8.c.CREATOR);
                            break;
                        case 3:
                            strL14 = e1.l(parcel, i24);
                            break;
                        case 4:
                            zY4 = e1.y(parcel, i24);
                            break;
                        case 5:
                            iB2 = e1.B(parcel, i24);
                            break;
                        case 6:
                            eVar = (p8.e) e1.k(parcel, i24, p8.e.CREATOR);
                            break;
                        case 7:
                            dVar = (p8.d) e1.k(parcel, i24, p8.d.CREATOR);
                            break;
                        case '\b':
                            zY5 = e1.y(parcel, i24);
                            break;
                        default:
                            e1.H(parcel, i24);
                            break;
                    }
                }
                e1.t(parcel, iL18);
                return new p8.g(fVar, cVar, strL14, zY4, iB2, eVar, dVar, zY5);
            case 20:
                int iL19 = e1.L(parcel);
                PendingIntent pendingIntent5 = null;
                while (parcel.dataPosition() < iL19) {
                    int i25 = parcel.readInt();
                    if (((char) i25) != 1) {
                        e1.H(parcel, i25);
                    } else {
                        pendingIntent5 = (PendingIntent) e1.k(parcel, i25, PendingIntent.CREATOR);
                    }
                }
                e1.t(parcel, iL19);
                return new p8.h(pendingIntent5);
            case 21:
                int iL20 = e1.L(parcel);
                boolean zY6 = false;
                boolean zY7 = false;
                boolean zY8 = false;
                String strL15 = null;
                String strL16 = null;
                String strL17 = null;
                ArrayList arrayListN2 = null;
                while (parcel.dataPosition() < iL20) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 1:
                            zY6 = e1.y(parcel, i26);
                            break;
                        case 2:
                            strL15 = e1.l(parcel, i26);
                            break;
                        case 3:
                            strL16 = e1.l(parcel, i26);
                            break;
                        case 4:
                            zY7 = e1.y(parcel, i26);
                            break;
                        case 5:
                            strL17 = e1.l(parcel, i26);
                            break;
                        case 6:
                            arrayListN2 = e1.n(parcel, i26);
                            break;
                        case 7:
                            zY8 = e1.y(parcel, i26);
                            break;
                        default:
                            e1.H(parcel, i26);
                            break;
                    }
                }
                e1.t(parcel, iL20);
                return new p8.c(zY6, strL15, strL16, zY7, strL17, arrayListN2, zY8);
            case 22:
                int iL21 = e1.L(parcel);
                String strL18 = null;
                boolean zY9 = false;
                while (parcel.dataPosition() < iL21) {
                    int i27 = parcel.readInt();
                    char c14 = (char) i27;
                    if (c14 == 1) {
                        zY9 = e1.y(parcel, i27);
                    } else if (c14 != 2) {
                        e1.H(parcel, i27);
                    } else {
                        strL18 = e1.l(parcel, i27);
                    }
                }
                e1.t(parcel, iL21);
                return new p8.d(zY9, strL18);
            case 23:
                int iL22 = e1.L(parcel);
                byte[] bArrF = null;
                boolean zY10 = false;
                String strL19 = null;
                while (parcel.dataPosition() < iL22) {
                    int i28 = parcel.readInt();
                    char c15 = (char) i28;
                    if (c15 == 1) {
                        zY10 = e1.y(parcel, i28);
                    } else if (c15 == 2) {
                        bArrF = e1.f(parcel, i28);
                    } else if (c15 != 3) {
                        e1.H(parcel, i28);
                    } else {
                        strL19 = e1.l(parcel, i28);
                    }
                }
                e1.t(parcel, iL22);
                return new p8.e(strL19, zY10, bArrF);
            case 24:
                int iL23 = e1.L(parcel);
                boolean zY11 = false;
                while (parcel.dataPosition() < iL23) {
                    int i29 = parcel.readInt();
                    if (((char) i29) != 1) {
                        e1.H(parcel, i29);
                    } else {
                        zY11 = e1.y(parcel, i29);
                    }
                }
                e1.t(parcel, iL23);
                return new p8.f(zY11);
            case 25:
                int iL24 = e1.L(parcel);
                String strL20 = null;
                String strL21 = null;
                String strL22 = null;
                String strL23 = null;
                Uri uri = null;
                String strL24 = null;
                String strL25 = null;
                String strL26 = null;
                g9.i iVar = null;
                while (parcel.dataPosition() < iL24) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 1:
                            strL20 = e1.l(parcel, i30);
                            break;
                        case 2:
                            strL21 = e1.l(parcel, i30);
                            break;
                        case 3:
                            strL22 = e1.l(parcel, i30);
                            break;
                        case 4:
                            strL23 = e1.l(parcel, i30);
                            break;
                        case 5:
                            uri = (Uri) e1.k(parcel, i30, Uri.CREATOR);
                            break;
                        case 6:
                            strL24 = e1.l(parcel, i30);
                            break;
                        case 7:
                            strL25 = e1.l(parcel, i30);
                            break;
                        case '\b':
                            strL26 = e1.l(parcel, i30);
                            break;
                        case '\t':
                            iVar = (g9.i) e1.k(parcel, i30, g9.i.CREATOR);
                            break;
                        default:
                            e1.H(parcel, i30);
                            break;
                    }
                }
                e1.t(parcel, iL24);
                return new p8.i(strL20, strL21, strL22, strL23, uri, strL24, strL25, strL26, iVar);
            case 26:
                return new pc.d(parcel);
            case 27:
                return new Trace(parcel, false);
            case 28:
                int iL25 = e1.L(parcel);
                String strL27 = null;
                String strL28 = null;
                String strL29 = null;
                String strL30 = null;
                Uri uri2 = null;
                String strL31 = null;
                String strL32 = null;
                ArrayList arrayListP3 = null;
                String strL33 = null;
                String strL34 = null;
                long jC = 0;
                while (parcel.dataPosition() < iL25) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case 2:
                            strL27 = e1.l(parcel, i31);
                            break;
                        case 3:
                            strL28 = e1.l(parcel, i31);
                            break;
                        case 4:
                            strL29 = e1.l(parcel, i31);
                            break;
                        case 5:
                            strL30 = e1.l(parcel, i31);
                            break;
                        case 6:
                            uri2 = (Uri) e1.k(parcel, i31, Uri.CREATOR);
                            break;
                        case 7:
                            strL31 = e1.l(parcel, i31);
                            break;
                        case '\b':
                            jC = e1.C(parcel, i31);
                            break;
                        case '\t':
                            strL32 = e1.l(parcel, i31);
                            break;
                        case '\n':
                            arrayListP3 = e1.p(parcel, i31, Scope.CREATOR);
                            break;
                        case 11:
                            strL33 = e1.l(parcel, i31);
                            break;
                        case '\f':
                            strL34 = e1.l(parcel, i31);
                            break;
                        default:
                            e1.H(parcel, i31);
                            break;
                    }
                }
                e1.t(parcel, iL25);
                return new GoogleSignInAccount(strL27, strL28, strL29, strL30, uri2, strL31, jC, strL32, arrayListP3, strL33, strL34);
            default:
                int iL26 = e1.L(parcel);
                ArrayList arrayListP4 = null;
                ArrayList arrayListP5 = null;
                Account account2 = null;
                String strL35 = null;
                String strL36 = null;
                String strL37 = null;
                int iB3 = 0;
                boolean zY12 = false;
                boolean zY13 = false;
                boolean zY14 = false;
                while (parcel.dataPosition() < iL26) {
                    int i32 = parcel.readInt();
                    switch ((char) i32) {
                        case 1:
                            iB3 = e1.B(parcel, i32);
                            break;
                        case 2:
                            arrayListP5 = e1.p(parcel, i32, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) e1.k(parcel, i32, Account.CREATOR);
                            break;
                        case 4:
                            zY12 = e1.y(parcel, i32);
                            break;
                        case 5:
                            zY13 = e1.y(parcel, i32);
                            break;
                        case 6:
                            zY14 = e1.y(parcel, i32);
                            break;
                        case 7:
                            strL35 = e1.l(parcel, i32);
                            break;
                        case '\b':
                            strL36 = e1.l(parcel, i32);
                            break;
                        case '\t':
                            arrayListP4 = e1.p(parcel, i32, r8.a.CREATOR);
                            break;
                        case '\n':
                            strL37 = e1.l(parcel, i32);
                            break;
                        default:
                            e1.H(parcel, i32);
                            break;
                    }
                }
                e1.t(parcel, iL26);
                return new GoogleSignInOptions(iB3, arrayListP5, account2, zY12, zY13, zY14, strL35, strL36, GoogleSignInOptions.f(arrayListP4), strL37);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f23233a) {
            case 0:
                return new f[i4];
            case 1:
                return new h[i4];
            case 2:
                return new i[i4];
            case 3:
                return new j[i4];
            case 4:
                return new k[i4];
            case 5:
                return new GetCredentialRequest[i4];
            case 6:
                return new l[i4];
            case 7:
                return new m[i4];
            case 8:
                return new n[i4];
            case 9:
                return new o[i4];
            case 10:
                return new p[i4];
            case 11:
                return new q[i4];
            case 12:
                return new r[i4];
            case 13:
                return new u[i4];
            case 14:
                return new n6.b[i4];
            case 15:
                return new n8.c[i4];
            case 16:
                return new ParcelImpl[i4];
            case 17:
                return new AuthorizationRequest[i4];
            case 18:
                return new p8.a[i4];
            case 19:
                return new p8.g[i4];
            case 20:
                return new p8.h[i4];
            case 21:
                return new p8.c[i4];
            case 22:
                return new p8.d[i4];
            case 23:
                return new p8.e[i4];
            case 24:
                return new p8.f[i4];
            case 25:
                return new p8.i[i4];
            case 26:
                return new pc.d[i4];
            case 27:
                return new Trace[i4];
            case 28:
                return new GoogleSignInAccount[i4];
            default:
                return new GoogleSignInOptions[i4];
        }
    }
}
