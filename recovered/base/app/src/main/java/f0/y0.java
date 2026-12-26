package f0;

import af.x1;
import android.graphics.Bitmap;
import cf.j5;
import cf.l3;
import cf.n5;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d0.z1;
import java.util.ArrayList;
import kb.a2;
import l0.r1;
import t1.b2;
import t1.e2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1.d f21495a = new c1.d(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d1.f f21496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d1.d f21497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static f1.b f21498d;

    public static final void a(p pVar, l lVar, t0.a aVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        oVar.X(345017889);
        if ((i4 & 14) == 0) {
            i10 = (oVar.g(pVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar.g(lVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i10 |= oVar.i(aVar) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            int i11 = i10 << 3;
            oVar.W(511388516);
            boolean zG = oVar.g(lVar) | oVar.g(pVar);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                objM = new k(lVar, pVar);
                oVar.i0(objM);
            }
            oVar.s(false);
            q2.k.a((k) objM, null, new q2.y(15, false), aVar, oVar, (i11 & 7168) | 384, 2);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a(pVar, lVar, aVar, i4, 0);
        }
    }

    public static final void b(x0.o oVar, s sVar, kg.c cVar, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        int i10;
        oVar2.X(2078139907);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar2.g(sVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i10 |= oVar2.i(cVar) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i10 |= oVar2.i(aVar) ? 2048 : 1024;
        }
        if ((i10 & 5851) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            d1 d1Var = (d1) we.c.k(new Object[0], d1.f21280k, d0.f21276b, oVar2, 4);
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            if (objM == l0.k.f26310a) {
                objM = new w0(d1Var);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            w0 w0Var = (w0) objM;
            w0Var.f21471e = (j1.a) oVar2.l(t1.c1.f32538i);
            w0Var.f21472f = (t1.y0) oVar2.l(t1.c1.f32533d);
            w0Var.f21473g = (b2) oVar2.l(t1.c1.f32542n);
            w0Var.f21470d = new x1(15, w0Var, cVar);
            w0Var.f21468b.setValue(sVar);
            if (sVar != null) {
                w0Var.l();
            }
            oVar2.W(605522716);
            l0.p.a(e1.f21297a.a(d1Var), t0.f.b(oVar2, 935424596, new d0.m0(oVar, w0Var, aVar, 1)), oVar2, 48);
            oVar2.s(false);
            l0.p.e(w0Var, new b0(w0Var, 0), oVar2);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c0(oVar, sVar, cVar, aVar, i4, 0);
        }
    }

    public static final void c(x0.o oVar, t0.a aVar, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        x0.o oVar3;
        oVar2.X(-1075498320);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i11 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i11 & 91) == 18 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            if (i12 != 0) {
                oVar = x0.l.f35300a;
            }
            x0.o oVar4 = oVar;
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = l0.p.M(null, l0.o0.f26392e);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            l0.t0 t0Var = (l0.t0) objM;
            s sVar = (s) t0Var.getValue();
            oVar2.W(-861885378);
            boolean zG = oVar2.g(t0Var);
            Object objM2 = oVar2.M();
            if (zG || objM2 == obj) {
                objM2 = new d0.n(t0Var, 3);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            b(oVar4, sVar, (kg.c) objM2, aVar, oVar2, (i11 & 14) | 3072);
            oVar3 = oVar4;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x(oVar3, aVar, i4, i10, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x008d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0090  */
    public static final void d(p pVar, boolean z2, l2.h hVar, boolean z8, x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        int i10;
        boolean z10;
        l lVar;
        boolean z11;
        x0.o oVar3;
        p pVar2;
        oVar2.X(-626955031);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(pVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar2.h(z2) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i10 |= oVar2.g(hVar) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i10 |= oVar2.h(z8) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i10 |= oVar2.g(oVar) ? 16384 : 8192;
        }
        if ((46811 & i10) == 9362 && oVar2.E()) {
            oVar2.Q();
            z11 = z2;
            oVar3 = oVar;
            pVar2 = pVar;
        } else {
            boolean z12 = false;
            l2.h hVar2 = l2.h.f26513b;
            l2.h hVar3 = l2.h.f26512a;
            if (!z2) {
                if ((hVar != hVar3 || z8) && (hVar != hVar2 || !z8)) {
                    z10 = true;
                }
                if (z10) {
                    lVar = l.f21382b;
                } else {
                    lVar = l.f21381a;
                }
                z11 = z2;
                oVar3 = oVar;
                pVar2 = pVar;
                a(pVar2, lVar, t0.f.b(oVar2, 1868300064, new d((e2) oVar2.l(t1.c1.f32544p), oVar3, z10, pVar, z11)), oVar2, (i10 & 14) | 384);
            } else if ((hVar == hVar3 && !z8) || (hVar == hVar2 && z8)) {
                z12 = true;
            }
            z10 = z12;
            if (z10) {
                lVar = l.f21382b;
            } else {
                lVar = l.f21381a;
            }
            z11 = z2;
            oVar3 = oVar;
            pVar2 = pVar;
            a(pVar2, lVar, t0.f.b(oVar2, 1868300064, new d((e2) oVar2.l(t1.c1.f32544p), oVar3, z10, pVar, z11)), oVar2, (i10 & 14) | 384);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e(pVar2, z11, hVar, z8, oVar3, i4);
        }
    }

    public static final void e(x0.o oVar, a2.a aVar, boolean z2, l0.o oVar2, int i4) throws Throwable {
        oVar2.X(2111672474);
        if ((((oVar2.g(oVar) ? 4 : 2) | i4 | (oVar2.i(aVar) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128)) & 731) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            we.c.c(oVar2, x0.a.b(androidx.compose.foundation.layout.c.m(oVar, l0.f21385a, l0.f21386b), new i(aVar, z2)));
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f(oVar, aVar, z2, i4);
        }
    }

    public static final void f(x0.o oVar, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        oVar2.X(-2105228848);
        if ((((oVar2.g(oVar) ? 4 : 2) | i4) & 91) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(f1.f21305a, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            aVar.invoke(oVar2, 6);
            oVar2.s(false);
            oVar2.s(true);
            oVar2.s(false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g1(oVar, aVar, i4);
        }
    }

    public static final void g(boolean z2, l2.h hVar, k1 k1Var, l0.o oVar, int i4) throws Throwable {
        oVar.X(-1344558920);
        Boolean boolValueOf = Boolean.valueOf(z2);
        oVar.W(511388516);
        boolean zG = oVar.g(boolValueOf) | oVar.g(k1Var);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            objM = new v0(k1Var, z2);
            oVar.i0(objM);
        }
        oVar.s(false);
        d0.h1 h1Var = (d0.h1) objM;
        d(new l1(k1Var, z2), z2, hVar, a2.a0.f(k1Var.i().f21873b), n1.x.a(x0.l.f35300a, h1Var, new y(h1Var, null, 1)), oVar, 48);
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f(z2, hVar, k1Var, i4);
        }
    }

    public static final s h(m0 m0Var, j jVar) {
        boolean z2 = m0Var.i() == 1;
        return new s(m(m0Var.j(), z2, true, m0Var.k(), jVar), m(m0Var.g(), z2, false, m0Var.e(), jVar), z2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[LOOP:0: B:19:0x004a->B:23:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object i(n1.z r7, cg.a r8) {
        /*
            boolean r0 = r8 instanceof f0.f0
            if (r0 == 0) goto L13
            r0 = r8
            f0.f0 r0 = (f0.f0) r0
            int r1 = r0.f21304c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21304c = r1
            goto L18
        L13:
            f0.f0 r0 = new f0.f0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f21303b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f21304c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            n1.z r7 = r0.f21302a
            cf.n5.y(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            cf.n5.y(r8)
        L34:
            r0.f21302a = r7
            r0.f21304c = r3
            n1.i r8 = n1.i.f28310b
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            n1.h r8 = (n1.h) r8
            java.lang.Object r2 = r8.f28305a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            n1.q r6 = (n1.q) r6
            boolean r6 = n1.o.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y0.i(n1.z, cg.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    public static final Object j(n1.z zVar, m mVar, com.google.android.gms.common.api.internal.j0 j0Var, n1.h hVar, cg.a aVar) {
        g0 g0Var;
        t tVar;
        ?? r10;
        int size;
        n1.q qVar;
        if (aVar instanceof g0) {
            g0Var = (g0) aVar;
            int i4 = g0Var.f21314d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g0Var.f21314d = i4 - Integer.MIN_VALUE;
            } else {
                g0Var = new g0(aVar);
            }
        } else {
            g0Var = new g0(aVar);
        }
        Object objC = g0Var.f21313c;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = g0Var.f21314d;
        int i11 = 0;
        if (i10 == 0) {
            n5.y(objC);
            n1.q qVar2 = (n1.q) j0Var.f6015d;
            n1.q qVar3 = (n1.q) hVar.f28305a.get(0);
            if (qVar2 == null || qVar3.f28318b - qVar2.f28318b >= ((e2) j0Var.f6014c).a() || c1.c.c(c1.c.f(qVar3.f28319c, qVar2.f28319c)) >= 100.0d) {
                j0Var.f6013b = 1;
            } else {
                j0Var.f6013b++;
            }
            j0Var.f6015d = qVar3;
            n1.q qVar4 = (n1.q) hVar.f28305a.get(0);
            int i12 = j0Var.f6013b;
            if (i12 != 1) {
                tVar = i12 != 2 ? u.f21452f : u.f21451e;
            } else {
                tVar = u.f21450d;
            }
            if (mVar.b(qVar4.f28319c, tVar)) {
                long j = qVar4.f28317a;
                x1 x1Var = new x1(14, mVar, tVar);
                g0Var.f21311a = zVar;
                g0Var.f21312b = mVar;
                g0Var.f21314d = 2;
                objC = v.a0.c(zVar, j, x1Var, g0Var);
                if (objC == aVar2) {
                    return aVar2;
                }
                if (((Boolean) objC).booleanValue()) {
                    r10 = zVar.f28360e.L.f28305a;
                    size = r10.size();
                    while (i11 < size) {
                        qVar = (n1.q) r10.get(i11);
                        if (n1.o.b(qVar)) {
                            qVar.a();
                        }
                        i11++;
                    }
                }
                mVar.h();
            }
        } else if (i10 == 1) {
            m mVar2 = g0Var.f21312b;
            n1.z zVar2 = g0Var.f21311a;
            n5.y(objC);
            if (((Boolean) objC).booleanValue()) {
                ?? r11 = zVar2.f28360e.L.f28305a;
                int size2 = r11.size();
                while (i11 < size2) {
                    n1.q qVar5 = (n1.q) r11.get(i11);
                    if (n1.o.b(qVar5)) {
                        qVar5.a();
                    }
                    i11++;
                }
            }
            mVar2.h();
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = g0Var.f21312b;
            zVar = g0Var.f21311a;
            n5.y(objC);
            if (((Boolean) objC).booleanValue()) {
                r10 = zVar.f28360e.L.f28305a;
                size = r10.size();
                while (i11 < size) {
                    qVar = (n1.q) r10.get(i11);
                    if (n1.o.b(qVar)) {
                        qVar.a();
                    }
                    i11++;
                }
            }
            mVar.h();
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
    
        if (r12 == r1) goto L32;
     */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(n1.z r9, d0.h1 r10, n1.h r11, cg.a r12) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.y0.k(n1.z, d0.h1, n1.h, cg.a):java.lang.Object");
    }

    public static final r l(m0 m0Var, q qVar, r rVar) {
        int i4 = m0Var.a() ? qVar.f21426c : qVar.f21427d;
        int iK = m0Var.a() ? m0Var.k() : m0Var.e();
        int i10 = qVar.f21425b;
        a2.y yVar = qVar.f21429f;
        int i11 = qVar.f21428e;
        if (iK != i10) {
            return qVar.a(i4);
        }
        vf.e eVar = vf.e.f34443b;
        vf.d dVarY = j5.y(eVar, new w(qVar, i4));
        vf.d dVarY2 = j5.y(eVar, new v(qVar, i4, m0Var.a() ? qVar.f21427d : qVar.f21426c, m0Var, dVarY));
        if (qVar.f21424a != rVar.f21434c) {
            return (r) dVarY2.getValue();
        }
        if (i4 == i11) {
            return rVar;
        }
        if (((Number) dVarY.getValue()).intValue() != yVar.g(i11)) {
            return (r) dVarY2.getValue();
        }
        int i12 = rVar.f21433b;
        long jP = yVar.p(i12);
        boolean zA = m0Var.a();
        if (i11 != -1) {
            if (i4 != i11) {
                if (!(zA ^ (qVar.b() == 1))) {
                }
            }
            return qVar.a(i4);
        }
        int i13 = a2.a0.f51c;
        return (i12 == ((int) (jP >> 32)) || i12 == ((int) (jP & 4294967295L))) ? (r) dVarY2.getValue() : qVar.a(i4);
    }

    public static final r m(q qVar, boolean z2, boolean z8, int i4, j jVar) {
        long j;
        int i10 = z8 ? qVar.f21426c : qVar.f21427d;
        if (i4 != qVar.f21425b) {
            return qVar.a(i10);
        }
        long jA = jVar.a(qVar, i10);
        if (z2 ^ z8) {
            int i11 = a2.a0.f51c;
            j = jA >> 32;
        } else {
            int i12 = a2.a0.f51c;
            j = 4294967295L & jA;
        }
        return qVar.a((int) j);
    }

    public static final int n(int i4, int i10, n0 n0Var, long j, r rVar) {
        if (rVar == null) {
            return x(i4, i10);
        }
        int iCompare = n0Var.f21402f.compare(Long.valueOf(rVar.f21434c), Long.valueOf(j));
        if (iCompare < 0) {
            return 1;
        }
        return iCompare > 0 ? 3 : 2;
    }

    public static final r o(r rVar, q qVar, int i4) {
        return new r(qVar.f21429f.a(i4), i4, rVar.f21434c);
    }

    public static final boolean p(c1.d dVar, long j) {
        float f10 = dVar.f2942a;
        float f11 = dVar.f2944c;
        float fD = c1.c.d(j);
        if (f10 > fD || fD > f11) {
            return false;
        }
        float f12 = dVar.f2943b;
        float f13 = dVar.f2945d;
        float fE = c1.c.e(j);
        return f12 <= fE && fE <= f13;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final d1.f q(a1.c cVar, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        d1.f fVarF = f21496b;
        d1.d dVarA = f21497c;
        f1.b bVar = f21498d;
        if (fVarF == null || dVarA == null) {
            fVarF = d1.h0.f(iCeil, iCeil, 1);
            f21496b = fVarF;
            dVarA = d1.h0.a(fVarF);
            f21497c = dVarA;
        } else {
            Bitmap bitmap = fVarF.f19301a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                fVarF = d1.h0.f(iCeil, iCeil, 1);
                f21496b = fVarF;
                dVarA = d1.h0.a(fVarF);
                f21497c = dVarA;
            }
        }
        d1.f fVar = fVarF;
        d1.d dVar = dVarA;
        if (bVar == null) {
            bVar = new f1.b();
            f21498d = bVar;
        }
        f1.b bVar2 = bVar;
        f1.a aVar = bVar2.f21507a;
        m2.l layoutDirection = cVar.f40a.getLayoutDirection();
        Bitmap bitmap2 = fVar.f19301a;
        long jA = a2.a(bitmap2.getWidth(), bitmap2.getHeight());
        m2.b bVar3 = aVar.f21503a;
        m2.l lVar = aVar.f21504b;
        d1.s sVar = aVar.f21505c;
        long j = aVar.f21506d;
        aVar.f21503a = cVar;
        aVar.f21504b = layoutDirection;
        aVar.f21505c = dVar;
        aVar.f21506d = jA;
        dVar.g();
        f1.d.s(bVar2, d1.u.f19344b, 0L, bVar2.f(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 58);
        f1.d.s(bVar2, d1.h0.d(4278190080L), c1.c.f2936b, a2.a(f10, f10), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
        f1.d.z(bVar2, d1.h0.d(4278190080L), f10, d9.a.a(f10, f10), 120);
        dVar.q();
        aVar.f21503a = bVar3;
        aVar.f21504b = lVar;
        aVar.f21505c = sVar;
        aVar.f21506d = j;
        return fVar;
    }

    public static final long r(w0 w0Var, long j, r rVar) {
        int iB;
        long jB;
        int iG;
        float fM;
        int iG2;
        int iG3;
        float fE;
        int iG4;
        o oVarC = w0Var.c(rVar);
        if (oVarC == null) {
            return c1.c.f2938d;
        }
        q1.r rVar2 = w0Var.f21476k;
        if (rVar2 == null) {
            return c1.c.f2938d;
        }
        e0.g gVar = oVarC.f21410c;
        q1.r rVarC = oVarC.c();
        if (rVarC == null) {
            return c1.c.f2938d;
        }
        int i4 = rVar.f21433b;
        a2.y yVar = (a2.y) gVar.invoke();
        if (i4 > (yVar == null ? 0 : oVarC.b(yVar))) {
            return c1.c.f2938d;
        }
        c1.c cVar = (c1.c) w0Var.f21482q.getValue();
        kotlin.jvm.internal.m.c(cVar);
        float fD = c1.c.d(rVarC.k(rVar2, cVar.f2940a));
        a2.y yVar2 = (a2.y) gVar.invoke();
        if (yVar2 != null && (iB = oVarC.b(yVar2)) >= 1) {
            int iG5 = yVar2.g(l3.n(i4, 0, iB - 1));
            jB = cf.e1.b(yVar2.k(iG5), yVar2.f(iG5, true));
        } else {
            jB = a2.a0.f50b;
        }
        if (a2.a0.b(jB)) {
            a2.y yVar3 = (a2.y) gVar.invoke();
            fM = (yVar3 != null && (iG4 = yVar3.g(i4)) < yVar3.f156b.f95f) ? yVar3.i(iG4) : -1.0f;
        } else {
            int i10 = (int) (jB >> 32);
            a2.y yVar4 = (a2.y) gVar.invoke();
            float fI = (yVar4 != null && (iG2 = yVar4.g(i10)) < yVar4.f156b.f95f) ? yVar4.i(iG2) : -1.0f;
            int i11 = ((int) (jB & 4294967295L)) - 1;
            a2.y yVar5 = (a2.y) gVar.invoke();
            float fJ = (yVar5 != null && (iG = yVar5.g(i11)) < yVar5.f156b.f95f) ? yVar5.j(iG) : -1.0f;
            fM = l3.m(fD, Math.min(fI, fJ), Math.max(fI, fJ));
        }
        if (fM == -1.0f) {
            return c1.c.f2938d;
        }
        if (Math.abs(fD - fM) > ((int) (j >> 32)) / 2) {
            return c1.c.f2938d;
        }
        a2.y yVar6 = (a2.y) gVar.invoke();
        if (yVar6 != null && (iG3 = yVar6.g(i4)) < yVar6.f156b.f95f) {
            float fL = yVar6.l(iG3);
            fE = ((yVar6.e(iG3) - fL) / 2) + fL;
        } else {
            fE = -1.0f;
        }
        return fE == -1.0f ? c1.c.f2938d : rVar2.k(rVarC, d9.a.a(fM, fE));
    }

    public static final int s(long j, a2.y yVar) {
        if (c1.c.e(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0;
        }
        return c1.c.e(j) >= yVar.f156b.f94e ? yVar.f155a.f146a.f79a.length() : yVar.m(j);
    }

    public static final long t(a2.y yVar, int i4, boolean z2, boolean z8) {
        int iG = yVar.g(i4);
        a2.l lVar = yVar.f156b;
        if (iG >= lVar.f95f) {
            return c1.c.f2938d;
        }
        boolean z10 = yVar.a(((!z2 || z8) && (z2 || !z8)) ? Math.max(i4 + (-1), 0) : i4) == yVar.n(i4);
        ArrayList arrayList = lVar.f97h;
        lVar.d(i4);
        a2.n nVar = (a2.n) arrayList.get(i4 == ((a2.g) lVar.f90a.f34990b).f79a.length() ? th.B(arrayList) : cf.v.u(i4, arrayList));
        a2.b bVar = nVar.f100a;
        int iA = nVar.a(i4);
        b2.x xVar = bVar.f56d;
        return d9.a.a(z10 ? xVar.g(iA, false) : xVar.h(iA, false), yVar.e(iG));
    }

    public static final l2.h u(a2.y yVar, int i4) {
        a2.x xVar = yVar.f155a;
        if (xVar.f146a.f79a.length() != 0) {
            int iG = yVar.g(i4);
            if ((i4 != 0 && iG == yVar.g(i4 - 1)) || (i4 != xVar.f146a.f79a.length() && iG == yVar.g(i4 + 1))) {
                return yVar.a(i4);
            }
        }
        return yVar.n(i4);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    public static final boolean v(n1.h hVar) {
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((n1.q) r7.get(i4)).f28325i != 2) {
                return false;
            }
        }
        return true;
    }

    public static final boolean w(k1 k1Var, boolean z2) {
        q1.r rVarC;
        z1 z1Var = k1Var.f21364d;
        if (z1Var == null || (rVarC = z1Var.c()) == null) {
            return false;
        }
        return p(y(rVarC), k1Var.h(z2));
    }

    public static final int x(int i4, int i10) {
        int iD = t.f.d(i10);
        if (iD != 0) {
            if (iD != 1) {
                if (iD == 2) {
                    return 3;
                }
                throw new bb.m(false);
            }
            int iD2 = t.f.d(i4);
            if (iD2 != 0) {
                if (iD2 == 1) {
                    return 2;
                }
                if (iD2 == 2) {
                    return 3;
                }
                throw new bb.m(false);
            }
        }
        return 1;
    }

    public static final c1.d y(q1.r rVar) {
        c1.d dVarE = q1.v0.e(rVar);
        long jD = rVar.D(d9.a.a(dVarE.f2942a, dVarE.f2943b));
        long jD2 = rVar.D(d9.a.a(dVarE.f2944c, dVarE.f2945d));
        return new c1.d(c1.c.d(jD), c1.c.e(jD), c1.c.d(jD2), c1.c.e(jD2));
    }
}
