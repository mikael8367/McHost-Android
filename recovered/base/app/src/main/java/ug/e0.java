package ug;

import cf.a5;
import cf.hj;
import cf.n5;
import cf.sj;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ea.r f33531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ea.r f33532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ea.r f33533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ea.r f33534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ea.r f33535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ea.r f33536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ea.r f33537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ea.r f33538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0 f33539i = new t0(false);
    public static final t0 j = new t0(true);

    static {
        int i4 = 4;
        f33531a = new ea.r("RESUME_TOKEN", i4);
        f33532b = new ea.r("REMOVED_TASK", i4);
        f33533c = new ea.r("CLOSED_EMPTY", i4);
        f33534d = new ea.r("COMPLETING_ALREADY", i4);
        f33535e = new ea.r("COMPLETING_WAITING_CHILDREN", i4);
        f33536f = new ea.r("COMPLETING_RETRY", i4);
        f33537g = new ea.r("TOO_LATE_TO_CANCEL", i4);
        f33538h = new ea.r("SEALED", i4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(List list, cg.c cVar) {
        g gVar;
        Iterator it;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i4 = gVar.f33551c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gVar.f33551c = i4 - Integer.MIN_VALUE;
            } else {
                gVar = new g(cVar);
            }
        } else {
            gVar = new g(cVar);
        }
        Object obj = gVar.f33550b;
        bg.a aVar = bg.a.f2840a;
        int i10 = gVar.f33551c;
        if (i10 == 0) {
            n5.y(obj);
            it = list.iterator();
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = gVar.f33549a;
            n5.y(obj);
        }
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            gVar.f33549a = it;
            gVar.f33551c = 1;
            if (i1Var.join(gVar) == aVar) {
                return aVar;
            }
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:19:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object B(ug.i1[] r6, cg.c r7) {
        /*
            boolean r0 = r7 instanceof ug.f
            if (r0 == 0) goto L13
            r0 = r7
            ug.f r0 = (ug.f) r0
            int r1 = r0.f33546e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33546e = r1
            goto L18
        L13:
            ug.f r0 = new ug.f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f33545d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33546e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f33544c
            int r2 = r0.f33543b
            java.lang.Object[] r4 = r0.f33542a
            ug.i1[] r4 = (ug.i1[]) r4
            cf.n5.y(r7)
            r7 = r4
            goto L53
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            cf.n5.y(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L40:
            if (r2 >= r6) goto L55
            r4 = r7[r2]
            r0.f33542a = r7
            r0.f33543b = r2
            r0.f33544c = r6
            r0.f33546e = r3
            java.lang.Object r4 = r4.join(r0)
            if (r4 != r1) goto L53
            return r1
        L53:
            int r2 = r2 + r3
            goto L40
        L55:
            vf.r r6 = vf.r.f34459a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ug.e0.B(ug.i1[], cg.c):java.lang.Object");
    }

    public static final b2 C(c0 c0Var, ag.h hVar, d0 d0Var, kg.e eVar) {
        ag.h hVarE = E(c0Var, hVar);
        d0Var.getClass();
        b2 v1Var = d0Var == d0.f33523b ? new v1(hVarE, eVar) : new b2(hVarE, true);
        v1Var.W(d0Var, v1Var, eVar);
        return v1Var;
    }

    public static /* synthetic */ b2 D(c0 c0Var, ag.h hVar, d0 d0Var, kg.e eVar, int i4) {
        if ((i4 & 1) != 0) {
            hVar = ag.i.f965a;
        }
        if ((i4 & 2) != 0) {
            d0Var = d0.f33522a;
        }
        return C(c0Var, hVar, d0Var, eVar);
    }

    public static final ag.h E(c0 c0Var, ag.h hVar) {
        ag.h hVarQ = q(c0Var.getCoroutineContext(), hVar, true);
        bh.e eVar = p0.f33590a;
        return (hVarQ == eVar || hVarQ.get(ag.d.f964a) != null) ? hVarQ : hVarQ.plus(eVar);
    }

    public static final zg.d F(c0 c0Var, ag.h hVar) {
        return new zg.d(c0Var.getCoroutineContext().plus(hVar));
    }

    public static final Object G(Object obj) {
        return obj instanceof w ? n5.i(((w) obj).f33614a) : obj;
    }

    public static final void H(m mVar, ag.c cVar, boolean z2) {
        Object obj = m.C.get(mVar);
        Throwable thF = mVar.f(obj);
        Object objI = thF != null ? n5.i(thF) : mVar.g(obj);
        if (!z2) {
            cVar.resumeWith(objI);
            return;
        }
        kotlin.jvm.internal.m.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        zg.g gVar = (zg.g) cVar;
        cg.c cVar2 = gVar.f37527e;
        Object obj2 = gVar.C;
        ag.h context = cVar2.getContext();
        Object objN = zg.b.n(context, obj2);
        j2 j2VarO = objN != zg.b.f37517d ? O(cVar2, context, objN) : null;
        try {
            cVar2.resumeWith(objI);
        } finally {
            if (j2VarO == null || j2VarO.Z()) {
                zg.b.g(context, objN);
            }
        }
    }

    public static final Object I(ag.h hVar, kg.e eVar) throws Throwable {
        z0 z0VarA;
        ag.h hVarQ;
        long jT0;
        Thread threadCurrentThread = Thread.currentThread();
        ag.g gVar = ag.d.f964a;
        ag.e eVar2 = (ag.e) hVar.get(gVar);
        ag.i iVar = ag.i.f965a;
        if (eVar2 == null) {
            z0VarA = d2.a();
            hVarQ = q(iVar, hVar.plus(z0VarA), true);
            bh.e eVar3 = p0.f33590a;
            if (hVarQ != eVar3 && hVarQ.get(gVar) == null) {
                hVarQ = hVarQ.plus(eVar3);
            }
        } else {
            if (eVar2 instanceof z0) {
            }
            z0VarA = (z0) d2.f33528a.get();
            hVarQ = q(iVar, hVar, true);
            bh.e eVar4 = p0.f33590a;
            if (hVarQ != eVar4 && hVarQ.get(gVar) == null) {
                hVarQ = hVarQ.plus(eVar4);
            }
        }
        h hVar2 = new h(hVarQ, threadCurrentThread, z0VarA);
        hVar2.W(d0.f33522a, hVar2, eVar);
        z0 z0Var = hVar2.f33557e;
        if (z0Var != null) {
            int i4 = z0.f33625e;
            z0Var.s0(false);
        }
        while (true) {
            if (z0Var != null) {
                try {
                    jT0 = z0Var.t0();
                } catch (Throwable th2) {
                    if (z0Var != null) {
                        int i10 = z0.f33625e;
                        z0Var.p0(false);
                    }
                    throw th2;
                }
            } else {
                jT0 = Long.MAX_VALUE;
            }
            if (hVar2.isCompleted()) {
                break;
            }
            LockSupport.parkNanos(hVar2, jT0);
            if (Thread.interrupted()) {
                hVar2.n(new InterruptedException());
            }
        }
        if (z0Var != null) {
            int i11 = z0.f33625e;
            z0Var.p0(false);
        }
        Object objN = N(t1.f33601a.get(hVar2));
        w wVar = objN instanceof w ? (w) objN : null;
        if (wVar == null) {
            return objN;
        }
        throw wVar.f33614a;
    }

    public static final Object K(g2 g2Var, kg.e eVar) {
        x(g2Var, true, new s0(s(g2Var.f37549d.getContext()).Q(g2Var.f33555e, g2Var, g2Var.f33513c), 0));
        return d9.a.q(g2Var, false, g2Var, eVar);
    }

    public static final String L(ag.c cVar) {
        Object objI;
        if (cVar instanceof zg.g) {
            return ((zg.g) cVar).toString();
        }
        try {
            objI = cVar + '@' + t(cVar);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            objI = cVar.getClass().getName() + '@' + t(cVar);
        }
        return (String) objI;
    }

    public static final long M(long j10) {
        tg.g gVar = tg.a.f33001b;
        boolean z2 = false;
        boolean z8 = j10 > 0;
        if (z8) {
            return tg.a.d(tg.a.f(j10, th.P(999999L, tg.c.NANOSECONDS)));
        }
        if (z8) {
            throw new bb.m(z2);
        }
        return 0L;
    }

    public static final Object N(Object obj) {
        e1 e1Var;
        f1 f1Var = obj instanceof f1 ? (f1) obj : null;
        return (f1Var == null || (e1Var = f1Var.f33547a) == null) ? obj : e1Var;
    }

    public static final j2 O(ag.c cVar, ag.h hVar, Object obj) {
        j2 j2Var = null;
        if ((cVar instanceof cg.d) && hVar.get(k2.f33570a) != null) {
            cg.d callerFrame = (cg.d) cVar;
            while (!(callerFrame instanceof m0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof j2) {
                    j2Var = (j2) callerFrame;
                    break;
                }
            }
            if (j2Var != null) {
                j2Var.b0(hVar, obj);
            }
        }
        return j2Var;
    }

    public static final Object P(ag.h hVar, kg.e eVar, ag.c cVar) throws Throwable {
        Object objN;
        ag.h context = cVar.getContext();
        ag.h hVarPlus = !((Boolean) hVar.fold(Boolean.FALSE, new p3.b(4))).booleanValue() ? context.plus(hVar) : q(context, hVar, false);
        o(hVarPlus);
        if (hVarPlus == context) {
            zg.q qVar = new zg.q(cVar, hVarPlus);
            objN = d9.a.q(qVar, true, qVar, eVar);
        } else {
            ag.d dVar = ag.d.f964a;
            if (kotlin.jvm.internal.m.a(hVarPlus.get(dVar), context.get(dVar))) {
                j2 j2Var = new j2(cVar, hVarPlus);
                ag.h hVar2 = j2Var.f33513c;
                Object objN2 = zg.b.n(hVar2, null);
                try {
                    Object objQ = d9.a.q(j2Var, true, j2Var, eVar);
                    zg.b.g(hVar2, objN2);
                    objN = objQ;
                } catch (Throwable th2) {
                    zg.b.g(hVar2, objN2);
                    throw th2;
                }
            } else {
                m0 m0Var = new m0(cVar, hVarPlus);
                try {
                    zg.b.h(hj.l(hj.d(m0Var, m0Var, eVar)), vf.r.f34459a);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m0.f33576e;
                    do {
                        int i4 = atomicIntegerFieldUpdater.get(m0Var);
                        if (i4 != 0) {
                            if (i4 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objN = N(t1.f33601a.get(m0Var));
                            if (objN instanceof w) {
                                throw ((w) objN).f33614a;
                            }
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(m0Var, 0, 1));
                    objN = bg.a.f2840a;
                } catch (Throwable th3) {
                    th = th3;
                    if (th instanceof l0) {
                        th = ((l0) th).f33571a;
                    }
                    m0Var.resumeWith(n5.i(th));
                    throw th;
                }
            }
        }
        bg.a aVar = bg.a.f2840a;
        return objN;
    }

    public static final Object Q(long j10, kg.e eVar, ag.c cVar) {
        if (j10 <= 0) {
            throw new f2("Timed out immediately", null);
        }
        Object objK = K(new g2(j10, cVar), eVar);
        bg.a aVar = bg.a.f2840a;
        return objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R(long j10, kg.e eVar, ag.c cVar) {
        h2 h2Var;
        kotlin.jvm.internal.c0 c0Var;
        if (cVar instanceof h2) {
            h2Var = (h2) cVar;
            int i4 = h2Var.f33561c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                h2Var.f33561c = i4 - Integer.MIN_VALUE;
            } else {
                h2Var = new h2(cVar);
            }
        } else {
            h2Var = new h2(cVar);
        }
        Object obj = h2Var.f33560b;
        bg.a aVar = bg.a.f2840a;
        int i10 = h2Var.f33561c;
        if (i10 == 0) {
            n5.y(obj);
            if (j10 <= 0) {
                return null;
            }
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            try {
                h2Var.f33559a = c0Var2;
                h2Var.f33561c = 1;
                g2 g2Var = new g2(j10, h2Var);
                c0Var2.f26126a = g2Var;
                Object objK = K(g2Var, eVar);
                return objK == aVar ? aVar : objK;
            } catch (f2 e10) {
                e = e10;
                c0Var = c0Var2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = h2Var.f33559a;
            try {
                n5.y(obj);
                return obj;
            } catch (f2 e11) {
                e = e11;
            }
        }
        if (e.f33548a == c0Var.f26126a) {
            return null;
        }
        throw e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object S(cg.c cVar) {
        Object obj;
        ag.h context = cVar.getContext();
        o(context);
        ag.c cVarL = hj.l(cVar);
        zg.g gVar = cVarL instanceof zg.g ? (zg.g) cVarL : null;
        vf.r rVar = vf.r.f34459a;
        if (gVar == null) {
            obj = rVar;
        } else {
            y yVar = gVar.f37526d;
            if (zg.b.j(yVar, context)) {
                gVar.f37528f = rVar;
                gVar.f33580c = 1;
                yVar.m0(context, gVar);
            } else {
                m2 m2Var = new m2(m2.f33577b);
                ag.h hVarPlus = context.plus(m2Var);
                gVar.f37528f = rVar;
                gVar.f33580c = 1;
                yVar.m0(hVarPlus, gVar);
                if (m2Var.f33578a) {
                    z0 z0VarA = d2.a();
                    wf.k kVar = z0VarA.f33628d;
                    if (kVar != null ? kVar.isEmpty() : true) {
                        obj = rVar;
                    } else {
                        if (z0VarA.f33626b >= 4294967296L) {
                            gVar.f37528f = rVar;
                            gVar.f33580c = 1;
                            z0VarA.q0(gVar);
                            obj = bg.a.f2840a;
                        } else {
                            z0VarA.s0(true);
                            try {
                                gVar.run();
                                do {
                                } while (z0VarA.u0());
                            } catch (Throwable th2) {
                                try {
                                    gVar.j(th2);
                                } catch (Throwable th3) {
                                    z0VarA.p0(true);
                                    throw th3;
                                }
                            }
                            z0VarA.p0(true);
                            obj = rVar;
                        }
                    }
                }
            }
            obj = bg.a.f2840a;
        }
        return obj == bg.a.f2840a ? obj : rVar;
    }

    public static t a() {
        t tVar = new t(true);
        tVar.D(null);
        return tVar;
    }

    public static final zg.d b(ag.h hVar) {
        if (hVar.get(h1.f33558a) == null) {
            hVar = hVar.plus(c());
        }
        return new zg.d(hVar);
    }

    public static k1 c() {
        return new k1(null);
    }

    public static final zg.d d() {
        c2 c2VarE = e();
        bh.e eVar = p0.f33590a;
        return new zg.d(sj.q(c2VarE, zg.n.f37547a));
    }

    public static c2 e() {
        return new c2(null);
    }

    public static final Executor f(y yVar) {
        Executor executorP0;
        a1 a1Var = yVar instanceof a1 ? (a1) yVar : null;
        return (a1Var == null || (executorP0 = a1Var.p0()) == null) ? new o0(yVar) : executorP0;
    }

    public static i0 g(c0 c0Var, vg.d dVar, kg.e eVar, int i4) {
        d0 d0Var = d0.f33525d;
        ag.h hVar = dVar;
        if ((i4 & 1) != 0) {
            hVar = ag.i.f965a;
        }
        if ((i4 & 2) != 0) {
            d0Var = d0.f33522a;
        }
        ag.h hVarE = E(c0Var, hVar);
        i0 u1Var = d0Var == d0.f33523b ? new u1(hVarE, eVar) : new i0(hVarE, true);
        u1Var.W(d0Var, u1Var, eVar);
        return u1Var;
    }

    public static final Object h(ArrayList arrayList, cg.c cVar) {
        return arrayList.isEmpty() ? wf.t.f35060a : new e((h0[]) arrayList.toArray(new h0[0])).a(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void i(ag.c cVar) {
        k0 k0Var;
        if (cVar instanceof k0) {
            k0Var = (k0) cVar;
            int i4 = k0Var.f33568b;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k0Var.f33568b = i4 - Integer.MIN_VALUE;
            } else {
                k0Var = new k0(cVar);
            }
        } else {
            k0Var = new k0(cVar);
        }
        Object obj = k0Var.f33567a;
        bg.a aVar = bg.a.f2840a;
        int i10 = k0Var.f33568b;
        if (i10 == 0) {
            n5.y(obj);
            k0Var.f33568b = 1;
            m mVar = new m(1, hj.l(k0Var));
            mVar.s();
            if (mVar.r() == aVar) {
                return;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        throw new bb.m(18, (byte) 0);
    }

    public static final void j(c0 c0Var, CancellationException cancellationException) {
        i1 i1Var = (i1) c0Var.getCoroutineContext().get(h1.f33558a);
        if (i1Var != null) {
            i1Var.cancel(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + c0Var).toString());
        }
    }

    public static /* synthetic */ void k(i1 i1Var) {
        i1Var.cancel(null);
    }

    public static final Object l(i1 i1Var, cg.i iVar) {
        i1Var.cancel(null);
        Object objJoin = i1Var.join(iVar);
        return objJoin == bg.a.f2840a ? objJoin : vf.r.f34459a;
    }

    public static final Object m(kg.e eVar, ag.c cVar) {
        zg.q qVar = new zg.q(cVar, cVar.getContext());
        Object objQ = d9.a.q(qVar, true, qVar, eVar);
        bg.a aVar = bg.a.f2840a;
        return objQ;
    }

    public static final Object n(long j10, ag.c cVar) {
        if (j10 > 0) {
            m mVar = new m(1, hj.l(cVar));
            mVar.s();
            if (j10 < Long.MAX_VALUE) {
                s(mVar.f33575e).I(j10, mVar);
            }
            Object objR = mVar.r();
            if (objR == bg.a.f2840a) {
                return objR;
            }
        }
        return vf.r.f34459a;
    }

    public static final void o(ag.h hVar) {
        i1 i1Var = (i1) hVar.get(h1.f33558a);
        if (i1Var != null && !i1Var.isActive()) {
            throw i1Var.getCancellationException();
        }
    }

    public static final void p(c0 c0Var) {
        o(c0Var.getCoroutineContext());
    }

    public static final ag.h q(ag.h hVar, ag.h hVar2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) hVar.fold(bool, new p3.b(4))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) hVar2.fold(bool, new p3.b(4))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return hVar.plus(hVar2);
        }
        p3.b bVar = new p3.b(5);
        ag.i iVar = ag.i.f965a;
        ag.h hVar3 = (ag.h) hVar.fold(iVar, bVar);
        Object objFold = hVar2;
        if (zBooleanValue2) {
            objFold = hVar2.fold(iVar, new p3.b(6));
        }
        return hVar3.plus((ag.h) objFold);
    }

    public static final y r(Executor executor) {
        y yVar;
        o0 o0Var = executor instanceof o0 ? (o0) executor : null;
        return (o0Var == null || (yVar = o0Var.f33585a) == null) ? new b1(executor) : yVar;
    }

    public static final j0 s(ag.h hVar) {
        ag.f fVar = hVar.get(ag.d.f964a);
        j0 j0Var = fVar instanceof j0 ? (j0) fVar : null;
        return j0Var == null ? g0.f33552a : j0Var;
    }

    public static final String t(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final i1 u(ag.h hVar) {
        i1 i1Var = (i1) hVar.get(h1.f33558a);
        if (i1Var != null) {
            return i1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + hVar).toString());
    }

    public static final m v(ag.c cVar) {
        m mVar;
        m mVar2;
        if (!(cVar instanceof zg.g)) {
            return new m(1, cVar);
        }
        zg.g gVar = (zg.g) cVar;
        ea.r rVar = zg.b.f37516c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zg.g.D;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            mVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, rVar);
                mVar2 = null;
                break;
            }
            if (obj instanceof m) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, rVar)) {
                        mVar2 = (m) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == obj);
            } else if (obj != rVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (mVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = m.C;
            Object obj2 = atomicReferenceFieldUpdater2.get(mVar2);
            if (!(obj2 instanceof v) || ((v) obj2).f33609d == null) {
                m.f33573f.set(mVar2, 536870911);
                atomicReferenceFieldUpdater2.set(mVar2, b.f33514a);
                mVar = mVar2;
            } else {
                mVar2.o();
            }
            if (mVar != null) {
                return mVar;
            }
        }
        return new m(2, cVar);
    }

    public static final void w(ag.h hVar, Throwable th2) {
        if (th2 instanceof l0) {
            th2 = ((l0) th2).f33571a;
        }
        try {
            a0 a0Var = (a0) hVar.get(z.f33624a);
            if (a0Var != null) {
                a0Var.handleException(hVar, th2);
            } else {
                zg.b.d(hVar, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                a5.f(runtimeException, th2);
                th2 = runtimeException;
            }
            zg.b.d(hVar, th2);
        }
    }

    public static final r0 x(i1 i1Var, boolean z2, l1 l1Var) {
        if (i1Var instanceof t1) {
            return ((t1) i1Var).E(z2, l1Var);
        }
        return i1Var.invokeOnCompletion(l1Var.j(), z2, new df.y1(1, l1Var, l1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 18));
    }

    public static final boolean y(ag.h hVar) {
        i1 i1Var = (i1) hVar.get(h1.f33558a);
        if (i1Var != null) {
            return i1Var.isActive();
        }
        return true;
    }

    public static final boolean z(c0 c0Var) {
        i1 i1Var = (i1) c0Var.getCoroutineContext().get(h1.f33558a);
        if (i1Var != null) {
            return i1Var.isActive();
        }
        return true;
    }
}
