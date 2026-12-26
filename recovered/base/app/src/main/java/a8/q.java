package a8;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import cf.e1;
import g4.d0;
import g4.h0;
import g4.z;
import java.util.ArrayList;
import q9.j0;
import w8.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f319a;

    public /* synthetic */ q(int i4) {
        this.f319a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f319a) {
            case 0:
                int iL = e1.L(parcel);
                int iB = 0;
                int iB2 = 0;
                boolean zY = false;
                boolean zY2 = false;
                String strL = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 2) {
                        strL = e1.l(parcel, i4);
                    } else if (c10 == 3) {
                        iB = e1.B(parcel, i4);
                    } else if (c10 == 4) {
                        iB2 = e1.B(parcel, i4);
                    } else if (c10 == 5) {
                        zY = e1.y(parcel, i4);
                    } else if (c10 != 6) {
                        e1.H(parcel, i4);
                    } else {
                        zY2 = e1.y(parcel, i4);
                    }
                }
                e1.t(parcel, iL);
                return new a(strL, iB, iB2, zY, zY2);
            case 1:
                int iL2 = e1.L(parcel);
                Intent intent = null;
                int iB3 = 0;
                int iB4 = 0;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    char c11 = (char) i10;
                    if (c11 == 1) {
                        iB3 = e1.B(parcel, i10);
                    } else if (c11 == 2) {
                        iB4 = e1.B(parcel, i10);
                    } else if (c11 != 3) {
                        e1.H(parcel, i10);
                    } else {
                        intent = (Intent) e1.k(parcel, i10, Intent.CREATOR);
                    }
                }
                e1.t(parcel, iL2);
                return new aa.b(iB3, iB4, intent);
            case 2:
                int iL3 = e1.L(parcel);
                ArrayList arrayListN = null;
                String strL2 = null;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    char c12 = (char) i11;
                    if (c12 == 1) {
                        arrayListN = e1.n(parcel, i11);
                    } else if (c12 != 2) {
                        e1.H(parcel, i11);
                    } else {
                        strL2 = e1.l(parcel, i11);
                    }
                }
                e1.t(parcel, iL3);
                return new aa.e(strL2, arrayListN);
            case 3:
                int iL4 = e1.L(parcel);
                v8.b bVar = null;
                int iB5 = 0;
                t tVar = null;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    char c13 = (char) i12;
                    if (c13 == 1) {
                        iB5 = e1.B(parcel, i12);
                    } else if (c13 == 2) {
                        bVar = (v8.b) e1.k(parcel, i12, v8.b.CREATOR);
                    } else if (c13 != 3) {
                        e1.H(parcel, i12);
                    } else {
                        tVar = (t) e1.k(parcel, i12, t.CREATOR);
                    }
                }
                e1.t(parcel, iL4);
                return new aa.f(iB5, bVar, tVar);
            case 4:
                return new da.a(parcel);
            case 5:
                return new fa.b((PendingIntent) parcel.readParcelable(fa.a.class.getClassLoader()), parcel.readInt() != 0);
            case 6:
                kotlin.jvm.internal.m.f(parcel, "parcel");
                return new g.a(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            case 7:
                kotlin.jvm.internal.m.f(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                kotlin.jvm.internal.m.c(parcelable);
                return new g.k((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 8:
                return new g4.b(parcel);
            case 9:
                return new g4.c(parcel);
            case 10:
                z zVar = new z();
                zVar.f22056a = parcel.readString();
                zVar.f22057b = parcel.readInt();
                return zVar;
            case 11:
                d0 d0Var = new d0();
                d0Var.f21954e = null;
                d0Var.f21955f = new ArrayList();
                d0Var.C = new ArrayList();
                d0Var.f21950a = parcel.createStringArrayList();
                d0Var.f21951b = parcel.createStringArrayList();
                d0Var.f21952c = (g4.b[]) parcel.createTypedArray(g4.b.CREATOR);
                d0Var.f21953d = parcel.readInt();
                d0Var.f21954e = parcel.readString();
                d0Var.f21955f = parcel.createStringArrayList();
                d0Var.C = parcel.createTypedArrayList(g4.c.CREATOR);
                d0Var.D = parcel.createTypedArrayList(z.CREATOR);
                return d0Var;
            case 12:
                return new h0(parcel);
            case 13:
                int iL5 = e1.L(parcel);
                String strL3 = null;
                String strL4 = null;
                byte[] bArrF = null;
                g9.d dVar = null;
                g9.c cVar = null;
                g9.e eVar = null;
                g9.a aVar = null;
                String strL5 = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strL3 = e1.l(parcel, i13);
                            break;
                        case 2:
                            strL4 = e1.l(parcel, i13);
                            break;
                        case 3:
                            bArrF = e1.f(parcel, i13);
                            break;
                        case 4:
                            dVar = (g9.d) e1.k(parcel, i13, g9.d.CREATOR);
                            break;
                        case 5:
                            cVar = (g9.c) e1.k(parcel, i13, g9.c.CREATOR);
                            break;
                        case 6:
                            eVar = (g9.e) e1.k(parcel, i13, g9.e.CREATOR);
                            break;
                        case 7:
                            aVar = (g9.a) e1.k(parcel, i13, g9.a.CREATOR);
                            break;
                        case '\b':
                            strL5 = e1.l(parcel, i13);
                            break;
                        case '\t':
                            e1.l(parcel, i13);
                            break;
                        default:
                            e1.H(parcel, i13);
                            break;
                    }
                }
                e1.t(parcel, iL5);
                return new g9.i(strL3, strL4, bArrF, dVar, cVar, eVar, aVar, strL5);
            case 14:
                int iL6 = e1.L(parcel);
                ArrayList arrayListP = null;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    if (((char) i14) != 1) {
                        e1.H(parcel, i14);
                    } else {
                        arrayListP = e1.p(parcel, i14, g9.k.CREATOR);
                    }
                }
                e1.t(parcel, iL6);
                return new g9.j(arrayListP);
            case 15:
                int iL7 = e1.L(parcel);
                int iB6 = 0;
                short s3 = 0;
                short s10 = 0;
                while (parcel.dataPosition() < iL7) {
                    int i15 = parcel.readInt();
                    char c14 = (char) i15;
                    if (c14 == 1) {
                        iB6 = e1.B(parcel, i15);
                    } else if (c14 == 2) {
                        e1.N(parcel, i15, 4);
                        s3 = (short) parcel.readInt();
                    } else if (c14 != 3) {
                        e1.H(parcel, i15);
                    } else {
                        e1.N(parcel, i15, 4);
                        s10 = (short) parcel.readInt();
                    }
                }
                e1.t(parcel, iL7);
                return new g9.k(iB6, s3, s10);
            case 16:
                int iL8 = e1.L(parcel);
                g9.j jVar = null;
                g9.l lVar = null;
                g9.b bVar2 = null;
                g9.m mVar = null;
                String strL6 = null;
                while (parcel.dataPosition() < iL8) {
                    int i16 = parcel.readInt();
                    char c15 = (char) i16;
                    if (c15 == 1) {
                        jVar = (g9.j) e1.k(parcel, i16, g9.j.CREATOR);
                    } else if (c15 == 2) {
                        lVar = (g9.l) e1.k(parcel, i16, g9.l.CREATOR);
                    } else if (c15 == 3) {
                        bVar2 = (g9.b) e1.k(parcel, i16, g9.b.CREATOR);
                    } else if (c15 == 4) {
                        mVar = (g9.m) e1.k(parcel, i16, g9.m.CREATOR);
                    } else if (c15 != 5) {
                        e1.H(parcel, i16);
                    } else {
                        strL6 = e1.l(parcel, i16);
                    }
                }
                e1.t(parcel, iL8);
                return new g9.a(jVar, lVar, bVar2, mVar, strL6);
            case 17:
                int iL9 = e1.L(parcel);
                boolean zY3 = false;
                while (parcel.dataPosition() < iL9) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        e1.H(parcel, i17);
                    } else {
                        zY3 = e1.y(parcel, i17);
                    }
                }
                e1.t(parcel, iL9);
                return new g9.b(zY3);
            case 18:
                int iL10 = e1.L(parcel);
                byte[] bArrF2 = null;
                byte[] bArrF3 = null;
                while (parcel.dataPosition() < iL10) {
                    int i18 = parcel.readInt();
                    char c16 = (char) i18;
                    if (c16 == 1) {
                        bArrF2 = e1.f(parcel, i18);
                    } else if (c16 != 2) {
                        e1.H(parcel, i18);
                    } else {
                        bArrF3 = e1.f(parcel, i18);
                    }
                }
                e1.t(parcel, iL10);
                return new g9.l(bArrF2 == null ? null : j0.i(bArrF2.length, bArrF2), bArrF3 != null ? j0.i(bArrF3.length, bArrF3) : null);
            case 19:
                int iL11 = e1.L(parcel);
                boolean zY4 = false;
                byte[] bArrF4 = null;
                while (parcel.dataPosition() < iL11) {
                    int i19 = parcel.readInt();
                    char c17 = (char) i19;
                    if (c17 == 1) {
                        zY4 = e1.y(parcel, i19);
                    } else if (c17 != 2) {
                        e1.H(parcel, i19);
                    } else {
                        bArrF4 = e1.f(parcel, i19);
                    }
                }
                e1.t(parcel, iL11);
                return new g9.m(zY4, bArrF4 != null ? j0.i(bArrF4.length, bArrF4) : null);
            case 20:
                int iL12 = e1.L(parcel);
                byte[] bArrF5 = null;
                byte[] bArrF6 = null;
                byte[] bArrF7 = null;
                byte[] bArrF8 = null;
                byte[] bArrF9 = null;
                while (parcel.dataPosition() < iL12) {
                    int i20 = parcel.readInt();
                    char c18 = (char) i20;
                    if (c18 == 2) {
                        bArrF5 = e1.f(parcel, i20);
                    } else if (c18 == 3) {
                        bArrF6 = e1.f(parcel, i20);
                    } else if (c18 == 4) {
                        bArrF7 = e1.f(parcel, i20);
                    } else if (c18 == 5) {
                        bArrF8 = e1.f(parcel, i20);
                    } else if (c18 != 6) {
                        e1.H(parcel, i20);
                    } else {
                        bArrF9 = e1.f(parcel, i20);
                    }
                }
                e1.t(parcel, iL12);
                return new g9.c(bArrF5, bArrF6, bArrF7, bArrF8, bArrF9);
            case 21:
                int iL13 = e1.L(parcel);
                byte[] bArrF10 = null;
                byte[] bArrF11 = null;
                byte[] bArrF12 = null;
                String[] strArrM = null;
                while (parcel.dataPosition() < iL13) {
                    int i21 = parcel.readInt();
                    char c19 = (char) i21;
                    if (c19 == 2) {
                        bArrF10 = e1.f(parcel, i21);
                    } else if (c19 == 3) {
                        bArrF11 = e1.f(parcel, i21);
                    } else if (c19 == 4) {
                        bArrF12 = e1.f(parcel, i21);
                    } else if (c19 != 5) {
                        e1.H(parcel, i21);
                    } else {
                        strArrM = e1.m(parcel, i21);
                    }
                }
                e1.t(parcel, iL13);
                return new g9.d(bArrF10, bArrF11, bArrF12, strArrM);
            case 22:
                int iL14 = e1.L(parcel);
                int iB7 = 0;
                String strL7 = null;
                int iB8 = 0;
                while (parcel.dataPosition() < iL14) {
                    int i22 = parcel.readInt();
                    char c20 = (char) i22;
                    if (c20 == 2) {
                        iB7 = e1.B(parcel, i22);
                    } else if (c20 == 3) {
                        strL7 = e1.l(parcel, i22);
                    } else if (c20 != 4) {
                        e1.H(parcel, i22);
                    } else {
                        iB8 = e1.B(parcel, i22);
                    }
                }
                e1.t(parcel, iL14);
                return new g9.e(iB7, iB8, strL7);
            case 23:
                try {
                    return g9.h.a(parcel.readInt());
                } catch (g9.g e10) {
                    throw new IllegalArgumentException(e10);
                }
            case 24:
                h3.h hVar = new h3.h(parcel);
                hVar.f23092a = parcel.readInt();
                return hVar;
            case 25:
                int iL15 = e1.L(parcel);
                boolean zY5 = false;
                while (parcel.dataPosition() < iL15) {
                    int i23 = parcel.readInt();
                    if (((char) i23) != 1) {
                        e1.H(parcel, i23);
                    } else {
                        zY5 = e1.y(parcel, i23);
                    }
                }
                e1.t(parcel, iL15);
                return new h9.a(zY5);
            case 26:
                int iL16 = e1.L(parcel);
                while (parcel.dataPosition() < iL16) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL16);
                return new h9.b();
            case 27:
                int iL17 = e1.L(parcel);
                while (parcel.dataPosition() < iL17) {
                    e1.H(parcel, parcel.readInt());
                }
                e1.t(parcel, iL17);
                return new h9.c();
            case 28:
                int iL18 = e1.L(parcel);
                boolean zY6 = false;
                while (parcel.dataPosition() < iL18) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 1) {
                        e1.H(parcel, i24);
                    } else {
                        zY6 = e1.y(parcel, i24);
                    }
                }
                e1.t(parcel, iL18);
                return new h9.d(zY6);
            default:
                int iL19 = e1.L(parcel);
                boolean zY7 = false;
                while (parcel.dataPosition() < iL19) {
                    int i25 = parcel.readInt();
                    if (((char) i25) != 1) {
                        e1.H(parcel, i25);
                    } else {
                        zY7 = e1.y(parcel, i25);
                    }
                }
                e1.t(parcel, iL19);
                return new h9.e(zY7);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f319a) {
            case 0:
                return new a[i4];
            case 1:
                return new aa.b[i4];
            case 2:
                return new aa.e[i4];
            case 3:
                return new aa.f[i4];
            case 4:
                return new da.a[i4];
            case 5:
                return new fa.a[i4];
            case 6:
                return new g.a[i4];
            case 7:
                return new g.k[i4];
            case 8:
                return new g4.b[i4];
            case 9:
                return new g4.c[i4];
            case 10:
                return new z[i4];
            case 11:
                return new d0[i4];
            case 12:
                return new h0[i4];
            case 13:
                return new g9.i[i4];
            case 14:
                return new g9.j[i4];
            case 15:
                return new g9.k[i4];
            case 16:
                return new g9.a[i4];
            case 17:
                return new g9.b[i4];
            case 18:
                return new g9.l[i4];
            case 19:
                return new g9.m[i4];
            case 20:
                return new g9.c[i4];
            case 21:
                return new g9.d[i4];
            case 22:
                return new g9.e[i4];
            case 23:
                return new g9.h[i4];
            case 24:
                return new h3.h[i4];
            case 25:
                return new h9.a[i4];
            case 26:
                return new h9.b[i4];
            case 27:
                return new h9.c[i4];
            case 28:
                return new h9.d[i4];
            default:
                return new h9.e[i4];
        }
    }
}
