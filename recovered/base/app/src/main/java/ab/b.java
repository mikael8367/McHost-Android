package ab;

import android.os.Parcel;
import android.os.Parcelable;
import cf.e1;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    public /* synthetic */ b(int i4) {
        this.f331a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f331a) {
            case 0:
                int iL = e1.L(parcel);
                d dVar = null;
                x xVar = null;
                za.z zVar = null;
                while (parcel.dataPosition() < iL) {
                    int i4 = parcel.readInt();
                    char c10 = (char) i4;
                    if (c10 == 1) {
                        dVar = (d) e1.k(parcel, i4, d.CREATOR);
                    } else if (c10 == 2) {
                        xVar = (x) e1.k(parcel, i4, x.CREATOR);
                    } else if (c10 != 3) {
                        e1.H(parcel, i4);
                    } else {
                        zVar = (za.z) e1.k(parcel, i4, za.z.CREATOR);
                    }
                }
                e1.t(parcel, iL);
                y yVar = new y();
                yVar.f384a = dVar;
                yVar.f385b = xVar;
                yVar.f386c = zVar;
                return yVar;
            case 1:
                int iL2 = e1.L(parcel);
                String strL = null;
                String strL2 = null;
                String strL3 = null;
                String strL4 = null;
                String strL5 = null;
                String strL6 = null;
                String strL7 = null;
                boolean zY = false;
                while (parcel.dataPosition() < iL2) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 1:
                            strL = e1.l(parcel, i10);
                            break;
                        case 2:
                            strL2 = e1.l(parcel, i10);
                            break;
                        case 3:
                            strL5 = e1.l(parcel, i10);
                            break;
                        case 4:
                            strL4 = e1.l(parcel, i10);
                            break;
                        case 5:
                            strL3 = e1.l(parcel, i10);
                            break;
                        case 6:
                            strL6 = e1.l(parcel, i10);
                            break;
                        case 7:
                            zY = e1.y(parcel, i10);
                            break;
                        case '\b':
                            strL7 = e1.l(parcel, i10);
                            break;
                        default:
                            e1.H(parcel, i10);
                            break;
                    }
                }
                e1.t(parcel, iL2);
                return new z(strL, strL2, strL3, strL4, strL5, strL6, zY, strL7);
            case 2:
                int iL3 = e1.L(parcel);
                p0 p0Var = null;
                String strL8 = null;
                String strL9 = null;
                ArrayList arrayListP = null;
                ArrayList arrayListN = null;
                String strL10 = null;
                Boolean boolZ = null;
                e eVar = null;
                za.z zVar2 = null;
                n nVar = null;
                ArrayList arrayListP2 = null;
                boolean zY2 = false;
                z zVar3 = null;
                while (parcel.dataPosition() < iL3) {
                    int i11 = parcel.readInt();
                    ArrayList arrayList = arrayListP2;
                    switch ((char) i11) {
                        case 1:
                            p0Var = (p0) e1.k(parcel, i11, p0.CREATOR);
                            break;
                        case 2:
                            zVar3 = (z) e1.k(parcel, i11, z.CREATOR);
                            break;
                        case 3:
                            strL8 = e1.l(parcel, i11);
                            break;
                        case 4:
                            strL9 = e1.l(parcel, i11);
                            break;
                        case 5:
                            arrayListP = e1.p(parcel, i11, z.CREATOR);
                            break;
                        case 6:
                            arrayListN = e1.n(parcel, i11);
                            break;
                        case 7:
                            strL10 = e1.l(parcel, i11);
                            break;
                        case '\b':
                            boolZ = e1.z(parcel, i11);
                            break;
                        case '\t':
                            eVar = (e) e1.k(parcel, i11, e.CREATOR);
                            break;
                        case '\n':
                            zY2 = e1.y(parcel, i11);
                            break;
                        case 11:
                            zVar2 = (za.z) e1.k(parcel, i11, za.z.CREATOR);
                            break;
                        case '\f':
                            nVar = (n) e1.k(parcel, i11, n.CREATOR);
                            break;
                        case '\r':
                            arrayListP2 = e1.p(parcel, i11, za.y.CREATOR);
                            continue;
                        default:
                            e1.H(parcel, i11);
                            break;
                    }
                    arrayListP2 = arrayList;
                }
                e1.t(parcel, iL3);
                d dVar2 = new d();
                dVar2.f332a = p0Var;
                dVar2.f333b = zVar3;
                dVar2.f334c = strL8;
                dVar2.f335d = strL9;
                dVar2.f336e = arrayListP;
                dVar2.f337f = arrayListN;
                dVar2.C = strL10;
                dVar2.D = boolZ;
                dVar2.E = eVar;
                dVar2.F = zY2;
                dVar2.G = zVar2;
                dVar2.H = nVar;
                dVar2.I = arrayListP2;
                return dVar2;
            case 3:
                int iL4 = e1.L(parcel);
                long jC = 0;
                long jC2 = 0;
                while (parcel.dataPosition() < iL4) {
                    int i12 = parcel.readInt();
                    char c11 = (char) i12;
                    if (c11 == 1) {
                        jC = e1.C(parcel, i12);
                    } else if (c11 != 2) {
                        e1.H(parcel, i12);
                    } else {
                        jC2 = e1.C(parcel, i12);
                    }
                }
                e1.t(parcel, iL4);
                return new e(jC, jC2);
            case 4:
                int iL5 = e1.L(parcel);
                ArrayList arrayListP3 = null;
                ArrayList arrayListP4 = null;
                while (parcel.dataPosition() < iL5) {
                    int i13 = parcel.readInt();
                    char c12 = (char) i13;
                    if (c12 == 1) {
                        arrayListP3 = e1.p(parcel, i13, za.p.CREATOR);
                    } else if (c12 != 2) {
                        e1.H(parcel, i13);
                    } else {
                        arrayListP4 = e1.p(parcel, i13, za.r.CREATOR);
                    }
                }
                e1.t(parcel, iL5);
                return new n(arrayListP3, arrayListP4);
            default:
                int iL6 = e1.L(parcel);
                String strL11 = null;
                boolean zY3 = false;
                String strL12 = null;
                while (parcel.dataPosition() < iL6) {
                    int i14 = parcel.readInt();
                    char c13 = (char) i14;
                    if (c13 == 1) {
                        strL11 = e1.l(parcel, i14);
                    } else if (c13 == 2) {
                        strL12 = e1.l(parcel, i14);
                    } else if (c13 != 3) {
                        e1.H(parcel, i14);
                    } else {
                        zY3 = e1.y(parcel, i14);
                    }
                }
                e1.t(parcel, iL6);
                return new x(strL11, strL12, zY3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i4) {
        switch (this.f331a) {
            case 0:
                return new y[i4];
            case 1:
                return new z[i4];
            case 2:
                return new d[i4];
            case 3:
                return new e[i4];
            case 4:
                return new n[i4];
            default:
                return new x[i4];
        }
    }
}
