package w3;

import af.l3;
import af.m3;
import cf.a5;
import cf.b7;
import cf.j5;
import cf.n5;
import cf.pj;
import java.util.List;
import ug.b2;
import ug.h1;
import ug.i1;
import v.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f34694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f34695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ug.c0 f34696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d6.f f34697d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b2 f34700g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ic.v f34702i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final we.m f34704l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.b f34698e = new dh.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.room.v f34701h = new androidx.room.v();
    public final vf.k j = j5.z(new m(this, 1));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final vf.k f34703k = j5.z(new m(this, 0));

    public x(b0 b0Var, List list, c cVar, ug.c0 c0Var) {
        this.f34694a = b0Var;
        this.f34695b = cVar;
        this.f34696c = c0Var;
        ag.c cVar2 = null;
        this.f34697d = new d6.f(new v.c(this, cVar2, 8));
        this.f34702i = new ic.v(this, list);
        u.c cVar3 = new u.c(this, 10);
        qf.q0 q0Var = new qf.q0(this, cVar2, 17);
        we.m mVar = new we.m();
        mVar.f35031a = c0Var;
        mVar.f35032b = q0Var;
        mVar.f35033c = pj.c(Integer.MAX_VALUE, 6, null);
        mVar.f35034d = new n6.d(13);
        i1 i1Var = (i1) c0Var.getCoroutineContext().get(h1.f33558a);
        if (i1Var != null) {
            i1Var.invokeOnCompletion(new a2(2, cVar3, mVar));
        }
        this.f34704l = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(x xVar, cg.c cVar) {
        q qVar;
        dh.b bVar;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i4 = qVar.f34640e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                qVar.f34640e = i4 - Integer.MIN_VALUE;
            } else {
                qVar = new q(xVar, cVar);
            }
        } else {
            qVar = new q(xVar, cVar);
        }
        Object obj = qVar.f34638c;
        bg.a aVar = bg.a.f2840a;
        int i10 = qVar.f34640e;
        if (i10 == 0) {
            n5.y(obj);
            bVar = xVar.f34698e;
            qVar.f34636a = xVar;
            qVar.f34637b = bVar;
            qVar.f34640e = 1;
            if (bVar.I(qVar) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dh.b bVar2 = qVar.f34637b;
            x xVar2 = qVar.f34636a;
            n5.y(obj);
            bVar = bVar2;
            xVar = xVar2;
        }
        try {
            int i11 = xVar.f34699f - 1;
            xVar.f34699f = i11;
            if (i11 == 0) {
                b2 b2Var = xVar.f34700g;
                if (b2Var != null) {
                    b2Var.cancel(null);
                }
                xVar.f34700g = null;
            }
            return vf.r.f34459a;
        } finally {
            bVar.Q(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b5, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r2v9, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r9v0, types: [w3.x] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6, types: [w3.x] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(w3.x r9, w3.j0 r10, cg.c r11) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.x.c(w3.x, w3.j0, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(x xVar, cg.c cVar) {
        s sVar;
        dh.b bVar;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i4 = sVar.f34655e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sVar.f34655e = i4 - Integer.MIN_VALUE;
            } else {
                sVar = new s(xVar, cVar);
            }
        } else {
            sVar = new s(xVar, cVar);
        }
        Object obj = sVar.f34653c;
        bg.a aVar = bg.a.f2840a;
        int i10 = sVar.f34655e;
        if (i10 == 0) {
            n5.y(obj);
            bVar = xVar.f34698e;
            sVar.f34651a = xVar;
            sVar.f34652b = bVar;
            sVar.f34655e = 1;
            if (bVar.I(sVar) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dh.b bVar2 = sVar.f34652b;
            x xVar2 = sVar.f34651a;
            n5.y(obj);
            bVar = bVar2;
            xVar = xVar2;
        }
        ag.c cVar2 = null;
        try {
            int i11 = xVar.f34699f + 1;
            xVar.f34699f = i11;
            if (i11 == 1) {
                xVar.f34700g = ug.e0.D(xVar.f34696c, null, null, new n(xVar, cVar2, 1), 3);
            }
            return vf.r.f34459a;
        } finally {
            bVar.Q(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(x xVar, boolean z2, ag.c cVar) {
        u uVar;
        x xVar2;
        y0 y0Var;
        x xVar3;
        vf.g gVar;
        y0 y0Var2;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i4 = uVar.f34671f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                uVar.f34671f = i4 - Integer.MIN_VALUE;
            } else {
                uVar = new u(xVar, cVar);
            }
        } else {
            uVar = new u(xVar, cVar);
        }
        Object objA = uVar.f34669d;
        bg.a aVar = bg.a.f2840a;
        int i10 = uVar.f34671f;
        if (i10 == 0) {
            n5.y(objA);
            y0 y0VarB = xVar.f34701h.b();
            if (y0VarB instanceof z0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            i0 i0VarG = xVar.g();
            uVar.f34666a = xVar;
            uVar.f34667b = y0VarB;
            uVar.f34668c = z2;
            uVar.f34671f = 1;
            Object objD = i0VarG.d(uVar);
            if (objD != aVar) {
                xVar2 = xVar;
                y0Var = y0VarB;
                objA = objD;
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                xVar3 = uVar.f34666a;
                n5.y(objA);
                gVar = (vf.g) objA;
                y0Var2 = (y0) gVar.f34445a;
                if (((Boolean) gVar.f34446b).booleanValue()) {
                    xVar3.f34701h.d(y0Var2);
                }
                return y0Var2;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar3 = uVar.f34666a;
            n5.y(objA);
            gVar = (vf.g) objA;
            y0Var2 = (y0) gVar.f34445a;
            if (((Boolean) gVar.f34446b).booleanValue()) {
                xVar3.f34701h.d(y0Var2);
            }
            return y0Var2;
        }
        z2 = uVar.f34668c;
        y0Var = uVar.f34667b;
        xVar2 = uVar.f34666a;
        n5.y(objA);
        int iIntValue = ((Number) objA).intValue();
        boolean z8 = y0Var instanceof d;
        int i11 = z8 ? y0Var.f34713a : -1;
        if (z8 && iIntValue == i11) {
            return y0Var;
        }
        ag.c cVar2 = null;
        if (z2) {
            i0 i0VarG2 = xVar2.g();
            af.i1 i1Var = new af.i1(xVar2, null);
            uVar.f34666a = xVar2;
            uVar.f34667b = null;
            uVar.f34671f = 2;
            objA = i0VarG2.c(i1Var, uVar);
            if (objA != aVar) {
                xVar3 = xVar2;
                gVar = (vf.g) objA;
                y0Var2 = (y0) gVar.f34445a;
                if (((Boolean) gVar.f34446b).booleanValue()) {
                    xVar3.f34701h.d(y0Var2);
                }
                return y0Var2;
            }
        } else {
            i0 i0VarG3 = xVar2.g();
            lf.m0 m0Var = new lf.m0(xVar2, i11, cVar2, 1);
            uVar.f34666a = xVar2;
            uVar.f34667b = null;
            uVar.f34671f = 3;
            objA = i0VarG3.a(m0Var, uVar);
            if (objA != aVar) {
                xVar3 = xVar2;
                gVar = (vf.g) objA;
                y0Var2 = (y0) gVar.f34445a;
                if (((Boolean) gVar.f34446b).booleanValue()) {
                    xVar3.f34701h.d(y0Var2);
                }
                return y0Var2;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[Catch: b -> 0x0065, TryCatch #1 {b -> 0x0065, blocks: (B:20:0x0060, B:55:0x0105, B:25:0x006e, B:52:0x00e6, B:33:0x008b, B:41:0x00a5, B:43:0x00ab, B:37:0x0094, B:49:0x00d3), top: B:80:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:64:0x0144 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:62:0x0130, B:64:0x0144, B:65:0x014c), top: B:79:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x014c A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #0 {all -> 0x0171, blocks: (B:62:0x0130, B:64:0x0144, B:65:0x014c), top: B:79:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x015d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0165  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object f(x xVar, boolean z2, cg.c cVar) {
        v vVar;
        x xVar2;
        boolean z8;
        kotlin.jvm.internal.c0 c0Var;
        kotlin.jvm.internal.c0 c0Var2;
        b bVar;
        kotlin.jvm.internal.a0 a0Var;
        Throwable th2;
        b bVar2;
        l3 l3Var;
        Object objC;
        kotlin.jvm.internal.c0 c0Var3;
        kotlin.jvm.internal.a0 a0Var2;
        int iHashCode;
        Object objD;
        x xVar3;
        int i4;
        Object obj;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i10 = vVar.E;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.E = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(xVar, cVar);
            }
        } else {
            vVar = new v(xVar, cVar);
        }
        v vVar2 = vVar;
        Object objD2 = vVar2.C;
        Object dVar = bg.a.f2840a;
        ag.c cVar2 = null;
        try {
            switch (vVar2.E) {
                case 0:
                    n5.y(objD2);
                    if (z2) {
                        vVar2.f34674a = xVar;
                        vVar2.f34678e = z2;
                        vVar2.E = 1;
                        objD2 = xVar.i(vVar2);
                        if (objD2 != dVar) {
                            if (objD2 != null) {
                                iHashCode = objD2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            i0 i0VarG = xVar.g();
                            vVar2.f34674a = xVar;
                            vVar2.f34675b = objD2;
                            vVar2.f34678e = z2;
                            vVar2.f34679f = iHashCode;
                            vVar2.E = 2;
                            objD = i0VarG.d(vVar2);
                            if (objD != dVar) {
                                xVar3 = xVar;
                                i4 = iHashCode;
                                obj = objD2;
                                objD2 = objD;
                                return new d(obj, i4, ((Number) objD2).intValue());
                            }
                        }
                    } else {
                        i0 i0VarG2 = xVar.g();
                        vVar2.f34674a = xVar;
                        vVar2.f34678e = z2;
                        vVar2.E = 3;
                        objD2 = i0VarG2.d(vVar2);
                        if (objD2 != dVar) {
                            int iIntValue = ((Number) objD2).intValue();
                            i0 i0VarG3 = xVar.g();
                            lf.m0 m0Var = new lf.m0(xVar, iIntValue, cVar2, 2);
                            vVar2.f34674a = xVar;
                            vVar2.f34678e = z2;
                            vVar2.E = 4;
                            objD2 = i0VarG3.a(m0Var, vVar2);
                            if (objD2 == dVar) {
                            }
                            return (d) objD2;
                        }
                    }
                    return dVar;
                case 1:
                    z2 = vVar2.f34678e;
                    xVar = (x) vVar2.f34674a;
                    n5.y(objD2);
                    if (objD2 != null) {
                        iHashCode = objD2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    i0 i0VarG4 = xVar.g();
                    vVar2.f34674a = xVar;
                    vVar2.f34675b = objD2;
                    vVar2.f34678e = z2;
                    vVar2.f34679f = iHashCode;
                    vVar2.E = 2;
                    objD = i0VarG4.d(vVar2);
                    if (objD != dVar) {
                        xVar3 = xVar;
                        i4 = iHashCode;
                        obj = objD2;
                        objD2 = objD;
                        return new d(obj, i4, ((Number) objD2).intValue());
                    }
                    return dVar;
                case 2:
                    i4 = vVar2.f34679f;
                    z2 = vVar2.f34678e;
                    obj = vVar2.f34675b;
                    xVar3 = (x) vVar2.f34674a;
                    try {
                        n5.y(objD2);
                        return new d(obj, i4, ((Number) objD2).intValue());
                    } catch (b e10) {
                        e = e10;
                        xVar = xVar3;
                        kotlin.jvm.internal.c0 c0Var4 = new kotlin.jvm.internal.c0();
                        c cVar3 = xVar.f34695b;
                        vVar2.f34674a = xVar;
                        vVar2.f34675b = e;
                        vVar2.f34676c = c0Var4;
                        vVar2.f34677d = c0Var4;
                        vVar2.f34678e = z2;
                        vVar2.E = 5;
                        Object objG = cVar3.g(e);
                        if (objG != dVar) {
                            xVar2 = xVar;
                            z8 = z2;
                            c0Var = c0Var4;
                            c0Var2 = c0Var;
                            bVar = e;
                            objD2 = objG;
                            c0Var.f26126a = objD2;
                            a0Var = new kotlin.jvm.internal.a0();
                            try {
                                l3Var = new l3(c0Var2, xVar2, a0Var, cVar2, 10);
                                vVar2.f34674a = bVar;
                                vVar2.f34675b = c0Var2;
                                vVar2.f34676c = a0Var;
                                vVar2.f34677d = null;
                                vVar2.E = 6;
                                if (z8) {
                                    xVar2.getClass();
                                    objC = l3Var.invoke(vVar2);
                                } else {
                                    objC = xVar2.g().c(new m3(l3Var, cVar2, 4), vVar2);
                                }
                                if (objC != dVar) {
                                    c0Var3 = c0Var2;
                                    a0Var2 = a0Var;
                                    Object obj2 = c0Var3.f26126a;
                                    dVar = new d(obj2, obj2 != null ? obj2.hashCode() : 0, a0Var2.f26120a);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                bVar2 = bVar;
                                a5.f(bVar2, th2);
                                throw bVar2;
                            }
                        }
                        return dVar;
                    }
                case 3:
                    z2 = vVar2.f34678e;
                    xVar = (x) vVar2.f34674a;
                    n5.y(objD2);
                    int iIntValue2 = ((Number) objD2).intValue();
                    i0 i0VarG5 = xVar.g();
                    lf.m0 m0Var2 = new lf.m0(xVar, iIntValue2, cVar2, 2);
                    vVar2.f34674a = xVar;
                    vVar2.f34678e = z2;
                    vVar2.E = 4;
                    objD2 = i0VarG5.a(m0Var2, vVar2);
                    if (objD2 == dVar) {
                        return dVar;
                    }
                    return (d) objD2;
                case 4:
                    boolean z10 = vVar2.f34678e;
                    n5.y(objD2);
                    return (d) objD2;
                case 5:
                    z8 = vVar2.f34678e;
                    c0Var = vVar2.f34677d;
                    kotlin.jvm.internal.c0 c0Var5 = (kotlin.jvm.internal.c0) vVar2.f34676c;
                    b bVar3 = (b) vVar2.f34675b;
                    x xVar4 = (x) vVar2.f34674a;
                    n5.y(objD2);
                    xVar2 = xVar4;
                    c0Var2 = c0Var5;
                    bVar = bVar3;
                    c0Var.f26126a = objD2;
                    a0Var = new kotlin.jvm.internal.a0();
                    l3Var = new l3(c0Var2, xVar2, a0Var, cVar2, 10);
                    vVar2.f34674a = bVar;
                    vVar2.f34675b = c0Var2;
                    vVar2.f34676c = a0Var;
                    vVar2.f34677d = null;
                    vVar2.E = 6;
                    if (z8) {
                        xVar2.getClass();
                        objC = l3Var.invoke(vVar2);
                    } else {
                        objC = xVar2.g().c(new m3(l3Var, cVar2, 4), vVar2);
                    }
                    if (objC != dVar) {
                        c0Var3 = c0Var2;
                        a0Var2 = a0Var;
                        Object obj3 = c0Var3.f26126a;
                        dVar = new d(obj3, obj3 != null ? obj3.hashCode() : 0, a0Var2.f26120a);
                    }
                    return dVar;
                case 6:
                    a0Var2 = (kotlin.jvm.internal.a0) vVar2.f34676c;
                    c0Var3 = (kotlin.jvm.internal.c0) vVar2.f34675b;
                    bVar2 = (b) vVar2.f34674a;
                    try {
                        n5.y(objD2);
                        Object obj4 = c0Var3.f26126a;
                        dVar = new d(obj4, obj4 != null ? obj4.hashCode() : 0, a0Var2.f26120a);
                        return dVar;
                    } catch (Throwable th4) {
                        th2 = th4;
                        a5.f(bVar2, th2);
                        throw bVar2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (b e11) {
            e = e11;
        }
    }

    @Override // w3.g
    public final Object a(kg.e eVar, ag.c cVar) {
        b1 b1Var = (b1) cVar.getContext().get(h.f34570a);
        if (b1Var != null) {
            b1Var.a(this);
        }
        return ug.e0.P(new b1(b1Var, this), new v.c(this, eVar, (ag.c) null), cVar);
    }

    public final i0 g() {
        return (i0) this.f34703k.getValue();
    }

    @Override // w3.g
    public final xg.g getData() {
        return this.f34697d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r4.g(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(cg.c r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof w3.t
            if (r0 == 0) goto L13
            r0 = r6
            w3.t r0 = (w3.t) r0
            int r1 = r0.f34665e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f34665e = r1
            goto L18
        L13:
            w3.t r0 = new w3.t
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f34663c
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f34665e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r1 = r0.f34662b
            w3.x r0 = r0.f34661a
            cf.n5.y(r6)     // Catch: java.lang.Throwable -> L2e
            goto L66
        L2e:
            r6 = move-exception
            goto L6d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L38:
            w3.x r2 = r0.f34661a
            cf.n5.y(r6)
            goto L51
        L3e:
            cf.n5.y(r6)
            w3.i0 r6 = r5.g()
            r0.f34661a = r5
            r0.f34665e = r4
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L50
            goto L65
        L50:
            r2 = r5
        L51:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            ic.v r4 = r2.f34702i     // Catch: java.lang.Throwable -> L69
            r0.f34661a = r2     // Catch: java.lang.Throwable -> L69
            r0.f34662b = r6     // Catch: java.lang.Throwable -> L69
            r0.f34665e = r3     // Catch: java.lang.Throwable -> L69
            java.lang.Object r6 = r4.g(r0)     // Catch: java.lang.Throwable -> L69
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            vf.r r6 = vf.r.f34459a
            return r6
        L69:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L6d:
            androidx.room.v r0 = r0.f34701h
            w3.r0 r2 = new w3.r0
            r2.<init>(r1, r6)
            r0.d(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.x.h(cg.c):java.lang.Object");
    }

    public final Object i(cg.c cVar) {
        return ((e0) this.j.getValue()).a(new o(3, (ag.c) null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z2, cg.c cVar) {
        w wVar;
        kotlin.jvm.internal.a0 a0Var;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i4 = wVar.f34688d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wVar.f34688d = i4 - Integer.MIN_VALUE;
            } else {
                wVar = new w(this, cVar);
            }
        } else {
            wVar = new w(this, cVar);
        }
        Object obj2 = wVar.f34686b;
        bg.a aVar = bg.a.f2840a;
        int i10 = wVar.f34688d;
        if (i10 == 0) {
            n5.y(obj2);
            kotlin.jvm.internal.a0 a0Var2 = new kotlin.jvm.internal.a0();
            e0 e0Var = (e0) this.j.getValue();
            b7 b7Var = new b7(a0Var2, this, obj, z2, null);
            wVar.f34685a = a0Var2;
            wVar.f34688d = 1;
            if (e0Var.b(b7Var, wVar) == aVar) {
                return aVar;
            }
            a0Var = a0Var2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a0Var = wVar.f34685a;
            n5.y(obj2);
        }
        return new Integer(a0Var.f26120a);
    }
}
