package a2;

import android.graphics.Matrix;
import android.graphics.Shader;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d1.k0;
import d1.l0;
import d1.o0;
import java.util.ArrayList;
import java.util.List;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final we.d f90a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f91b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f92c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f93d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f94e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f95f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f96g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f97h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public l(we.d dVar, long j, int i4, boolean z2) {
        boolean z8;
        int iG;
        this.f90a = dVar;
        this.f91b = i4;
        if (m2.a.j(j) != 0 || m2.a.i(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) dVar.f34994f;
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        while (true) {
            if (i10 >= size) {
                z8 = false;
                break;
            }
            o oVar = (o) arrayList2.get(i10);
            i2.c cVar = oVar.f107a;
            int iH = m2.a.h(j);
            if (m2.a.c(j)) {
                iG = m2.a.g(j) - ((int) Math.ceil(f10));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = m2.a.g(j);
            }
            b bVar = new b(cVar, this.f91b - i11, z2, cf.v.b(iH, iG, 5));
            float fB = bVar.b() + f10;
            b2.x xVar = bVar.f56d;
            int i12 = i11 + xVar.f1899d;
            arrayList.add(new n(bVar, oVar.f108b, oVar.f109c, i11, i12, f10, fB));
            if (xVar.f1897b || (i12 == this.f91b && i10 != th.B((ArrayList) this.f90a.f34994f))) {
                z8 = true;
                i11 = i12;
                f10 = fB;
                break;
            } else {
                i10++;
                i11 = i12;
                f10 = fB;
            }
        }
        this.f94e = f10;
        this.f95f = i11;
        this.f92c = z8;
        this.f97h = arrayList;
        this.f93d = m2.a.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            n nVar = (n) arrayList.get(i13);
            ?? r7 = nVar.f100a.f58f;
            ArrayList arrayList4 = new ArrayList(r7.size());
            int size3 = r7.size();
            for (int i14 = 0; i14 < size3; i14++) {
                c1.d dVar2 = (c1.d) r7.get(i14);
                arrayList4.add(dVar2 != null ? dVar2.g(d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVar.f105f)) : null);
            }
            wf.r.Y(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.f90a.f34991c).size()) {
            int size4 = ((List) this.f90a.f34991c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i15 = 0; i15 < size4; i15++) {
                arrayList5.add(null);
            }
            arrayList3 = wf.m.A0(arrayList5, arrayList3);
        }
        this.f96g = arrayList3;
    }

    public static void a(l lVar, d1.s sVar, long j, l0 l0Var, l2.j jVar, f1.e eVar) {
        sVar.g();
        ArrayList arrayList = lVar.f97h;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) arrayList.get(i4);
            nVar.f100a.e(sVar, j, l0Var, jVar, eVar);
            sVar.o(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVar.f100a.b());
        }
        sVar.q();
    }

    public static void b(l lVar, d1.s sVar, d1.q qVar, float f10, l0 l0Var, l2.j jVar, f1.e eVar) {
        sVar.g();
        ArrayList arrayList = lVar.f97h;
        if (arrayList.size() <= 1 || (qVar instanceof o0)) {
            i2.g.a(lVar, sVar, qVar, f10, l0Var, jVar, eVar);
        } else if (qVar instanceof k0) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i4 = 0; i4 < size; i4++) {
                n nVar = (n) arrayList.get(i4);
                fB += nVar.f100a.b();
                fMax = Math.max(fMax, nVar.f100a.c());
            }
            Shader shaderB = ((k0) qVar).b(a2.a(fMax, fB));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i10 = 0; i10 < size2; i10++) {
                b bVar = ((n) arrayList.get(i10)).f100a;
                bVar.f(sVar, new d1.r(shaderB), f10, l0Var, jVar, eVar);
                sVar.o(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, bVar.b());
                matrix.setTranslate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -bVar.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        sVar.q();
    }

    public final void c(int i4) {
        we.d dVar = this.f90a;
        if (i4 < 0 || i4 >= ((g) dVar.f34990b).f79a.length()) {
            StringBuilder sbD = x8.b.d("offset(", i4, ") is out of bounds [0, ");
            sbD.append(((g) dVar.f34990b).f79a.length());
            sbD.append(')');
            throw new IllegalArgumentException(sbD.toString().toString());
        }
    }

    public final void d(int i4) {
        we.d dVar = this.f90a;
        if (i4 < 0 || i4 > ((g) dVar.f34990b).f79a.length()) {
            StringBuilder sbD = x8.b.d("offset(", i4, ") is out of bounds [0, ");
            sbD.append(((g) dVar.f34990b).f79a.length());
            sbD.append(']');
            throw new IllegalArgumentException(sbD.toString().toString());
        }
    }

    public final void e(int i4) {
        int i10 = this.f95f;
        if (i4 < 0 || i4 >= i10) {
            throw new IllegalArgumentException(("lineIndex(" + i4 + ") is out of bounds [0, " + i10 + ')').toString());
        }
    }
}
