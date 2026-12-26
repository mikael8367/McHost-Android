package d0;

import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f19213c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(int i4, int i10, a2.b0 b0Var) {
        super(3);
        this.f19211a = i4;
        this.f19212b = i10;
        this.f19213c = b0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z2;
        Object objValueOf;
        l0.o oVar = (l0.o) obj2;
        ((Number) obj3).intValue();
        oVar.W(408240218);
        int i4 = this.f19211a;
        int i10 = this.f19212b;
        z0.v(i4, i10);
        x0.l lVar = x0.l.f35300a;
        if (i4 == 1 && i10 == Integer.MAX_VALUE) {
            oVar.s(false);
            return lVar;
        }
        m2.b bVar = (m2.b) oVar.l(t1.c1.f32534e);
        f2.h hVar = (f2.h) oVar.l(t1.c1.f32537h);
        m2.l lVar2 = (m2.l) oVar.l(t1.c1.f32539k);
        oVar.W(511388516);
        a2.b0 b0Var = this.f19213c;
        boolean zG = oVar.g(b0Var) | oVar.g(lVar2);
        Object objM = oVar.M();
        l0.o0 o0Var = l0.k.f26310a;
        if (zG || objM == o0Var) {
            objM = cf.g1.p(b0Var, lVar2);
            oVar.i0(objM);
        }
        oVar.s(false);
        a2.b0 b0Var2 = (a2.b0) objM;
        oVar.W(511388516);
        boolean zG2 = oVar.g(hVar) | oVar.g(b0Var2);
        Object objM2 = oVar.M();
        if (zG2 || objM2 == o0Var) {
            a2.v vVar = b0Var2.f61a;
            f2.i iVar = vVar.f131f;
            f2.s sVar = vVar.f128c;
            if (sVar == null) {
                sVar = f2.s.f21564e;
            }
            f2.o oVar2 = vVar.f129d;
            int i11 = oVar2 != null ? oVar2.f21558a : 0;
            f2.p pVar = vVar.f130e;
            objM2 = ((f2.j) hVar).b(iVar, sVar, i11, pVar != null ? pVar.f21559a : 1);
            oVar.i0(objM2);
            z2 = false;
        } else {
            z2 = false;
        }
        oVar.s(z2);
        h2 h2Var = (h2) objM2;
        Object[] objArr = {bVar, hVar, b0Var, lVar2, h2Var.getValue()};
        oVar.W(-568225417);
        boolean zG3 = false;
        for (int i12 = 0; i12 < 5; i12++) {
            zG3 |= oVar.g(objArr[i12]);
        }
        Object objM3 = oVar.M();
        if (zG3 || objM3 == o0Var) {
            objValueOf = Integer.valueOf((int) (m1.a(b0Var2, bVar, hVar, m1.f19138a, 1) & 4294967295L));
            oVar.i0(objValueOf);
        } else {
            objValueOf = objM3;
        }
        oVar.s(false);
        int iIntValue = ((Number) objValueOf).intValue();
        Object[] objArr2 = {bVar, hVar, b0Var, lVar2, h2Var.getValue()};
        oVar.W(-568225417);
        boolean zG4 = false;
        for (int i13 = 0; i13 < 5; i13++) {
            zG4 |= oVar.g(objArr2[i13]);
        }
        Object objM4 = oVar.M();
        if (zG4 || objM4 == o0Var) {
            StringBuilder sb2 = new StringBuilder();
            String str = m1.f19138a;
            sb2.append(str);
            sb2.append('\n');
            sb2.append(str);
            objM4 = Integer.valueOf((int) (m1.a(b0Var2, bVar, hVar, sb2.toString(), 2) & 4294967295L));
            oVar.i0(objM4);
        }
        oVar.s(false);
        int iIntValue2 = ((Number) objM4).intValue() - iIntValue;
        Integer numValueOf = i4 == 1 ? null : Integer.valueOf(((i4 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i10 != Integer.MAX_VALUE ? Integer.valueOf(((i10 - 1) * iIntValue2) + iIntValue) : null;
        x0.o oVarH = androidx.compose.foundation.layout.c.h(lVar, numValueOf != null ? bVar.N(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? bVar.N(numValueOf2.intValue()) : Float.NaN);
        oVar.s(false);
        return oVarH;
    }
}
