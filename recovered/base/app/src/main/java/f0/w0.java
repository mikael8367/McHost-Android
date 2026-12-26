package f0;

import android.view.ActionMode;
import bf.e3;
import cf.l3;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import t1.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f21467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f21468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a1 f21469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.n f21470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j1.a f21471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t1.y0 f21472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b2 f21473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b1.k f21474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0.a1 f21475i;
    public c1.c j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public q1.r f21476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l0.a1 f21477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l0.a1 f21478m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l0.a1 f21479n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l0.a1 f21480o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l0.a1 f21481p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l0.a1 f21482q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m0 f21483r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21484s;

    public w0(d1 d1Var) {
        this.f21467a = d1Var;
        l0.o0 o0Var = l0.o0.f26392e;
        this.f21468b = l0.p.M(null, o0Var);
        this.f21469c = l0.p.M(Boolean.TRUE, o0Var);
        this.f21470d = new b0(this, 7);
        this.f21474h = new b1.k();
        this.f21475i = l0.p.M(Boolean.FALSE, o0Var);
        long j = c1.c.f2936b;
        this.f21477l = l0.p.M(new c1.c(j), o0Var);
        this.f21478m = l0.p.M(new c1.c(j), o0Var);
        this.f21479n = l0.p.M(null, o0Var);
        this.f21480o = l0.p.M(null, o0Var);
        this.f21481p = l0.p.M(null, o0Var);
        this.f21482q = l0.p.M(null, o0Var);
        int i4 = 1;
        d1Var.f21285e = new b0(this, i4);
        d1Var.f21286f = new e3(this, i4);
        d1Var.f21287g = new t0(this);
        d1Var.f21288h = new z(this, 2);
        d1Var.f21289i = new b0(this, 2);
    }

    public static final long a(w0 w0Var, q1.r rVar, long j) {
        q1.r rVar2 = w0Var.f21476k;
        return (rVar2 == null || !rVar2.i()) ? c1.c.f2938d : w0Var.i().k(rVar, j);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    public final void b() {
        a2.g gVarC;
        t1.y0 y0Var;
        if (f() != null) {
            d1 d1Var = this.f21467a;
            if (d1Var.a().isEmpty()) {
                gVarC = null;
            } else {
                a2.d dVar = new a2.d();
                ArrayList arrayListC = d1Var.c(i());
                int size = arrayListC.size();
                for (int i4 = 0; i4 < size; i4++) {
                    o oVar = (o) arrayListC.get(i4);
                    s sVar = (s) d1Var.a().get(Long.valueOf(oVar.f21408a));
                    if (sVar != null) {
                        r rVar = sVar.f21439a;
                        r rVar2 = sVar.f21440b;
                        a2.y yVar = (a2.y) oVar.f21410c.invoke();
                        a2.g gVar = yVar == null ? new a2.g(6, "", null) : yVar.f155a.f146a;
                        dVar.b(sVar.f21441c ? gVar.subSequence(rVar2.f21433b, rVar.f21433b) : gVar.subSequence(rVar.f21433b, rVar2.f21433b));
                    }
                }
                gVarC = dVar.c();
            }
        } else {
            gVarC = null;
        }
        if (gVarC != null) {
            a2.g gVar2 = gVarC.f79a.length() > 0 ? gVarC : null;
            if (gVar2 == null || (y0Var = this.f21472f) == null) {
                return;
            }
            ((t1.h) y0Var).a(gVar2);
        }
    }

    public final o c(r rVar) {
        return (o) this.f21467a.f21283c.get(Long.valueOf(rVar.f21434c));
    }

    public final d0.r0 d() {
        return (d0.r0) this.f21481p.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.f21475i.getValue()).booleanValue();
    }

    public final s f() {
        return (s) this.f21468b.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f21469c.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kg.c, kotlin.jvm.internal.n] */
    public final void h() {
        j1.a aVar;
        this.f21467a.j.setValue(wf.u.f35061a);
        k(false);
        if (f() != null) {
            this.f21470d.invoke(null);
            if (!g() || (aVar = this.f21471e) == null) {
                return;
            }
            ((j1.b) aVar).a();
        }
    }

    public final q1.r i() {
        q1.r rVar = this.f21476k;
        if (rVar == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (rVar.i()) {
            return rVar;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    public final void j(boolean z2) {
        l0.a1 a1Var = this.f21469c;
        if (((Boolean) a1Var.getValue()).booleanValue() != z2) {
            a1Var.setValue(Boolean.valueOf(z2));
            n();
        }
    }

    public final void k(boolean z2) {
        this.f21484s = z2;
        n();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    public final void l() {
        c1.c cVar;
        r rVar;
        r rVar2;
        s sVarF = f();
        q1.r rVar3 = this.f21476k;
        c1.c cVar2 = null;
        o oVarC = (sVarF == null || (rVar2 = sVarF.f21439a) == null) ? null : c(rVar2);
        o oVarC2 = (sVarF == null || (rVar = sVarF.f21440b) == null) ? null : c(rVar);
        q1.r rVarC = oVarC != null ? oVarC.c() : null;
        q1.r rVarC2 = oVarC2 != null ? oVarC2.c() : null;
        l0.a1 a1Var = this.f21480o;
        l0.a1 a1Var2 = this.f21479n;
        if (sVarF == null || rVar3 == null || !rVar3.i() || (rVarC == null && rVarC2 == null)) {
            a1Var2.setValue(null);
            a1Var.setValue(null);
            return;
        }
        c1.d dVarY = y0.y(rVar3);
        if (rVarC != null) {
            long jA = oVarC.a(sVarF, true);
            if (d9.a.p(jA)) {
                cVar = null;
            } else {
                long jK = rVar3.k(rVarC, jA);
                cVar = new c1.c(jK);
                if (d() != d0.r0.f19187b && !y0.p(dVarY, jK)) {
                    cVar = null;
                }
            }
        } else {
            cVar = null;
        }
        a1Var2.setValue(cVar);
        if (rVarC2 != null) {
            long jA2 = oVarC2.a(sVarF, false);
            if (!d9.a.p(jA2)) {
                long jK2 = rVar3.k(rVarC2, jA2);
                c1.c cVar3 = new c1.c(jK2);
                if (d() == d0.r0.f19188c || y0.p(dVarY, jK2)) {
                    cVar2 = cVar3;
                }
            }
        }
        a1Var.setValue(cVar2);
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [kg.c, kotlin.jvm.internal.n] */
    public final boolean m(long j, long j10, boolean z2, t tVar) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        m0 h1Var;
        d1 d1Var;
        a2.y yVar;
        int i4;
        int i10;
        long j11;
        int iN;
        n0 n0Var;
        int i11;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap2;
        int i15;
        int i16;
        r rVar;
        r rVar2;
        this.f21481p.setValue(z2 ? d0.r0.f19187b : d0.r0.f19188c);
        this.f21482q.setValue(new c1.c(j));
        q1.r rVarI = i();
        d1 d1Var2 = this.f21467a;
        ArrayList arrayListC = d1Var2.c(rVarI);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int size = arrayListC.size();
        for (int i17 = 0; i17 < size; i17++) {
            linkedHashMap3.put(Long.valueOf(((o) arrayListC.get(i17)).f21408a), Integer.valueOf(i17));
        }
        n0 n0Var2 = new n0(j, j10, rVarI, z2, d9.a.p(j10) ? null : f(), new u0(linkedHashMap3, 0));
        int size2 = arrayListC.size();
        int i18 = 0;
        while (true) {
            arrayList = n0Var2.f21404h;
            linkedHashMap = n0Var2.f21403g;
            if (i18 >= size2) {
                break;
            }
            o oVar = (o) arrayListC.get(i18);
            q1.r rVarC = oVar.c();
            if (rVarC == null || (yVar = (a2.y) oVar.f21410c.invoke()) == null) {
                d1Var2 = d1Var2;
                n0Var = n0Var2;
                i4 = size2;
                i10 = i18;
                arrayListC = arrayListC;
            } else {
                long jK = n0Var2.f21399c.k(rVarC, c1.c.f2936b);
                long jF = c1.c.f(n0Var2.f21397a, jK);
                i4 = size2;
                int i19 = i18;
                long j12 = n0Var2.f21398b;
                long jF2 = d9.a.p(j12) ? c1.c.f2938d : c1.c.f(j12, jK);
                long j13 = oVar.f21408a;
                i10 = i19;
                long j14 = yVar.f157c;
                float f10 = (int) (j14 >> 32);
                float f11 = (int) (j14 & 4294967295L);
                int i20 = c1.c.d(jF) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : c1.c.d(jF) > f10 ? 3 : 2;
                int i21 = c1.c.e(jF) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : c1.c.e(jF) > f11 ? 3 : 2;
                boolean z8 = n0Var2.f21400d;
                s sVar = n0Var2.f21401e;
                if (z8) {
                    n0 n0Var3 = n0Var2;
                    j11 = j13;
                    iN = y0.n(i20, i21, n0Var3, j11, sVar != null ? sVar.f21440b : null);
                    i14 = iN;
                    i13 = i14;
                    i11 = i21;
                    n0Var = n0Var3;
                    i12 = i20;
                } else {
                    n0 n0Var4 = n0Var2;
                    j11 = j13;
                    iN = y0.n(i20, i21, n0Var4, j11, sVar != null ? sVar.f21439a : null);
                    n0Var = n0Var4;
                    i11 = iN;
                    i12 = i11;
                    i13 = i20;
                    i14 = i21;
                }
                int iX = y0.x(i20, i21);
                if (iX == 2 || iX != iN) {
                    int length = yVar.f155a.f146a.f79a.length();
                    u0 u0Var = n0Var.f21402f;
                    if (z8) {
                        int iS = y0.s(jF, yVar);
                        if (sVar == null || (rVar2 = sVar.f21440b) == null) {
                            arrayList2 = arrayList;
                            linkedHashMap2 = linkedHashMap;
                            length = iS;
                        } else {
                            arrayList2 = arrayList;
                            linkedHashMap2 = linkedHashMap;
                            int iCompare = u0Var.compare(Long.valueOf(rVar2.f21434c), Long.valueOf(j11));
                            if (iCompare < 0) {
                                length = 0;
                            } else if (iCompare <= 0) {
                                length = rVar2.f21433b;
                            }
                        }
                        i16 = iS;
                        i15 = length;
                    } else {
                        arrayList2 = arrayList;
                        linkedHashMap2 = linkedHashMap;
                        int iS2 = y0.s(jF, yVar);
                        if (sVar == null || (rVar = sVar.f21439a) == null) {
                            length = iS2;
                        } else {
                            int iCompare2 = u0Var.compare(Long.valueOf(rVar.f21434c), Long.valueOf(j11));
                            if (iCompare2 < 0) {
                                length = 0;
                            } else if (iCompare2 <= 0) {
                                length = rVar.f21433b;
                            }
                        }
                        i15 = iS2;
                        i16 = length;
                    }
                    int iS3 = d9.a.p(jF2) ? -1 : y0.s(jF2, yVar);
                    int i22 = n0Var.f21406k + 2;
                    n0Var.f21406k = i22;
                    long j15 = j11;
                    q qVar = new q(j15, i22, i16, i15, iS3, yVar);
                    n0Var.f21405i = n0Var.a(n0Var.f21405i, i12, i11);
                    n0Var.j = n0Var.a(n0Var.j, i13, i14);
                    linkedHashMap2.put(Long.valueOf(j15), Integer.valueOf(arrayList2.size()));
                    arrayList2.add(qVar);
                }
            }
            i18 = i10 + 1;
            size2 = i4;
            n0Var2 = n0Var;
            arrayListC = arrayListC;
            d1Var2 = d1Var2;
        }
        d1 d1Var3 = d1Var2;
        n0 n0Var5 = n0Var2;
        int i23 = n0Var5.f21406k + 1;
        int size3 = arrayList.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 != 1) {
            int i24 = n0Var5.f21405i;
            int i25 = i24 == -1 ? i23 : i24;
            int i26 = n0Var5.j;
            h1Var = new n(linkedHashMap, arrayList, i25, i26 == -1 ? i23 : i26, n0Var5.f21400d, n0Var5.f21401e);
        } else {
            q qVar2 = (q) wf.m.E0(arrayList);
            int i27 = n0Var5.f21405i;
            int i28 = i27 == -1 ? i23 : i27;
            int i29 = n0Var5.j;
            h1Var = new h1(n0Var5.f21400d, i28, i29 == -1 ? i23 : i29, n0Var5.f21401e, qVar2);
        }
        if (!h1Var.l(this.f21483r)) {
            return false;
        }
        s sVarA = tVar.a(h1Var);
        if (!kotlin.jvm.internal.m.a(sVarA, f())) {
            if (g()) {
                d1Var = d1Var3;
                ArrayList arrayList3 = d1Var.f21282b;
                int size4 = arrayList3.size();
                for (int i30 = 0; i30 < size4; i30++) {
                    a2.y yVar2 = (a2.y) ((o) arrayList3.get(i30)).f21410c.invoke();
                    if ((yVar2 == null ? new a2.g(6, "", null) : yVar2.f155a.f146a).f79a.length() > 0) {
                        j1.a aVar = this.f21471e;
                        if (aVar == null) {
                            break;
                        }
                        ((j1.b) aVar).a();
                        break;
                    }
                }
            } else {
                d1Var = d1Var3;
            }
            d1Var.j.setValue(h1Var.h(sVarA));
            this.f21470d.invoke(sVarA);
        }
        this.f21483r = h1Var;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    public final void n() {
        b2 b2Var;
        s sVarF;
        q1.r rVar;
        b2 b2Var2;
        c1.d dVar;
        List list;
        q1.r rVarC;
        int[] iArr;
        o oVar;
        int i4;
        List list2;
        List list3;
        c1.d dVarA;
        w0 w0Var = this;
        if (w0Var.e() && (b2Var = w0Var.f21473g) != null) {
            int i10 = 1;
            if (w0Var.f21484s && w0Var.g() && (sVarF = w0Var.f()) != null) {
                r rVar2 = sVarF.f21440b;
                r rVar3 = sVarF.f21439a;
                if (!kotlin.jvm.internal.m.a(rVar3, rVar2)) {
                    long j = rVar3.f21434c;
                    long j10 = rVar2.f21434c;
                    d1 d1Var = w0Var.f21467a;
                    if (j != j10) {
                        ArrayList arrayListC = d1Var.c(w0Var.i());
                        int size = arrayListC.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size) {
                                s sVar = (s) d1Var.a().get(Long.valueOf(((o) arrayListC.get(i11)).f21408a));
                                if (sVar == null || sVar.f21439a.f21433b == sVar.f21440b.f21433b) {
                                    i11++;
                                    w0Var = this;
                                    b2Var = b2Var;
                                    i10 = 1;
                                }
                            }
                        }
                    }
                    if (w0Var.f() == null || (rVar = w0Var.f21476k) == null || !rVar.i()) {
                        b2Var2 = b2Var;
                        dVarA = null;
                    } else {
                        ArrayList arrayListC2 = d1Var.c(w0Var.i());
                        ArrayList arrayList = new ArrayList(arrayListC2.size());
                        int size2 = arrayListC2.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            o oVar2 = (o) arrayListC2.get(i12);
                            s sVar2 = (s) d1Var.a().get(Long.valueOf(oVar2.f21408a));
                            vf.g gVar = sVar2 != null ? new vf.g(oVar2, sVar2) : null;
                            if (gVar != null) {
                                arrayList.add(gVar);
                            }
                        }
                        int size3 = arrayList.size();
                        List listF = arrayList;
                        listF = arrayList;
                        if (size3 != 0 && size3 != i10) {
                            listF = th.F(wf.m.k0(arrayList), wf.m.t0(arrayList));
                        }
                        if (listF.isEmpty()) {
                            b2Var2 = b2Var;
                        } else {
                            boolean zIsEmpty = listF.isEmpty();
                            c1.d dVar2 = y0.f21495a;
                            if (zIsEmpty) {
                                dVar = dVar2;
                                b2Var2 = b2Var;
                            } else {
                                int size4 = listF.size();
                                float fMax = Float.NEGATIVE_INFINITY;
                                int i13 = 0;
                                float fMin = Float.POSITIVE_INFINITY;
                                float fMin2 = Float.POSITIVE_INFINITY;
                                float fMax2 = Float.NEGATIVE_INFINITY;
                                List list4 = listF;
                                while (i13 < size4) {
                                    vf.g gVar2 = (vf.g) list4.get(i13);
                                    o oVar3 = (o) gVar2.f34445a;
                                    s sVar3 = (s) gVar2.f34446b;
                                    int i14 = 0;
                                    int i15 = sVar3.f21439a.f21433b;
                                    int i16 = sVar3.f21440b.f21433b;
                                    if (i15 == i16 || (rVarC = oVar3.c()) == null) {
                                        list = list4;
                                    } else {
                                        int i17 = i10;
                                        int iMin = Math.min(i15, i16);
                                        int iMax = Math.max(i15, i16) - 1;
                                        if (iMin == iMax) {
                                            iArr = new int[i17];
                                            iArr[0] = iMin;
                                        } else {
                                            int[] iArr2 = new int[2];
                                            iArr2[0] = iMin;
                                            iArr2[i17] = iMax;
                                            iArr = iArr2;
                                        }
                                        int length = iArr.length;
                                        int[] iArr3 = iArr;
                                        int i18 = 0;
                                        float fMin3 = Float.POSITIVE_INFINITY;
                                        float fMax3 = Float.NEGATIVE_INFINITY;
                                        float fMax4 = Float.NEGATIVE_INFINITY;
                                        float fMin4 = Float.POSITIVE_INFINITY;
                                        List list5 = list4;
                                        while (i18 < length) {
                                            int i19 = length;
                                            int i20 = iArr3[i18];
                                            int i21 = i18;
                                            a2.y yVar = (a2.y) oVar3.f21410c.invoke();
                                            c1.d dVarB = c1.d.f2941e;
                                            if (yVar == null) {
                                                oVar = oVar3;
                                                list3 = list5;
                                            } else {
                                                oVar = oVar3;
                                                int length2 = yVar.f155a.f146a.f79a.length();
                                                List list6 = list5;
                                                list3 = list6;
                                                if (length2 >= 1) {
                                                    i4 = i14;
                                                    dVarB = yVar.b(l3.n(i20, i4, length2 - 1));
                                                    list2 = list6;
                                                }
                                                c1.d dVar3 = dVarB;
                                                fMin4 = Math.min(fMin4, dVar3.f2942a);
                                                fMin3 = Math.min(fMin3, dVar3.f2943b);
                                                fMax3 = Math.max(fMax3, dVar3.f2944c);
                                                fMax4 = Math.max(fMax4, dVar3.f2945d);
                                                i18 = i21 + 1;
                                                i14 = i4;
                                                length = i19;
                                                oVar3 = oVar;
                                                list5 = list2;
                                            }
                                            i4 = i14;
                                            list2 = list3;
                                            c1.d dVar4 = dVarB;
                                            fMin4 = Math.min(fMin4, dVar4.f2942a);
                                            fMin3 = Math.min(fMin3, dVar4.f2943b);
                                            fMax3 = Math.max(fMax3, dVar4.f2944c);
                                            fMax4 = Math.max(fMax4, dVar4.f2945d);
                                            i18 = i21 + 1;
                                            i14 = i4;
                                            length = i19;
                                            oVar3 = oVar;
                                            list5 = list2;
                                        }
                                        list = list5;
                                        long jA = d9.a.a(fMin4, fMin3);
                                        long jA2 = d9.a.a(fMax3, fMax4);
                                        long jK = rVar.k(rVarC, jA);
                                        long jK2 = rVar.k(rVarC, jA2);
                                        fMin = Math.min(fMin, c1.c.d(jK));
                                        fMin2 = Math.min(fMin2, c1.c.e(jK));
                                        fMax2 = Math.max(fMax2, c1.c.d(jK2));
                                        fMax = Math.max(fMax, c1.c.e(jK2));
                                    }
                                    i13++;
                                    size4 = size4;
                                    b2Var = b2Var;
                                    list4 = list;
                                    i10 = 1;
                                }
                                b2Var2 = b2Var;
                                dVar = new c1.d(fMin, fMin2, fMax2, fMax);
                            }
                            if (!dVar.equals(dVar2)) {
                                c1.d dVarE = y0.y(rVar).e(dVar);
                                if (dVarE.d() >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && dVarE.c() >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    dVarA = c1.d.a(dVarE.g(q1.v0.j(rVar)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (l0.f21386b * 4) + dVarE.f2945d, 7);
                                }
                            }
                        }
                        dVarA = null;
                    }
                    if (dVarA == null) {
                        return;
                    }
                    ((t1.o0) b2Var2).a(dVarA, new androidx.room.h0(0, this, w0.class, "toolbarCopy", "toolbarCopy()V", 0, 4), null, null, null);
                    return;
                }
            }
            t1.o0 o0Var = (t1.o0) b2Var;
            if (o0Var.f32630d == 1) {
                o0Var.f32630d = 2;
                ActionMode actionMode = o0Var.f32628b;
                if (actionMode != null) {
                    actionMode.finish();
                }
                o0Var.f32628b = null;
            }
        }
    }
}
