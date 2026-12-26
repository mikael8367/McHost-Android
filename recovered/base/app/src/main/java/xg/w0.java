package xg;

import cf.hj;
import cf.n5;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class w0 extends yg.b implements p0, g, yg.p {
    public final wg.a C;
    public Object[] D;
    public long E;
    public long F;
    public int G;
    public int H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36204f;

    public w0(int i4, int i10, wg.a aVar) {
        this.f36203e = i4;
        this.f36204f = i10;
        this.C = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static void k(w0 w0Var, h hVar, ag.c cVar) throws Throwable {
        v0 v0Var;
        w0 w0Var2;
        Throwable th2;
        x0 x0Var;
        h hVar2;
        ug.i1 i1Var;
        if (cVar instanceof v0) {
            v0Var = (v0) cVar;
            int i4 = v0Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v0Var.C = i4 - Integer.MIN_VALUE;
            } else {
                v0Var = new v0(w0Var, cVar);
            }
        } else {
            v0Var = new v0(w0Var, cVar);
        }
        Object obj = v0Var.f36198e;
        bg.a aVar = bg.a.f2840a;
        int i10 = v0Var.C;
        if (i10 != 0) {
            if (i10 == 1) {
                x0Var = v0Var.f36196c;
                h hVar3 = v0Var.f36195b;
                w0 w0Var3 = v0Var.f36194a;
                try {
                    n5.y(obj);
                    hVar2 = hVar3;
                    w0Var = w0Var3;
                    try {
                        i1Var = (ug.i1) v0Var.getContext().get(ug.h1.f33558a);
                    } catch (Throwable th3) {
                        w0Var2 = w0Var;
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    w0Var2 = w0Var3;
                }
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ug.i1 i1Var2 = v0Var.f36197d;
                x0Var = v0Var.f36196c;
                h hVar4 = v0Var.f36195b;
                w0Var2 = v0Var.f36194a;
                try {
                    n5.y(obj);
                    hVar2 = hVar4;
                    i1Var = i1Var2;
                    w0Var = w0Var2;
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            w0Var2.g(x0Var);
            throw th2;
        }
        n5.y(obj);
        x0 x0Var2 = (x0) w0Var.c();
        try {
            if (hVar instanceof k1) {
                v0Var.f36194a = w0Var;
                v0Var.f36195b = hVar;
                v0Var.f36196c = x0Var2;
                v0Var.C = 1;
                if (((k1) hVar).a(v0Var) == aVar) {
                    return;
                }
            }
            hVar2 = hVar;
            x0Var = x0Var2;
            i1Var = (ug.i1) v0Var.getContext().get(ug.h1.f33558a);
        } catch (Throwable th6) {
            w0Var2 = w0Var;
            th2 = th6;
            x0Var = x0Var2;
        }
        while (true) {
            Object objS = w0Var.s(x0Var);
            if (objS == k.f36117b) {
                v0Var.f36194a = w0Var;
                v0Var.f36195b = hVar2;
                v0Var.f36196c = x0Var;
                v0Var.f36197d = i1Var;
                v0Var.C = 2;
                if (w0Var.i(x0Var, v0Var) == aVar) {
                    return;
                }
            } else {
                if (i1Var != null && !i1Var.isActive()) {
                    throw i1Var.getCancellationException();
                }
                v0Var.f36194a = w0Var;
                v0Var.f36195b = hVar2;
                v0Var.f36196c = x0Var;
                v0Var.f36197d = i1Var;
                v0Var.C = 3;
                if (hVar2.emit(objS, v0Var) == aVar) {
                    return;
                }
            }
        }
    }

    @Override // yg.p
    public final g a(ag.h hVar, int i4, wg.a aVar) {
        return k.r(this, hVar, i4, aVar);
    }

    @Override // xg.p0
    public final void b() throws Throwable {
        synchronized (this) {
            try {
                try {
                    t(o() + ((long) this.G), this.F, o() + ((long) this.G), o() + ((long) this.G) + ((long) this.H));
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // xg.g
    public final Object collect(h hVar, ag.c cVar) throws Throwable {
        k(this, hVar, cVar);
        return bg.a.f2840a;
    }

    @Override // yg.b
    public final yg.d d() {
        x0 x0Var = new x0();
        x0Var.f36209a = -1L;
        return x0Var;
    }

    @Override // xg.p0
    public final boolean e(Object obj) {
        int i4;
        boolean z2;
        ag.c[] cVarArrN = yg.c.f36619a;
        synchronized (this) {
            if (q(obj)) {
                cVarArrN = n(cVarArrN);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        for (ag.c cVar : cVarArrN) {
            if (cVar != null) {
                cVar.resumeWith(vf.r.f34459a);
            }
        }
        return z2;
    }

    @Override // xg.p0, xg.h
    public final Object emit(Object obj, ag.c cVar) throws Throwable {
        Throwable th2;
        ag.c[] cVarArrN;
        u0 u0Var;
        if (e(obj)) {
            return vf.r.f34459a;
        }
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        ag.c[] cVarArrN2 = yg.c.f36619a;
        synchronized (this) {
            try {
                if (q(obj)) {
                    try {
                        mVar.resumeWith(vf.r.f34459a);
                        cVarArrN = n(cVarArrN2);
                        u0Var = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        u0 u0Var2 = new u0(this, o() + ((long) (this.G + this.H)), obj, mVar);
                        m(u0Var2);
                        this.H++;
                        if (this.f36204f == 0) {
                            cVarArrN2 = n(cVarArrN2);
                        }
                        cVarArrN = cVarArrN2;
                        u0Var = u0Var2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (u0Var != null) {
                    mVar.v(new ug.j(u0Var, 2));
                }
                for (ag.c cVar2 : cVarArrN) {
                    if (cVar2 != null) {
                        cVar2.resumeWith(vf.r.f34459a);
                    }
                }
                Object objR = mVar.r();
                bg.a aVar = bg.a.f2840a;
                if (objR != aVar) {
                    objR = vf.r.f34459a;
                }
                return objR == aVar ? objR : vf.r.f34459a;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // yg.b
    public final yg.d[] f() {
        return new x0[2];
    }

    public final Object i(x0 x0Var, v0 v0Var) {
        ug.m mVar = new ug.m(1, hj.l(v0Var));
        mVar.s();
        synchronized (this) {
            try {
                if (r(x0Var) < 0) {
                    x0Var.f36210b = mVar;
                } else {
                    mVar.resumeWith(vf.r.f34459a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objR = mVar.r();
        return objR == bg.a.f2840a ? objR : vf.r.f34459a;
    }

    public final void j() {
        if (this.f36204f != 0 || this.H > 1) {
            Object[] objArr = this.D;
            kotlin.jvm.internal.m.c(objArr);
            while (this.H > 0) {
                long jO = o();
                int i4 = this.G;
                int i10 = this.H;
                if (objArr[((int) ((jO + ((long) (i4 + i10))) - 1)) & (objArr.length - 1)] != k.f36117b) {
                    return;
                }
                this.H = i10 - 1;
                k.f(objArr, o() + ((long) (this.G + this.H)), null);
            }
        }
    }

    public final void l() {
        yg.d[] dVarArr;
        Object[] objArr = this.D;
        kotlin.jvm.internal.m.c(objArr);
        k.f(objArr, o(), null);
        this.G--;
        long jO = o() + 1;
        if (this.E < jO) {
            this.E = jO;
        }
        if (this.F < jO) {
            if (this.f36616b != 0 && (dVarArr = this.f36615a) != null) {
                for (yg.d dVar : dVarArr) {
                    if (dVar != null) {
                        x0 x0Var = (x0) dVar;
                        long j = x0Var.f36209a;
                        if (j >= 0 && j < jO) {
                            x0Var.f36209a = jO;
                        }
                    }
                }
            }
            this.F = jO;
        }
    }

    public final void m(Object obj) {
        int i4 = this.G + this.H;
        Object[] objArrP = this.D;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i4 >= objArrP.length) {
            objArrP = p(objArrP, i4, objArrP.length * 2);
        }
        k.f(objArrP, o() + ((long) i4), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ag.c[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final ag.c[] n(ag.c[] cVarArr) {
        yg.d[] dVarArr;
        x0 x0Var;
        ug.m mVar;
        int length = cVarArr.length;
        if (this.f36616b != 0 && (dVarArr = this.f36615a) != null) {
            int length2 = dVarArr.length;
            int i4 = 0;
            cVarArr = cVarArr;
            while (i4 < length2) {
                yg.d dVar = dVarArr[i4];
                if (dVar != null && (mVar = (x0Var = (x0) dVar).f36210b) != null && r(x0Var) >= 0) {
                    int length3 = cVarArr.length;
                    cVarArr = cVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) cVarArr, Math.max(2, cVarArr.length * 2));
                        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
                        cVarArr = objArrCopyOf;
                    }
                    ((ag.c[]) cVarArr)[length] = mVar;
                    x0Var.f36210b = null;
                    length++;
                }
                i4++;
                cVarArr = cVarArr;
            }
        }
        return (ag.c[]) cVarArr;
    }

    public final long o() {
        return Math.min(this.F, this.E);
    }

    public final Object[] p(Object[] objArr, int i4, int i10) {
        if (i10 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i10];
        this.D = objArr2;
        if (objArr != null) {
            long jO = o();
            for (int i11 = 0; i11 < i4; i11++) {
                long j = ((long) i11) + jO;
                k.f(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    public final boolean q(Object obj) {
        int i4;
        long jO;
        long j;
        int i10 = this.f36616b;
        int i11 = this.f36203e;
        if (i10 != 0) {
            int i12 = this.G;
            int i13 = this.f36204f;
            if (i12 < i13 || this.F > this.E) {
                m(obj);
                i4 = this.G + 1;
                this.G = i4;
                if (i4 > i13) {
                    l();
                }
                jO = o() + ((long) this.G);
                j = this.E;
                if (((int) (jO - j)) > i11) {
                    t(1 + j, this.F, o() + ((long) this.G), o() + ((long) this.G) + ((long) this.H));
                }
            } else {
                int iOrdinal = this.C.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal == 1) {
                    m(obj);
                    i4 = this.G + 1;
                    this.G = i4;
                    if (i4 > i13) {
                        l();
                    }
                    jO = o() + ((long) this.G);
                    j = this.E;
                    if (((int) (jO - j)) > i11) {
                        t(1 + j, this.F, o() + ((long) this.G), o() + ((long) this.G) + ((long) this.H));
                    }
                } else if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
            }
        } else if (i11 != 0) {
            m(obj);
            int i14 = this.G + 1;
            this.G = i14;
            if (i14 > i11) {
                l();
            }
            this.F = o() + ((long) this.G);
            return true;
        }
        return true;
    }

    public final long r(x0 x0Var) {
        long j = x0Var.f36209a;
        if (j < o() + ((long) this.G)) {
            return j;
        }
        if (this.f36204f <= 0 && j <= o() && this.H != 0) {
            return j;
        }
        return -1L;
    }

    public final Object s(x0 x0Var) {
        Object obj;
        ag.c[] cVarArrU = yg.c.f36619a;
        synchronized (this) {
            try {
                long jR = r(x0Var);
                if (jR < 0) {
                    obj = k.f36117b;
                } else {
                    long j = x0Var.f36209a;
                    Object[] objArr = this.D;
                    kotlin.jvm.internal.m.c(objArr);
                    Object obj2 = objArr[((int) jR) & (objArr.length - 1)];
                    if (obj2 instanceof u0) {
                        obj2 = ((u0) obj2).f36187c;
                    }
                    x0Var.f36209a = jR + 1;
                    Object obj3 = obj2;
                    cVarArrU = u(j);
                    obj = obj3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (ag.c cVar : cVarArrU) {
            if (cVar != null) {
                cVar.resumeWith(vf.r.f34459a);
            }
        }
        return obj;
    }

    public final void t(long j, long j10, long j11, long j12) {
        long jMin = Math.min(j10, j);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.D;
            kotlin.jvm.internal.m.c(objArr);
            k.f(objArr, jO, null);
        }
        this.E = j;
        this.F = j10;
        this.G = (int) (j11 - jMin);
        this.H = (int) (j12 - j11);
    }

    public final ag.c[] u(long j) {
        long j10;
        long j11;
        ag.c[] cVarArr;
        ag.c[] cVarArr2;
        yg.d[] dVarArr;
        ea.r rVar = k.f36117b;
        ag.c[] cVarArr3 = yg.c.f36619a;
        if (j <= this.F) {
            long jO = o();
            long j12 = ((long) this.G) + jO;
            int i4 = this.f36204f;
            if (i4 == 0 && this.H > 0) {
                j12++;
            }
            int i10 = 0;
            if (this.f36616b != 0 && (dVarArr = this.f36615a) != null) {
                for (yg.d dVar : dVarArr) {
                    if (dVar != null) {
                        long j13 = ((x0) dVar).f36209a;
                        if (j13 >= 0 && j13 < j12) {
                            j12 = j13;
                        }
                    }
                }
            }
            if (j12 > this.F) {
                long jO2 = o() + ((long) this.G);
                int iMin = this.f36616b > 0 ? Math.min(this.H, i4 - ((int) (jO2 - j12))) : this.H;
                long j14 = ((long) this.H) + jO2;
                if (iMin > 0) {
                    j11 = 1;
                    Object[] objArr = this.D;
                    kotlin.jvm.internal.m.c(objArr);
                    ag.c[] cVarArr4 = new ag.c[iMin];
                    long j15 = jO2;
                    while (true) {
                        if (jO2 >= j14) {
                            cVarArr2 = cVarArr4;
                            j10 = j12;
                            break;
                        }
                        cVarArr2 = cVarArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) jO2)];
                        if (obj != rVar) {
                            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            u0 u0Var = (u0) obj;
                            int i11 = i10 + 1;
                            j10 = j12;
                            cVarArr2[i10] = u0Var.f36188d;
                            k.f(objArr, jO2, rVar);
                            k.f(objArr, j15, u0Var.f36187c);
                            j15++;
                            if (i11 >= iMin) {
                                break;
                            }
                            i10 = i11;
                        } else {
                            j10 = j12;
                        }
                        jO2++;
                        cVarArr4 = cVarArr2;
                        j12 = j10;
                    }
                    jO2 = j15;
                    cVarArr = cVarArr2;
                } else {
                    j10 = j12;
                    j11 = 1;
                    cVarArr = cVarArr3;
                }
                int i12 = (int) (jO2 - jO);
                long j16 = this.f36616b == 0 ? jO2 : j10;
                long jMax = Math.max(this.E, jO2 - ((long) Math.min(this.f36203e, i12)));
                if (i4 == 0 && jMax < j14) {
                    Object[] objArr2 = this.D;
                    kotlin.jvm.internal.m.c(objArr2);
                    if (kotlin.jvm.internal.m.a(objArr2[((int) jMax) & (objArr2.length - 1)], rVar)) {
                        jO2 += j11;
                        jMax += j11;
                    }
                }
                t(jMax, j16, jO2, j14);
                j();
                return cVarArr.length == 0 ? cVarArr : n(cVarArr);
            }
        }
        return cVarArr3;
    }
}
