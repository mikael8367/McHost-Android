package v;

import android.content.Context;
import androidx.compose.foundation.gestures.DraggableElement;
import cf.h2;
import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f33742a = new c0();

    /* JADX WARN: Code duplicated, block: B:49:0x019f  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b9 A[LOOP:0: B:48:0x019d->B:52:0x01b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c9 A[EDGE_INSN: B:94:0x01c9->B:54:0x01c9 BREAK  A[LOOP:0: B:48:0x019d->B:52:0x01b9], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0201 -> B:74:0x0208). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0245 -> B:82:0x024a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0279 -> B:75:0x020c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.io.Serializable a(n1.z r20, v.a r21, s1.f0 r22, o1.b r23, v.u r24, cg.a r25) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.i0.a(n1.z, v.a, s1.f0, o1.b, v.u, cg.a):java.io.Serializable");
    }

    public static final Object b(n1.z zVar, n1.q qVar, long j, o1.b bVar, wg.h hVar, boolean z2, a aVar, b bVar2) {
        float fSignum = Math.signum(c1.c.d(qVar.f28319c));
        long j10 = qVar.f28319c;
        hVar.f(new s(c1.c.f(j10, d9.a.a(c1.c.d(j) * fSignum, c1.c.e(j) * Math.signum(c1.c.e(j10))))));
        if (z2) {
            j = c1.c.h(-1.0f, j);
        }
        hVar.f(new r(j));
        return l(zVar, aVar, qVar.f28317a, new d0.j0(bVar, hVar, z2), bVar2);
    }

    public static final float c(long j) {
        return (c1.c.d(j) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && c1.c.e(j) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : ((-((float) Math.atan2(c1.c.d(j), c1.c.e(j)))) * 180.0f) / 3.1415927f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(i1 i1Var, float f10, t.k0 k0Var, cg.c cVar) {
        w0 w0Var;
        kotlin.jvm.internal.z zVar;
        if (cVar instanceof w0) {
            w0Var = (w0) cVar;
            int i4 = w0Var.f33858c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w0Var.f33858c = i4 - Integer.MIN_VALUE;
            } else {
                w0Var = new w0(cVar);
            }
        } else {
            w0Var = new w0(cVar);
        }
        Object obj = w0Var.f33857b;
        Object obj2 = bg.a.f2840a;
        int i10 = w0Var.f33858c;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.z zVar2 = new kotlin.jvm.internal.z();
            kg.e x0Var = new x0(f10, k0Var, zVar2, null);
            w0Var.f33856a = zVar2;
            w0Var.f33858c = 1;
            if (i1Var.e(u.x0.f33182a, x0Var, w0Var) == obj2) {
                return obj2;
            }
            zVar = zVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zVar = w0Var.f33856a;
            n5.y(obj);
        }
        return new Float(zVar.f26134a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:0: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004c A[EDGE_INSN: B:31:0x004c->B:18:0x004c BREAK  A[LOOP:0: B:22:0x0062->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(n1.z r7, cg.a r8) {
        /*
            boolean r0 = r8 instanceof v.m0
            if (r0 == 0) goto L13
            r0 = r8
            v.m0 r0 = (v.m0) r0
            int r1 = r0.f33770c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33770c = r1
            goto L18
        L13:
            v.m0 r0 = new v.m0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f33769b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33770c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            n1.z r7 = r0.f33768a
            cf.n5.y(r8)
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            cf.n5.y(r8)
            n1.a0 r8 = r7.f28360e
            n1.h r8 = r8.L
            java.lang.Object r8 = r8.f28305a
            int r2 = r8.size()
            r5 = r3
        L40:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            n1.q r6 = (n1.q) r6
            boolean r6 = r6.f28320d
            if (r6 == 0) goto L72
        L4c:
            r0.f33768a = r7
            r0.f33770c = r4
            n1.i r8 = n1.i.f28311c
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            n1.h r8 = (n1.h) r8
            java.lang.Object r8 = r8.f28305a
            int r2 = r8.size()
            r5 = r3
        L62:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            n1.q r6 = (n1.q) r6
            boolean r6 = r6.f28320d
            if (r6 == 0) goto L6f
            goto L4c
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            int r5 = r5 + 1
            goto L40
        L75:
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v.i0.f(n1.z, cg.a):java.lang.Object");
    }

    public static final Object g(n1.a0 a0Var, kg.e eVar, ag.c cVar) {
        Object objZ0 = a0Var.z0(new d0.e1(cVar.getContext(), eVar, null), cVar);
        return objZ0 == bg.a.f2840a ? objZ0 : vf.r.f34459a;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public static final long h(n1.h hVar, boolean z2) {
        long jG = c1.c.f2936b;
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            n1.q qVar = (n1.q) r7.get(i10);
            if (qVar.f28320d && qVar.f28324h) {
                jG = c1.c.g(jG, z2 ? qVar.f28319c : qVar.f28323g);
                i4++;
            }
        }
        if (i4 == 0) {
            return c1.c.f2938d;
        }
        float f10 = i4;
        return d9.a.a(c1.c.d(jG) / f10, c1.c.e(jG) / f10);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    public static final float i(n1.h hVar, boolean z2) {
        long jH = h(hVar, z2);
        boolean zB = c1.c.b(jH, c1.c.f2938d);
        float fC = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (zB) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        ?? r10 = hVar.f28305a;
        int size = r10.size();
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            n1.q qVar = (n1.q) r10.get(i10);
            if (qVar.f28320d && qVar.f28324h) {
                i4++;
                fC = c1.c.c(c1.c.f(z2 ? qVar.f28319c : qVar.f28323g, jH)) + fC;
            }
        }
        return fC / i4;
    }

    public static x0.o j(x0.o oVar, l0 l0Var, r0 r0Var, boolean z2, w.k kVar, boolean z8, kg.f fVar, boolean z10, int i4) {
        if ((i4 & 4) != 0) {
            z2 = true;
        }
        ag.c cVar = null;
        return oVar.j(new DraggableElement(l0Var, r0Var, z2, (i4 & 8) != 0 ? null : kVar, new f0((i4 & 16) != 0 ? false : z8), new h2(3, cVar, 7), new g0(fVar, r0Var, null), (i4 & 128) != 0 ? false : z10));
    }

    public static n k(l0.o oVar) {
        oVar.W(1107739818);
        float f10 = s.m0.f31741a;
        oVar.W(904445851);
        m2.b bVar = (m2.b) oVar.l(t1.c1.f32534e);
        Object objValueOf = Float.valueOf(bVar.b());
        oVar.W(1157296644);
        boolean zG = oVar.g(objValueOf);
        Object objM = oVar.M();
        Object obj = l0.k.f26310a;
        if (zG || objM == obj) {
            objM = new t.r(new n6.a(bVar));
            oVar.i0(objM);
        }
        oVar.s(false);
        t.r rVar = (t.r) objM;
        oVar.s(false);
        oVar.W(1157296644);
        boolean zG2 = oVar.g(rVar);
        Object objM2 = oVar.M();
        if (zG2 || objM2 == obj) {
            objM2 = new n(rVar);
            oVar.i0(objM2);
        }
        oVar.s(false);
        n nVar = (n) objM2;
        oVar.s(false);
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009e A[LOOP:0: B:25:0x0088->B:29:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00a7 A[EDGE_INSN: B:67:0x00a7->B:31:0x00a7 BREAK  A[LOOP:0: B:25:0x0088->B:29:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007a -> B:24:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object l(n1.z r17, v.a r18, long r19, d0.j0 r21, cg.a r22) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.i0.l(n1.z, v.a, long, d0.j0, cg.a):java.lang.Object");
    }

    public static u.e1 m(l0.o oVar) {
        u.e1 e1Var;
        oVar.W(1809802212);
        x0.o oVar2 = u.g.f33086a;
        oVar.W(-1476348564);
        Context context = (Context) oVar.l(t1.n0.f32617b);
        u.c1 c1Var = (u.c1) oVar.l(u.d1.f33075a);
        if (c1Var != null) {
            oVar.W(511388516);
            boolean zG = oVar.g(context) | oVar.g(c1Var);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                objM = new u.d(context, c1Var);
                oVar.i0(objM);
            }
            oVar.s(false);
            e1Var = (u.e1) objM;
        } else {
            e1Var = u.b1.f33053a;
        }
        oVar.s(false);
        oVar.s(false);
        return e1Var;
    }
}
