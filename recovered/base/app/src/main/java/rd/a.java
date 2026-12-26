package rd;

import com.google.android.gms.internal.ads.a3;
import ea.z;
import fe.c;
import id.b;
import id.d;
import id.e;
import id.i;
import id.k;
import id.m;
import id.n;
import id.o;
import java.util.List;
import java.util.Map;
import od.f;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o[] f31581b = new o[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31582a = new c(1);

    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    @Override // id.k
    public final m a(b bVar, Map map) throws id.c, e, i {
        bb.a aVarB;
        o[] oVarArr;
        c cVar = this.f31582a;
        if (map == null || !map.containsKey(d.f23843b)) {
            od.b bVarA = bVar.a();
            v vVar = new v(bVarA);
            o[] oVarArrB = ((a3) vVar.f31916c).b();
            o oVar = oVarArrB[0];
            o oVar2 = oVarArrB[1];
            o oVar3 = oVarArrB[3];
            o oVar4 = oVarArrB[2];
            int iK = vVar.k(oVar, oVar2);
            int iK2 = vVar.k(oVar2, oVar3);
            int iK3 = vVar.k(oVar3, oVar4);
            int iK4 = vVar.k(oVar4, oVar);
            o[] oVarArr2 = {oVar4, oVar, oVar2, oVar3};
            if (iK > iK2) {
                oVarArr2[0] = oVar;
                oVarArr2[1] = oVar2;
                oVarArr2[2] = oVar3;
                oVarArr2[3] = oVar4;
                iK = iK2;
            }
            if (iK > iK3) {
                oVarArr2[0] = oVar2;
                oVarArr2[1] = oVar3;
                oVarArr2[2] = oVar4;
                oVarArr2[3] = oVar;
            } else {
                iK3 = iK;
            }
            if (iK3 > iK4) {
                oVarArr2[0] = oVar3;
                oVarArr2[1] = oVar4;
                oVarArr2[2] = oVar;
                oVarArr2[3] = oVar2;
            }
            o oVar5 = oVarArr2[0];
            o oVar6 = oVarArr2[1];
            o oVar7 = oVarArr2[2];
            o oVar8 = oVarArr2[3];
            int iK5 = (vVar.k(oVar5, oVar8) + 1) << 2;
            if (vVar.k(v.i(oVar6, oVar7, iK5), oVar5) < vVar.k(v.i(oVar7, oVar6, iK5), oVar8)) {
                oVarArr2[0] = oVar5;
                oVarArr2[1] = oVar6;
                oVarArr2[2] = oVar7;
                oVarArr2[3] = oVar8;
            } else {
                oVarArr2[0] = oVar6;
                oVarArr2[1] = oVar7;
                oVarArr2[2] = oVar8;
                oVarArr2[3] = oVar5;
            }
            o oVar9 = oVarArr2[0];
            o oVar10 = oVarArr2[1];
            o oVar11 = oVarArr2[2];
            o oVar12 = oVarArr2[3];
            int iK6 = vVar.k(oVar9, oVar12);
            o oVarI = v.i(oVar9, oVar10, (vVar.k(oVar10, oVar12) + 1) << 2);
            o oVarI2 = v.i(oVar11, oVar10, (iK6 + 1) << 2);
            int iK7 = vVar.k(oVarI, oVar12);
            int iK8 = vVar.k(oVarI2, oVar12);
            float f10 = oVar12.f23873a;
            float f11 = oVar11.f23873a;
            float f12 = oVar10.f23873a;
            float f13 = iK7 + 1;
            float f14 = oVar12.f23874b;
            float f15 = oVar11.f23874b;
            float f16 = oVar10.f23874b;
            o oVar13 = new o(((f11 - f12) / f13) + f10, ((f15 - f16) / f13) + f14);
            float f17 = oVar9.f23873a - f12;
            float f18 = iK8 + 1;
            o oVar14 = new o((f17 / f18) + f10, ((oVar9.f23874b - f16) / f18) + f14);
            if (vVar.f(oVar13)) {
                if (vVar.f(oVar14) && vVar.k(oVarI2, oVar13) + vVar.k(oVarI, oVar13) <= vVar.k(oVarI2, oVar14) + vVar.k(oVarI, oVar14)) {
                    oVar13 = oVar14;
                }
            } else if (vVar.f(oVar14)) {
                oVar13 = oVar14;
            } else {
                oVar13 = null;
            }
            oVarArr2[3] = oVar13;
            if (oVar13 == null) {
                throw i.f23856c;
            }
            o oVar15 = oVarArr2[0];
            o oVar16 = oVarArr2[1];
            o oVar17 = oVarArr2[2];
            int iK9 = vVar.k(oVar15, oVar13) + 1;
            o oVarI3 = v.i(oVar15, oVar16, (vVar.k(oVar17, oVar13) + 1) << 2);
            o oVarI4 = v.i(oVar17, oVar16, iK9 << 2);
            int iK10 = vVar.k(oVarI3, oVar13);
            int i4 = iK10 + 1;
            int iK11 = vVar.k(oVarI4, oVar13);
            int i10 = iK11 + 1;
            if ((i4 & 1) == 1) {
                i4 = iK10 + 2;
            }
            if ((i10 & 1) == 1) {
                i10 = iK11 + 2;
            }
            float f19 = (((oVar15.f23873a + oVar16.f23873a) + oVar17.f23873a) + oVar13.f23873a) / 4.0f;
            float f20 = (((oVar15.f23874b + oVar16.f23874b) + oVar17.f23874b) + oVar13.f23874b) / 4.0f;
            o oVarH = v.h(oVar15, f19, f20);
            o oVarH2 = v.h(oVar16, f19, f20);
            o oVarH3 = v.h(oVar17, f19, f20);
            o oVarH4 = v.h(oVar13, f19, f20);
            int i11 = i10 << 2;
            int i12 = i4 << 2;
            o[] oVarArr3 = {v.i(v.i(oVarH, oVarH2, i11), oVarH4, i12), v.i(v.i(oVarH2, oVarH, i11), oVarH3, i12), v.i(v.i(oVarH3, oVarH4, i11), oVarH2, i12), v.i(v.i(oVarH4, oVarH3, i11), oVarH, i12)};
            o oVar18 = oVarArr3[0];
            o oVar19 = oVarArr3[1];
            o oVar20 = oVarArr3[2];
            o oVar21 = oVarArr3[3];
            int iK12 = vVar.k(oVar18, oVar21);
            int iMax = iK12 + 1;
            int iK13 = vVar.k(oVar20, oVar21);
            int i13 = iK13 + 1;
            if ((iMax & 1) == 1) {
                iMax = iK12 + 2;
            }
            if ((i13 & 1) == 1) {
                i13 = iK13 + 2;
            }
            if (iMax * 4 < i13 * 7 && i13 * 4 < iMax * 7) {
                iMax = Math.max(iMax, i13);
                i13 = iMax;
            }
            float f21 = iMax - 0.5f;
            float f22 = i13 - 0.5f;
            aVarB = cVar.b(z.p(bVarA, iMax, i13, f.a(0.5f, 0.5f, f21, 0.5f, f21, f22, 0.5f, f22, oVar18.f23873a, oVar18.f23874b, oVar21.f23873a, oVar21.f23874b, oVar20.f23873a, oVar20.f23874b, oVar19.f23873a, oVar19.f23874b)));
            oVarArr = new o[]{oVar18, oVar19, oVar20, oVar21};
        } else {
            od.b bVarA2 = bVar.a();
            int[] iArrF = bVarA2.f();
            int[] iArrD = bVarA2.d();
            if (iArrF == null || iArrD == null) {
                throw i.f23856c;
            }
            int i14 = bVarA2.f28606a;
            int i15 = iArrF[0];
            int i16 = iArrF[1];
            while (i15 < i14 && bVarA2.c(i15, i16)) {
                i15++;
            }
            if (i15 == i14) {
                throw i.f23856c;
            }
            int i17 = iArrF[0];
            int i18 = i15 - i17;
            if (i18 == 0) {
                throw i.f23856c;
            }
            int i19 = iArrF[1];
            int i20 = iArrD[1];
            int i21 = ((iArrD[0] - i17) + 1) / i18;
            int i22 = ((i20 - i19) + 1) / i18;
            if (i21 <= 0 || i22 <= 0) {
                throw i.f23856c;
            }
            int i23 = i18 / 2;
            int i24 = i19 + i23;
            int i25 = i17 + i23;
            od.b bVar2 = new od.b(i21, i22);
            for (int i26 = 0; i26 < i22; i26++) {
                int i27 = (i26 * i18) + i24;
                for (int i28 = 0; i28 < i21; i28++) {
                    if (bVarA2.c((i28 * i18) + i25, i27)) {
                        bVar2.g(i28, i26);
                    }
                }
            }
            aVarB = cVar.b(bVar2);
            oVarArr = f31581b;
        }
        m mVar = new m(aVarB.f2227a, (byte[]) aVarB.f2230d, oVarArr, id.a.f23839f);
        List list = (List) aVarB.f2231e;
        if (list != null) {
            mVar.b(n.f23868b, list);
        }
        String str = (String) aVarB.f2232f;
        if (str != null) {
            mVar.b(n.f23869c, str);
        }
        return mVar;
    }

    @Override // id.k
    public final void reset() {
    }
}
