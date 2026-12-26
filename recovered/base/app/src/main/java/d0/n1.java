package d0;

import cf.l3;
import cf.th;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19147d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(int i4, o1 o1Var, kotlin.jvm.internal.x xVar) {
        super(1);
        this.f19144a = 0;
        this.f19145b = i4;
        this.f19146c = o1Var;
        this.f19147d = xVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kg.c
    public final Object invoke(Object obj) {
        Integer numD;
        Integer numC;
        Integer numC2;
        Integer numD2;
        a2.y yVar;
        a2.y yVar2;
        a2 a2Var;
        a2 a2Var2;
        a2.y yVar3;
        a2.y yVar4;
        a2 a2Var3;
        a2 a2Var4;
        Integer numC3;
        Integer numD3;
        Integer numD4;
        Integer numC4;
        g2.u uVar;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar;
        g2.u uVar2;
        l0.q qVar;
        l0.q qVar2;
        int i4;
        boolean z2;
        int i10 = this.f19144a;
        int i11 = 8;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f19147d;
        int i12 = this.f19145b;
        Object obj3 = this.f19146c;
        switch (i10) {
            case 0:
                f0.i1 i1Var = (f0.i1) obj;
                o1 o1Var = (o1) obj3;
                switch (t.f.d(i12)) {
                    case 0:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            if (a2.a0.b(i1Var.f21344f)) {
                                i1Var.h();
                            } else if (i1Var.e()) {
                                int iE = a2.a0.e(i1Var.f21344f);
                                i1Var.o(iE, iE);
                            } else {
                                int iD = a2.a0.d(i1Var.f21344f);
                                i1Var.o(iD, iD);
                            }
                        }
                        return rVar;
                    case 1:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            if (a2.a0.b(i1Var.f21344f)) {
                                i1Var.k();
                            } else if (i1Var.e()) {
                                int iD2 = a2.a0.d(i1Var.f21344f);
                                i1Var.o(iD2, iD2);
                            } else {
                                int iE2 = a2.a0.e(i1Var.f21344f);
                                i1Var.o(iE2, iE2);
                            }
                        }
                        return rVar;
                    case 2:
                        f0.n1 n1Var = i1Var.f21343e;
                        n1Var.f21407a = null;
                        a2.g gVar = i1Var.f21345g;
                        String str = gVar.f79a;
                        String str2 = gVar.f79a;
                        if (str.length() > 0) {
                            if (i1Var.e()) {
                                n1Var.f21407a = null;
                                if (str2.length() > 0 && (numC = i1Var.c()) != null) {
                                    int iIntValue = numC.intValue();
                                    i1Var.o(iIntValue, iIntValue);
                                }
                            } else {
                                n1Var.f21407a = null;
                                if (str2.length() > 0 && (numD = i1Var.d()) != null) {
                                    int iIntValue2 = numD.intValue();
                                    i1Var.o(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        return rVar;
                    case 3:
                        f0.n1 n1Var2 = i1Var.f21343e;
                        n1Var2.f21407a = null;
                        a2.g gVar2 = i1Var.f21345g;
                        String str3 = gVar2.f79a;
                        String str4 = gVar2.f79a;
                        if (str3.length() > 0) {
                            if (i1Var.e()) {
                                n1Var2.f21407a = null;
                                if (str4.length() > 0 && (numD2 = i1Var.d()) != null) {
                                    int iIntValue3 = numD2.intValue();
                                    i1Var.o(iIntValue3, iIntValue3);
                                }
                            } else {
                                n1Var2.f21407a = null;
                                if (str4.length() > 0 && (numC2 = i1Var.c()) != null) {
                                    int iIntValue4 = numC2.intValue();
                                    i1Var.o(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        return rVar;
                    case 4:
                        i1Var.i();
                        return rVar;
                    case 5:
                        i1Var.j();
                        return rVar;
                    case 6:
                        i1Var.m();
                        return rVar;
                    case 7:
                        i1Var.l();
                        return rVar;
                    case 8:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            if (i1Var.e()) {
                                i1Var.m();
                            } else {
                                i1Var.l();
                            }
                        }
                        return rVar;
                    case 9:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            if (i1Var.e()) {
                                i1Var.l();
                            } else {
                                i1Var.m();
                            }
                        }
                        return rVar;
                    case 10:
                        if (i1Var.f21345g.f79a.length() > 0 && (yVar = i1Var.f21341c) != null) {
                            int iF = i1Var.f(yVar, -1);
                            i1Var.o(iF, iF);
                        }
                        return rVar;
                    case 11:
                        if (i1Var.f21345g.f79a.length() > 0 && (yVar2 = i1Var.f21341c) != null) {
                            int iF2 = i1Var.f(yVar2, 1);
                            i1Var.o(iF2, iF2);
                        }
                        return rVar;
                    case 12:
                        if (i1Var.f21345g.f79a.length() > 0 && (a2Var = i1Var.f21347i) != null) {
                            int iG = i1Var.g(a2Var, -1);
                            i1Var.o(iG, iG);
                        }
                        return rVar;
                    case 13:
                        if (i1Var.f21345g.f79a.length() > 0 && (a2Var2 = i1Var.f21347i) != null) {
                            int iG2 = i1Var.g(a2Var2, 1);
                            i1Var.o(iG2, iG2);
                        }
                        return rVar;
                    case 14:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            i1Var.o(0, 0);
                        }
                        return rVar;
                    case 15:
                        i1Var.f21343e.f21407a = null;
                        a2.g gVar3 = i1Var.f21345g;
                        if (gVar3.f79a.length() > 0) {
                            int length = gVar3.f79a.length();
                            i1Var.o(length, length);
                        }
                        return rVar;
                    case 16:
                        o1Var.f19155b.b(false);
                        return rVar;
                    case 17:
                        o1Var.f19155b.k();
                        return rVar;
                    case 18:
                        o1Var.f19155b.d();
                        return rVar;
                    case 19:
                        List listA = i1Var.a(k.C);
                        if (listA != null) {
                            o1Var.a(listA);
                        }
                        return rVar;
                    case 20:
                        List listA2 = i1Var.a(k.D);
                        if (listA2 != null) {
                            o1Var.a(listA2);
                        }
                        return rVar;
                    case 21:
                        List listA3 = i1Var.a(k.E);
                        if (listA3 != null) {
                            o1Var.a(listA3);
                        }
                        return rVar;
                    case 22:
                        List listA4 = i1Var.a(k.F);
                        if (listA4 != null) {
                            o1Var.a(listA4);
                        }
                        return rVar;
                    case 23:
                        List listA5 = i1Var.a(k.G);
                        if (listA5 != null) {
                            o1Var.a(listA5);
                        }
                        return rVar;
                    case 24:
                        List listA6 = i1Var.a(k.H);
                        if (listA6 != null) {
                            o1Var.a(listA6);
                        }
                        return rVar;
                    case 25:
                        i1Var.f21343e.f21407a = null;
                        a2.g gVar4 = i1Var.f21345g;
                        if (gVar4.f79a.length() > 0) {
                            i1Var.o(0, gVar4.f79a.length());
                        }
                        return rVar;
                    case 26:
                        i1Var.h();
                        i1Var.n();
                        return rVar;
                    case 27:
                        i1Var.k();
                        i1Var.n();
                        return rVar;
                    case 28:
                        if (i1Var.f21345g.f79a.length() > 0 && (yVar3 = i1Var.f21341c) != null) {
                            int iF3 = i1Var.f(yVar3, -1);
                            i1Var.o(iF3, iF3);
                        }
                        i1Var.n();
                        return rVar;
                    case 29:
                        if (i1Var.f21345g.f79a.length() > 0 && (yVar4 = i1Var.f21341c) != null) {
                            int iF4 = i1Var.f(yVar4, 1);
                            i1Var.o(iF4, iF4);
                        }
                        i1Var.n();
                        return rVar;
                    case 30:
                        if (i1Var.f21345g.f79a.length() > 0 && (a2Var3 = i1Var.f21347i) != null) {
                            int iG3 = i1Var.g(a2Var3, -1);
                            i1Var.o(iG3, iG3);
                        }
                        i1Var.n();
                        return rVar;
                    case 31:
                        if (i1Var.f21345g.f79a.length() > 0 && (a2Var4 = i1Var.f21347i) != null) {
                            int iG4 = i1Var.g(a2Var4, 1);
                            i1Var.o(iG4, iG4);
                        }
                        i1Var.n();
                        return rVar;
                    case 32:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            i1Var.o(0, 0);
                        }
                        i1Var.n();
                        return rVar;
                    case 33:
                        i1Var.f21343e.f21407a = null;
                        a2.g gVar5 = i1Var.f21345g;
                        if (gVar5.f79a.length() > 0) {
                            int length2 = gVar5.f79a.length();
                            i1Var.o(length2, length2);
                        }
                        i1Var.n();
                        return rVar;
                    case 34:
                        f0.n1 n1Var3 = i1Var.f21343e;
                        n1Var3.f21407a = null;
                        a2.g gVar6 = i1Var.f21345g;
                        String str5 = gVar6.f79a;
                        String str6 = gVar6.f79a;
                        if (str5.length() > 0) {
                            if (i1Var.e()) {
                                n1Var3.f21407a = null;
                                if (str6.length() > 0 && (numD3 = i1Var.d()) != null) {
                                    int iIntValue5 = numD3.intValue();
                                    i1Var.o(iIntValue5, iIntValue5);
                                }
                            } else {
                                n1Var3.f21407a = null;
                                if (str6.length() > 0 && (numC3 = i1Var.c()) != null) {
                                    int iIntValue6 = numC3.intValue();
                                    i1Var.o(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        i1Var.n();
                        return rVar;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                        f0.n1 n1Var4 = i1Var.f21343e;
                        n1Var4.f21407a = null;
                        a2.g gVar7 = i1Var.f21345g;
                        String str7 = gVar7.f79a;
                        String str8 = gVar7.f79a;
                        if (str7.length() > 0) {
                            if (i1Var.e()) {
                                n1Var4.f21407a = null;
                                if (str8.length() > 0 && (numC4 = i1Var.c()) != null) {
                                    int iIntValue7 = numC4.intValue();
                                    i1Var.o(iIntValue7, iIntValue7);
                                }
                            } else {
                                n1Var4.f21407a = null;
                                if (str8.length() > 0 && (numD4 = i1Var.d()) != null) {
                                    int iIntValue8 = numD4.intValue();
                                    i1Var.o(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        i1Var.n();
                        return rVar;
                    case 36:
                        i1Var.i();
                        i1Var.n();
                        return rVar;
                    case 37:
                        i1Var.j();
                        i1Var.n();
                        return rVar;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                        i1Var.m();
                        i1Var.n();
                        return rVar;
                    case 39:
                        i1Var.l();
                        i1Var.n();
                        return rVar;
                    case 40:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            if (i1Var.e()) {
                                i1Var.m();
                            } else {
                                i1Var.l();
                            }
                        }
                        i1Var.n();
                        return rVar;
                    case 41:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            if (i1Var.e()) {
                                i1Var.l();
                            } else {
                                i1Var.m();
                            }
                        }
                        i1Var.n();
                        return rVar;
                    case 42:
                        i1Var.f21343e.f21407a = null;
                        if (i1Var.f21345g.f79a.length() > 0) {
                            long j = i1Var.f21344f;
                            int i13 = a2.a0.f51c;
                            int i14 = (int) (j & 4294967295L);
                            i1Var.o(i14, i14);
                        }
                        return rVar;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                        if (o1Var.f19158e) {
                            o1Var.f19154a.f19287u.invoke(new g2.l(o1Var.f19164l));
                        } else {
                            o1Var.a(th.E(new g2.a("\n", 1)));
                        }
                        return rVar;
                    case 44:
                        if (o1Var.f19158e) {
                            ((kotlin.jvm.internal.x) obj2).f26132a = false;
                        } else {
                            o1Var.a(th.E(new g2.a("\t", 1)));
                        }
                        return rVar;
                    case 45:
                        c2 c2Var = o1Var.f19161h;
                        if (c2Var != null) {
                            c2Var.a(g2.u.a(i1Var.f21346h, i1Var.f21345g, i1Var.f21344f, 4));
                        }
                        c2 c2Var2 = o1Var.f19161h;
                        if (c2Var2 != null) {
                            com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = c2Var2.f18993a;
                            if (fVar2 == null || (fVar = (com.google.android.gms.internal.p000firebaseauthapi.f) fVar2.f16406b) == null) {
                                uVar = null;
                            } else {
                                c2Var2.f18993a = fVar;
                                c2Var2.f18995c -= ((g2.u) fVar2.f16407c).f21872a.f79a.length();
                                c2Var2.f18994b = new com.google.android.gms.internal.p000firebaseauthapi.f(8, c2Var2.f18994b, (g2.u) fVar2.f16407c);
                                uVar = (g2.u) fVar.f16407c;
                            }
                            if (uVar != null) {
                                o1Var.f19163k.invoke(uVar);
                            }
                        }
                        return rVar;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                        c2 c2Var3 = o1Var.f19161h;
                        if (c2Var3 != null) {
                            com.google.android.gms.internal.p000firebaseauthapi.f fVar3 = c2Var3.f18994b;
                            if (fVar3 != null) {
                                c2Var3.f18994b = (com.google.android.gms.internal.p000firebaseauthapi.f) fVar3.f16406b;
                                g2.u uVar3 = (g2.u) fVar3.f16407c;
                                c2Var3.f18993a = new com.google.android.gms.internal.p000firebaseauthapi.f(8, c2Var3.f18993a, uVar3);
                                c2Var3.f18995c = uVar3.f21872a.f79a.length() + c2Var3.f18995c;
                                uVar2 = (g2.u) fVar3.f16407c;
                            } else {
                                uVar2 = null;
                            }
                            if (uVar2 != null) {
                                o1Var.f19163k.invoke(uVar2);
                            }
                        }
                        return rVar;
                    default:
                        return rVar;
                }
            case 1:
                l0.q qVar3 = (l0.q) obj;
                q.o oVar = (q.o) obj2;
                l0.i1 i1Var2 = (l0.i1) obj3;
                if (i1Var2.f26297e == i12 && kotlin.jvm.internal.m.a(oVar, i1Var2.f26298f) && (qVar3 instanceof l0.t)) {
                    long[] jArr = oVar.f30097a;
                    int length3 = jArr.length - 2;
                    if (length3 >= 0) {
                        int i15 = 0;
                        while (true) {
                            long j10 = jArr[i15];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i16 = 8 - ((~(i15 - length3)) >>> 31);
                                int i17 = 0;
                                while (i17 < i16) {
                                    if ((j10 & 255) < 128) {
                                        int i18 = (i15 << 3) + i17;
                                        i4 = i11;
                                        Object obj4 = oVar.f30098b[i18];
                                        boolean z8 = oVar.f30099c[i18] != i12;
                                        if (z8) {
                                            l0.t tVar = (l0.t) qVar3;
                                            qVar2 = qVar3;
                                            q5.j jVar = tVar.C;
                                            jVar.p(obj4, i1Var2);
                                            z2 = z8;
                                            l0.a0 a0Var = obj4 instanceof l0.a0 ? (l0.a0) obj4 : null;
                                            if (a0Var != null) {
                                                if (!((q.p) jVar.f30337b).b(a0Var)) {
                                                    tVar.E.q(a0Var);
                                                }
                                                q.p pVar = i1Var2.f26299g;
                                                if (pVar != null) {
                                                    pVar.g(a0Var);
                                                    if (pVar.f30107e == 0) {
                                                        i1Var2.f26299g = null;
                                                    }
                                                }
                                            }
                                        } else {
                                            qVar2 = qVar3;
                                            z2 = z8;
                                        }
                                        if (z2) {
                                            oVar.e(i18);
                                        }
                                    } else {
                                        qVar2 = qVar3;
                                        i4 = i11;
                                    }
                                    j10 >>= i4;
                                    i17++;
                                    qVar3 = qVar2;
                                    i11 = i4;
                                }
                                qVar = qVar3;
                                if (i16 == i11) {
                                }
                            } else {
                                qVar = qVar3;
                            }
                            if (i15 != length3) {
                                i15++;
                                qVar3 = qVar;
                                i11 = 8;
                            }
                        }
                    }
                    if (oVar.f30101e == 0) {
                        i1Var2.f26298f = null;
                    }
                }
                return rVar;
            case 2:
                q1.p0 p0Var = (q1.p0) obj;
                u.o1 o1Var2 = (u.o1) obj3;
                int i19 = -l3.n(o1Var2.J.f33134a.h(), 0, i12);
                boolean z10 = o1Var2.K;
                q1.p0.h(p0Var, (q1.q0) obj2, z10 ? 0 : i19, z10 ? i19 : 0);
                return rVar;
            default:
                long j11 = ((c1.c) obj).f2940a;
                v.o1 o1Var3 = (v.o1) obj3;
                m1.g gVarD = o1Var3.f33791f.d();
                long jK = gVarD != null ? gVarD.K(i12, j11) : c1.c.f2936b;
                long jF = c1.c.f(j11, jK);
                v.r0 r0Var = o1Var3.f33787b;
                v.r0 r0Var2 = v.r0.f33812b;
                long jA = r0Var == r0Var2 ? c1.c.a(1, jF) : c1.c.a(2, jF);
                if (o1Var3.f33789d) {
                    jA = c1.c.h(-1.0f, jA);
                }
                long jD = o1Var3.d(((v.y0) obj2).a(o1Var3.f33787b == r0Var2 ? c1.c.d(jA) : c1.c.e(jA)));
                if (o1Var3.f33789d) {
                    jD = c1.c.h(-1.0f, jD);
                }
                long j12 = jD;
                long jF2 = c1.c.f(jF, j12);
                m1.g gVarD2 = o1Var3.f33791f.d();
                return new c1.c(c1.c.g(c1.c.g(jK, j12), gVarD2 != null ? gVarD2.c0(this.f19145b, j12, jF2) : c1.c.f2936b));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n1(Object obj, int i4, int i10, Object obj2) {
        super(1);
        this.f19144a = i10;
        this.f19146c = obj;
        this.f19145b = i4;
        this.f19147d = obj2;
    }
}
