package b5;

import cf.a5;
import cf.n5;
import cf.sj;
import cf.th;
import com.google.android.gms.internal.ads.zu;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements b {
    public final int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f2049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f2050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zb.d f2051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f2052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f2053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2054f;

    public f(zu zuVar) {
        this.f2051c = new zb.d(6);
        this.f2052d = new ThreadLocal();
        tg.g gVar = tg.a.f33001b;
        this.f2054f = th.O(30, tg.c.SECONDS);
        this.C = 2;
        w wVar = new w(1, new af.y(zuVar, 4));
        this.f2049a = wVar;
        this.f2050b = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e A[Catch: all -> 0x01ab, TRY_LEAVE, TryCatch #4 {all -> 0x01ab, blocks: (B:64:0x0125, B:69:0x0143, B:71:0x014e, B:86:0x01af, B:87:0x01b6), top: B:115:0x0125 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0182  */
    /* JADX WARN: Code duplicated, block: B:77:0x018a  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01af A[Catch: all -> 0x01ab, TRY_ENTER, TryCatch #4 {all -> 0x01ab, blocks: (B:64:0x0125, B:69:0x0143, B:71:0x014e, B:86:0x01af, B:87:0x01b6), top: B:115:0x0125 }] */
    @Override // b5.b
    public final Object F(boolean z2, kg.e eVar, ag.c cVar) throws Throwable {
        e eVar2;
        kotlin.jvm.internal.c0 c0Var;
        Throwable th2;
        w wVar;
        ag.h context;
        kg.e eVar3;
        zb.d dVar;
        w wVar2;
        kotlin.jvm.internal.c0 c0Var2;
        boolean z8;
        Object obj;
        kotlin.jvm.internal.c0 c0Var3;
        d0 d0Var;
        boolean z10 = z2;
        if (cVar instanceof e) {
            eVar2 = (e) cVar;
            int i4 = eVar2.F;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                eVar2.F = i4 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(this, cVar);
            }
        } else {
            eVar2 = new e(this, cVar);
        }
        Object objP = eVar2.D;
        bg.a aVar = bg.a.f2840a;
        int i10 = eVar2.F;
        ag.c cVar2 = null;
        if (i10 != 0) {
            if (i10 == 1) {
                n5.y(objP);
                return objP;
            }
            if (i10 == 2) {
                n5.y(objP);
                return objP;
            }
            if (i10 == 3) {
                z10 = eVar2.f2043a;
                dVar = eVar2.C;
                kotlin.jvm.internal.c0 c0Var4 = eVar2.f2048f;
                ag.h hVar = eVar2.f2047e;
                kotlin.jvm.internal.c0 c0Var5 = eVar2.f2046d;
                wVar2 = (w) eVar2.f2045c;
                eVar3 = (kg.e) eVar2.f2044b;
                try {
                    n5.y(objP);
                    c0Var2 = c0Var4;
                    c0Var = c0Var5;
                    context = hVar;
                    try {
                        i iVar = (i) objP;
                        iVar.getClass();
                        kotlin.jvm.internal.m.f(context, "context");
                        iVar.f2063c = context;
                        iVar.f2064d = new Throwable();
                        if (this.f2049a == this.f2050b && z10) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        c0Var2.f26126a = new d0(dVar, iVar, z8);
                        obj = c0Var.f26126a;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        d0 d0Var2 = (d0) obj;
                        a aVar2 = new a(this.f2051c, d0Var2);
                        ThreadLocal threadLocal = this.f2052d;
                        kotlin.jvm.internal.m.f(threadLocal, "<this>");
                        ag.h hVarQ = sj.q(aVar2, new zg.u(d0Var2, threadLocal));
                        a0.k kVar = new a0.k(eVar3, c0Var, null, 9);
                        eVar2.f2044b = wVar2;
                        eVar2.f2045c = c0Var;
                        eVar2.f2046d = null;
                        eVar2.f2047e = null;
                        eVar2.f2048f = null;
                        eVar2.C = null;
                        eVar2.F = 4;
                        objP = ug.e0.P(hVarQ, kVar, eVar2);
                        if (objP != aVar) {
                            c0Var3 = c0Var;
                            wVar = wVar2;
                        }
                        return aVar;
                    } catch (Throwable th3) {
                        th2 = th3;
                        wVar = wVar2;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c0Var = c0Var5;
                    wVar = wVar2;
                    throw th2;
                }
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var3 = (kotlin.jvm.internal.c0) eVar2.f2045c;
            wVar = (w) eVar2.f2044b;
            try {
                n5.y(objP);
            } catch (Throwable th5) {
                c0Var = c0Var3;
                th2 = th5;
            }
            d0Var = (d0) c0Var3.f26126a;
            if (d0Var != null) {
                if (!d0Var.f2042e) {
                    d0Var.f2042e = true;
                    if (d0Var.f2039b.f2061a.g()) {
                        sj.f(d0Var.f2039b, "ROLLBACK TRANSACTION");
                    }
                }
                i iVar2 = d0Var.f2039b;
                iVar2.f2063c = null;
                iVar2.f2064d = null;
                wVar.e(iVar2);
            }
            return objP;
        }
        n5.y(objP);
        if (this.f2053e) {
            sj.u(21, "Connection pool is closed");
            throw null;
        }
        d0 d0Var3 = (d0) this.f2052d.get();
        if (d0Var3 == null) {
            a aVar3 = (a) eVar2.getContext().get(this.f2051c);
            d0Var3 = aVar3 != null ? aVar3.f2014b : null;
        }
        if (d0Var3 == null) {
            w wVar3 = z10 ? this.f2049a : this.f2050b;
            c0Var = new kotlin.jvm.internal.c0();
            try {
                context = eVar2.getContext();
                zb.d dVar2 = this.f2051c;
                long j = this.f2054f;
                d dVar3 = new d(this, z10);
                eVar2.f2044b = eVar;
                eVar2.f2045c = wVar3;
                eVar2.f2046d = c0Var;
                eVar2.f2047e = context;
                eVar2.f2048f = c0Var;
                eVar2.C = dVar2;
                eVar2.f2043a = z10;
                eVar2.F = 3;
                Object objB = wVar3.b(j, dVar3, eVar2);
                if (objB != aVar) {
                    eVar3 = eVar;
                    dVar = dVar2;
                    wVar2 = wVar3;
                    objP = objB;
                    c0Var2 = c0Var;
                    i iVar3 = (i) objP;
                    iVar3.getClass();
                    kotlin.jvm.internal.m.f(context, "context");
                    iVar3.f2063c = context;
                    iVar3.f2064d = new Throwable();
                    if (this.f2049a == this.f2050b) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    c0Var2.f26126a = new d0(dVar, iVar3, z8);
                    obj = c0Var.f26126a;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    d0 d0Var4 = (d0) obj;
                    a aVar4 = new a(this.f2051c, d0Var4);
                    ThreadLocal threadLocal2 = this.f2052d;
                    kotlin.jvm.internal.m.f(threadLocal2, "<this>");
                    ag.h hVarQ2 = sj.q(aVar4, new zg.u(d0Var4, threadLocal2));
                    a0.k kVar2 = new a0.k(eVar3, c0Var, null, 9);
                    eVar2.f2044b = wVar2;
                    eVar2.f2045c = c0Var;
                    eVar2.f2046d = null;
                    eVar2.f2047e = null;
                    eVar2.f2048f = null;
                    eVar2.C = null;
                    eVar2.F = 4;
                    objP = ug.e0.P(hVarQ2, kVar2, eVar2);
                    if (objP != aVar) {
                        c0Var3 = c0Var;
                        wVar = wVar2;
                        d0Var = (d0) c0Var3.f26126a;
                        if (d0Var != null) {
                            if (!d0Var.f2042e) {
                                d0Var.f2042e = true;
                                if (d0Var.f2039b.f2061a.g()) {
                                    sj.f(d0Var.f2039b, "ROLLBACK TRANSACTION");
                                }
                            }
                            i iVar4 = d0Var.f2039b;
                            iVar4.f2063c = null;
                            iVar4.f2064d = null;
                            wVar.e(iVar4);
                        }
                        return objP;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                wVar = wVar3;
            }
        } else {
            if (!z10 && d0Var3.f2040c) {
                sj.u(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            if (eVar2.getContext().get(this.f2051c) == null) {
                a aVar5 = new a(this.f2051c, d0Var3);
                ThreadLocal threadLocal3 = this.f2052d;
                kotlin.jvm.internal.m.f(threadLocal3, "<this>");
                ag.h hVarQ3 = sj.q(aVar5, new zg.u(d0Var3, threadLocal3));
                a0.k kVar3 = new a0.k(eVar, d0Var3, cVar2, 8);
                eVar2.F = 1;
                Object objP2 = ug.e0.P(hVarQ3, kVar3, eVar2);
                if (objP2 != aVar) {
                    return objP2;
                }
            } else {
                eVar2.F = 2;
                Object objInvoke = eVar.invoke(d0Var3, eVar2);
                if (objInvoke != aVar) {
                    return objInvoke;
                }
            }
        }
        return aVar;
        try {
            throw th2;
        } catch (Throwable th7) {
            try {
                d0 d0Var5 = (d0) c0Var.f26126a;
                if (d0Var5 == null) {
                    throw th7;
                }
                if (!d0Var5.f2042e) {
                    d0Var5.f2042e = true;
                    if (d0Var5.f2039b.f2061a.g()) {
                        sj.f(d0Var5.f2039b, "ROLLBACK TRANSACTION");
                    }
                }
                i iVar5 = d0Var5.f2039b;
                iVar5.f2063c = null;
                iVar5.f2064d = null;
                wVar.e(iVar5);
                throw th7;
            } catch (Throwable th8) {
                a5.f(th2, th8);
                throw th7;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f2053e) {
            return;
        }
        this.f2053e = true;
        this.f2049a.c();
        this.f2050b.c();
    }

    public f(final zu zuVar, final String fileName, int i4) {
        kotlin.jvm.internal.m.f(fileName, "fileName");
        this.f2051c = new zb.d(6);
        this.f2052d = new ThreadLocal();
        tg.g gVar = tg.a.f33001b;
        this.f2054f = th.O(30, tg.c.SECONDS);
        this.C = 2;
        if (i4 > 0) {
            final int i10 = 0;
            this.f2049a = new w(i4, new kg.a() { // from class: b5.c
                @Override // kg.a
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            g5.a aVarD = zuVar.d(fileName);
                            sj.f(aVarD, "PRAGMA query_only = 1");
                            return aVarD;
                        default:
                            return zuVar.d(fileName);
                    }
                }
            });
            final int i11 = 1;
            this.f2050b = new w(1, new kg.a() { // from class: b5.c
                @Override // kg.a
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            g5.a aVarD = zuVar.d(fileName);
                            sj.f(aVarD, "PRAGMA query_only = 1");
                            return aVarD;
                        default:
                            return zuVar.d(fileName);
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
    }
}
