package x;

import java.util.List;
import java.util.NoSuchElementException;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f35145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f35146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f9.f f35148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.internal.n f35150f = d0.f35137b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.internal.n f35151g = d0.f35138c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.jvm.internal.n f35152h = d0.f35139d;

    public e0(e eVar, g gVar, float f10, f9.f fVar, float f11) {
        this.f35145a = eVar;
        this.f35146b = gVar;
        this.f35147c = f10;
        this.f35148d = fVar;
        this.f35149e = f11;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kg.f, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r3v0, types: [kg.f, kotlin.jvm.internal.n] */
    @Override // q1.h0
    public final int a(q1.o oVar, List list, int i4) {
        return c0.a(list, this.f35152h, this.f35151g, i4, oVar.d0(this.f35147c), oVar.d0(this.f35149e));
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [kg.f, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r11v1, types: [kg.f, kotlin.jvm.internal.n] */
    @Override // q1.h0
    public final int b(q1.o oVar, List list, int i4) {
        int iD0 = oVar.d0(this.f35147c);
        int iD1 = oVar.d0(this.f35149e);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i11 = 0; i11 < size2; i11++) {
            iArr2[i11] = 0;
        }
        int size3 = list.size();
        for (int i12 = 0; i12 < size3; i12++) {
            q1.g0 g0Var = (q1.g0) list.get(i12);
            int iIntValue = ((Number) this.f35152h.invoke(g0Var, Integer.valueOf(i12), Integer.valueOf(i4))).intValue();
            iArr[i12] = iIntValue;
            iArr2[i12] = ((Number) this.f35151g.invoke(g0Var, Integer.valueOf(i12), Integer.valueOf(iIntValue))).intValue();
        }
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            i13 += iArr[i14];
        }
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int iA = iArr2[0];
        pg.f it = new pg.g(1, size2 - 1, 1).iterator();
        while (it.f29952c) {
            int i15 = iArr2[it.nextInt()];
            if (iA < i15) {
                iA = i15;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i16 = iArr[0];
        pg.f it2 = new pg.g(1, size - 1, 1).iterator();
        while (it2.f29952c) {
            int i17 = iArr[it2.nextInt()];
            if (i16 < i17) {
                i16 = i17;
            }
        }
        int i18 = i16;
        int i19 = i13;
        while (i18 < i19 && iA != i4) {
            i13 = (i18 + i19) / 2;
            List list2 = list;
            iA = c0.a(list2, new b0(iArr, 0), new b0(iArr2, 1), i13, iD0, iD1);
            if (iA == i4) {
                break;
            }
            if (iA > i4) {
                i18 = i13 + 1;
            } else {
                i19 = i13 - 1;
            }
            list = list2;
        }
        return i13;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f2  */
    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) throws Throwable {
        boolean zIsEmpty = list.isEmpty();
        wf.u uVar = wf.u.f35061a;
        if (zIsEmpty) {
            return j0Var.E(0, 0, uVar, l.f35216e);
        }
        q1.q0[] q0VarArr = new q1.q0[list.size()];
        f9.f fVar = this.f35148d;
        e eVar = this.f35145a;
        g gVar = this.f35146b;
        float f10 = this.f35147c;
        List list2 = list;
        y0 y0Var = new y0(1, eVar, gVar, f10, fVar, list2, q0VarArr);
        long jB = a2.b(1, j);
        n0.f fVar2 = new n0.f(new w0[16]);
        int iH = m2.a.h(jB);
        int iJ = m2.a.j(jB);
        int iG = m2.a.g(jB);
        int iCeil = (int) Math.ceil(j0Var.W(f10));
        long jA = cf.v.a(iJ, iH, 0, iG);
        q1.g0 g0Var = (q1.g0) wf.m.n0(0, list2);
        Integer numValueOf = g0Var != null ? Integer.valueOf(c0.b(g0Var, jA, new u.c(q0VarArr, 12))) : null;
        Integer[] numArr = new Integer[list2.size()];
        int size = list2.size();
        Integer num = numValueOf;
        int i4 = iH;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < size) {
            kotlin.jvm.internal.m.c(num);
            int iIntValue = num.intValue();
            int i14 = size;
            int i15 = i11 + iIntValue;
            i4 -= iIntValue;
            int i16 = iCeil;
            int i17 = i10 + 1;
            q1.g0 g0Var2 = (q1.g0) wf.m.n0(i17, list2);
            wf.u uVar2 = uVar;
            Integer numValueOf2 = g0Var2 != null ? Integer.valueOf(c0.b(g0Var2, jA, new v0.q(q0VarArr, i10)) + i16) : null;
            if (i17 >= list.size() || i17 - i12 >= Integer.MAX_VALUE) {
                int iMin = Math.min(Math.max(iJ, i15), iH);
                numArr[i13] = Integer.valueOf(i17);
                i13++;
                if (numValueOf2 != null) {
                    numValueOf2 = Integer.valueOf(numValueOf2.intValue() - i16);
                } else {
                    numValueOf2 = null;
                }
                iJ = iMin;
                i4 = iH;
                i12 = i17;
                i15 = 0;
            } else if (i4 - (numValueOf2 != null ? numValueOf2.intValue() : 0) < 0) {
                int iMin2 = Math.min(Math.max(iJ, i15), iH);
                numArr[i13] = Integer.valueOf(i17);
                i13++;
                if (numValueOf2 != null) {
                    numValueOf2 = Integer.valueOf(numValueOf2.intValue() - i16);
                } else {
                    numValueOf2 = null;
                }
                iJ = iMin2;
                i4 = iH;
                i12 = i17;
                i15 = 0;
            }
            num = numValueOf2;
            i10 = i17;
            iCeil = i16;
            list2 = list;
            uVar = uVar2;
            i11 = i15;
            size = i14;
        }
        wf.u uVar3 = uVar;
        long jN = a2.n(1, a2.c(iJ, 0, 14, jA));
        Integer num2 = (Integer) wf.l.L(numArr, 0);
        int iMax = iJ;
        int iIntValue2 = 0;
        int i18 = 0;
        int i19 = 0;
        while (num2 != null) {
            y0 y0Var2 = y0Var;
            w0 w0VarA = y0Var2.a(j0Var, jN, iIntValue2, num2.intValue());
            i18 += w0VarA.f35256a;
            iMax = Math.max(iMax, w0VarA.f35257b);
            fVar2.b(w0VarA);
            iIntValue2 = num2.intValue();
            int i20 = i19 + 1;
            num2 = (Integer) wf.l.L(numArr, i20);
            i19 = i20;
            y0Var = y0Var2;
            jN = jN;
        }
        y0 y0Var3 = y0Var;
        com.google.android.gms.internal.consent_sdk.a aVar = new com.google.android.gms.internal.consent_sdk.a(fVar2, Math.max(iMax, m2.a.j(jB)), Math.max(i18, m2.a.i(jB)), 5);
        int i21 = fVar2.f28283c;
        int[] iArr = new int[i21];
        for (int i22 = 0; i22 < i21; i22++) {
            iArr[i22] = ((w0) fVar2.f28281a[i22]).f35256a;
        }
        int[] iArr2 = new int[i21];
        int iD0 = ((fVar2.f28283c - 1) * j0Var.d0(this.f35149e)) + aVar.f15880c;
        gVar.c(j0Var, iD0, iArr, iArr2);
        return j0Var.E(cf.v.n(aVar.f15879b, j), cf.v.m(iD0, j), uVar3, new d0.x(aVar, y0Var3, iArr2, j0Var, 4));
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [kg.f, kotlin.jvm.internal.n] */
    @Override // q1.h0
    public final int d(q1.o oVar, List list, int i4) {
        int iD0 = oVar.d0(this.f35147c);
        int size = list.size();
        int i10 = 0;
        int iMax = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < size) {
            int iIntValue = ((Number) this.f35150f.invoke((q1.g0) list.get(i10), Integer.valueOf(i10), Integer.valueOf(i4))).intValue() + iD0;
            int i13 = i10 + 1;
            if (i13 - i11 == Integer.MAX_VALUE || i13 == list.size()) {
                iMax = Math.max(iMax, (i12 + iIntValue) - iD0);
                i12 = 0;
                i11 = i10;
            } else {
                i12 += iIntValue;
            }
            i10 = i13;
        }
        return iMax;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kg.f, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r3v0, types: [kg.f, kotlin.jvm.internal.n] */
    @Override // q1.h0
    public final int e(q1.o oVar, List list, int i4) {
        return c0.a(list, this.f35152h, this.f35151g, i4, oVar.d0(this.f35147c), oVar.d0(this.f35149e));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f35145a.equals(e0Var.f35145a) && this.f35146b.equals(e0Var.f35146b) && m2.e.a(this.f35147c, e0Var.f35147c) && kotlin.jvm.internal.m.a(this.f35148d, e0Var.f35148d) && m2.e.a(this.f35149e, e0Var.f35149e);
    }

    public final int hashCode() {
        return Integer.hashCode(Integer.MAX_VALUE) + s.f0.d(this.f35149e, (this.f35148d.hashCode() + ((t.f.d(1) + s.f0.d(this.f35147c, (this.f35146b.hashCode() + ((this.f35145a.hashCode() + (t.f.d(1) * 31)) * 31)) * 31, 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("FlowMeasurePolicy(orientation=", "Horizontal", ", horizontalArrangement=");
        sbO.append(this.f35145a);
        sbO.append(", verticalArrangement=");
        sbO.append(this.f35146b);
        sbO.append(", mainAxisArrangementSpacing=");
        sbO.append((Object) m2.e.b(this.f35147c));
        sbO.append(", crossAxisSize=");
        sbO.append("Wrap");
        sbO.append(", crossAxisAlignment=");
        sbO.append(this.f35148d);
        sbO.append(", crossAxisArrangementSpacing=");
        sbO.append((Object) m2.e.b(this.f35149e));
        sbO.append(", maxItemsInMainAxis=2147483647)");
        return sbO.toString();
    }
}
