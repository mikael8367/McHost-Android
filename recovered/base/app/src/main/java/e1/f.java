package e1;

import d1.h0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f20461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f20462i;
    public final float[] j;

    public f(p pVar, p pVar2) {
        float[] fArrG;
        super(pVar2, pVar, pVar2, null);
        this.f20461h = pVar;
        this.f20462i = pVar2;
        float[] fArr = a.f20431b.f20432a;
        r rVar = pVar.f20489d;
        float[] fArrG2 = pVar.f20494i;
        r rVar2 = pVar2.f20489d;
        float[] fArrF = pVar2.j;
        if (i.d(rVar, rVar2)) {
            fArrG = i.g(fArrF, fArrG2);
        } else {
            float[] fArrA = rVar.a();
            float[] fArrA2 = rVar2.a();
            r rVar3 = i.f20471b;
            boolean zD = i.d(rVar, rVar3);
            float[] fArr2 = i.f20474e;
            if (!zD) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, 3);
                kotlin.jvm.internal.m.e(fArrCopyOf, "copyOf(this, size)");
                fArrG2 = i.g(i.c(fArr, fArrA, fArrCopyOf), fArrG2);
            }
            if (!i.d(rVar2, rVar3)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr2, 3);
                kotlin.jvm.internal.m.e(fArrCopyOf2, "copyOf(this, size)");
                fArrF = i.f(i.g(i.c(fArr, fArrA2, fArrCopyOf2), pVar2.f20494i));
            }
            fArrG = i.g(fArrF, fArrG2);
        }
        this.j = fArrG;
    }

    @Override // e1.g
    public final long a(float f10, float f11, float f12, float f13) {
        l lVar = this.f20461h.f20500p;
        float fD = (float) lVar.d(f10);
        float fD2 = (float) lVar.d(f11);
        float fD3 = (float) lVar.d(f12);
        float[] fArr = this.j;
        float fI = i.i(fD, fD2, fD3, fArr);
        float fJ = i.j(fD, fD2, fD3, fArr);
        float fK = i.k(fD, fD2, fD3, fArr);
        p pVar = this.f20462i;
        float fD4 = (float) pVar.f20497m.d(fI);
        l lVar2 = pVar.f20497m;
        return h0.b(fD4, (float) lVar2.d(fJ), (float) lVar2.d(fK), f13, pVar);
    }
}
