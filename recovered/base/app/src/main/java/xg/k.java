package xg;

import af.t3;
import cf.a5;
import cf.n5;
import gf.h2;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import l0.g2;
import lf.e4;
import ug.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e4 f36116a = new e4(28);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ea.r f36117b = new ea.r("NO_VALUE", 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ea.r f36118c = new ea.r("NONE", 4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ea.r f36119d = new ea.r("PENDING", 4);

    public static final w0 a(int i4, int i10, wg.a aVar) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "replay cannot be negative, but was ").toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(l.c.e(i10, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i4 <= 0 && i10 <= 0 && aVar != wg.a.f35065a) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i11 = i10 + i4;
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
        }
        return new w0(i4, i11, aVar);
    }

    public static /* synthetic */ w0 b(int i4, int i10, int i11) {
        wg.a aVar = wg.a.f35066b;
        if ((i11 & 1) != 0) {
            i4 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            aVar = wg.a.f35065a;
        }
        return a(i4, i10, aVar);
    }

    public static final h1 c(Object obj) {
        if (obj == null) {
            obj = yg.c.f36620b;
        }
        return new h1(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void d(h hVar, Object obj, Object obj2, cg.c cVar) {
        w wVar;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i4 = wVar.f36202c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wVar.f36202c = i4 - Integer.MIN_VALUE;
            } else {
                wVar = new w(cVar);
            }
        } else {
            wVar = new w(cVar);
        }
        Object obj3 = wVar.f36201b;
        Object obj4 = bg.a.f2840a;
        int i10 = wVar.f36202c;
        if (i10 == 0) {
            n5.y(obj3);
            wVar.f36200a = obj2;
            wVar.f36202c = 1;
            if (hVar.emit(obj, wVar) == obj4) {
                return;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = wVar.f36200a;
            n5.y(obj3);
        }
        throw new yg.a(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(n1 n1Var, kg.f fVar, Throwable th2, cg.c cVar) {
        l lVar;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i4 = lVar.f36125c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lVar.f36125c = i4 - Integer.MIN_VALUE;
            } else {
                lVar = new l(cVar);
            }
        } else {
            lVar = new l(cVar);
        }
        Object obj = lVar.f36124b;
        Object obj2 = bg.a.f2840a;
        int i10 = lVar.f36125c;
        try {
            if (i10 == 0) {
                n5.y(obj);
                lVar.f36123a = th2;
                lVar.f36125c = 1;
                if (fVar.invoke(n1Var, th2, lVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = lVar.f36123a;
                n5.y(obj);
            }
            return vf.r.f34459a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                a5.f(th3, th2);
            }
            throw th3;
        }
    }

    public static final void f(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static g g(g gVar, int i4) {
        wg.a aVar = wg.a.f35065a;
        if (i4 < 0 && i4 != -2 && i4 != -1) {
            throw new IllegalArgumentException(l.c.e(i4, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i4 == -1) {
            aVar = wg.a.f35066b;
            i4 = 0;
        }
        int i10 = i4;
        wg.a aVar2 = aVar;
        return gVar instanceof yg.p ? yg.c.b((yg.p) gVar, null, i10, aVar2, 1) : new yg.g(gVar, null, i10, aVar2, 2);
    }

    public static final c h(kg.e eVar) {
        return new c(eVar, ag.i.f965a, -2, wg.a.f35065a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable i(g gVar, h hVar, cg.c cVar) throws Throwable {
        r rVar;
        kotlin.jvm.internal.c0 c0Var;
        ug.i1 i1Var;
        CancellationException cancellationException;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i4 = rVar.f36169c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                rVar.f36169c = i4 - Integer.MIN_VALUE;
            } else {
                rVar = new r(cVar);
            }
        } else {
            rVar = new r(cVar);
        }
        Object obj = rVar.f36168b;
        bg.a aVar = bg.a.f2840a;
        int i10 = rVar.f36169c;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            try {
                h lVar = new androidx.room.l(12, hVar, c0Var2);
                rVar.f36167a = c0Var2;
                rVar.f36169c = 1;
                if (gVar.collect(lVar, rVar) == aVar) {
                    return aVar;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                c0Var = c0Var2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = rVar.f36167a;
            try {
                n5.y(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) c0Var.f26126a;
        if ((th4 != null && th4.equals(th)) || ((i1Var = (ug.i1) rVar.getContext().get(ug.h1.f33558a)) != null && i1Var.isCancelled() && (cancellationException = i1Var.getCancellationException()) != null && cancellationException.equals(th))) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            a5.f(th4, th);
            throw th4;
        }
        a5.f(th, th4);
        throw th;
    }

    public static final d j(kg.e eVar) {
        return new d(eVar, ag.i.f965a, -2, wg.a.f35065a);
    }

    public static final Object k(g gVar, kg.e eVar, cg.i iVar) {
        int i4 = d0.f36063a;
        Object objCollect = g(new yg.j(new dd.z0(eVar, (ag.c) null), gVar, ag.i.f965a, -2, wg.a.f35065a), 0).collect(yg.r.f36645a, iVar);
        bg.a aVar = bg.a.f2840a;
        vf.r rVar = vf.r.f34459a;
        if (objCollect != aVar) {
            objCollect = rVar;
        }
        return objCollect == aVar ? objCollect : rVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public static final u8.m l(g gVar, int i4) {
        wg.l.B.getClass();
        int i10 = wg.k.f35106b;
        if (i4 >= i10) {
            i10 = i4;
        }
        int i11 = i10 - i4;
        if (gVar instanceof yg.e) {
            yg.e eVar = (yg.e) gVar;
            wg.a aVar = eVar.f36624c;
            g gVarF = eVar.f();
            if (gVarF != null) {
                int i12 = eVar.f36623b;
                if (i12 != -3 && i12 != -2 && i12 != 0) {
                    i11 = i12;
                } else if (aVar == wg.a.f35065a) {
                    if (i12 == 0) {
                        i11 = 0;
                    }
                } else if (i4 == 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                return new u8.m(i11, eVar.f36622a, aVar, gVarF);
            }
        }
        return new u8.m(i11, ag.i.f965a, wg.a.f35065a, gVar);
    }

    public static final g m(g gVar) {
        if (gVar instanceof f1) {
            return gVar;
        }
        boolean z2 = gVar instanceof f;
        e4 e4Var = f36116a;
        if (z2) {
            f fVar = (f) gVar;
            if (fVar.f36075b == e4Var) {
                return fVar;
            }
        }
        return new f(gVar, e4Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(xg.h r7, wg.w r8, boolean r9, cg.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof xg.j
            if (r0 == 0) goto L13
            r0 = r10
            xg.j r0 = (xg.j) r0
            int r1 = r0.f36107f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36107f = r1
            goto L18
        L13:
            xg.j r0 = new xg.j
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f36106e
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f36107f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f36105d
            wg.c r7 = r0.f36104c
            wg.w r8 = r0.f36103b
            xg.h r2 = r0.f36102a
            cf.n5.y(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L90
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f36105d
            wg.c r7 = r0.f36104c
            wg.w r8 = r0.f36103b
            xg.h r2 = r0.f36102a
            cf.n5.y(r10)     // Catch: java.lang.Throwable -> L35
            goto L6b
        L4b:
            cf.n5.y(r10)
            boolean r10 = r7 instanceof xg.n1
            if (r10 != 0) goto Lab
            wg.c r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.f36102a = r7     // Catch: java.lang.Throwable -> L35
            r0.f36103b = r8     // Catch: java.lang.Throwable -> L35
            r0.f36104c = r10     // Catch: java.lang.Throwable -> L35
            r0.f36105d = r9     // Catch: java.lang.Throwable -> L35
            r0.f36107f = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L67
            goto L87
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.f36102a = r2     // Catch: java.lang.Throwable -> L35
            r0.f36103b = r8     // Catch: java.lang.Throwable -> L35
            r0.f36104c = r7     // Catch: java.lang.Throwable -> L35
            r0.f36105d = r9     // Catch: java.lang.Throwable -> L35
            r0.f36107f = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
        L87:
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.cancel(r3)
        L8d:
            vf.r r7 = vf.r.f34459a
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9b
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9b:
            if (r3 != 0) goto La7
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La7:
            r8.cancel(r3)
        Laa:
            throw r10
        Lab:
            xg.n1 r7 = (xg.n1) r7
            java.lang.Throwable r7 = r7.f36151a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xg.k.n(xg.h, wg.w, boolean, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object o(g gVar, ag.c cVar) {
        g0 g0Var;
        kotlin.jvm.internal.c0 c0Var;
        yg.a e10;
        e0 e0Var;
        ea.r rVar = yg.c.f36620b;
        if (cVar instanceof g0) {
            g0Var = (g0) cVar;
            int i4 = g0Var.f36084d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g0Var.f36084d = i4 - Integer.MIN_VALUE;
            } else {
                g0Var = new g0(cVar);
            }
        } else {
            g0Var = new g0(cVar);
        }
        Object obj = g0Var.f36083c;
        Object obj2 = bg.a.f2840a;
        int i10 = g0Var.f36084d;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            c0Var2.f26126a = rVar;
            e0 e0Var2 = new e0(c0Var2, 0);
            try {
                g0Var.f36081a = c0Var2;
                g0Var.f36082b = e0Var2;
                g0Var.f36084d = 1;
                if (gVar.collect(e0Var2, g0Var) == obj2) {
                    return obj2;
                }
                c0Var = c0Var2;
            } catch (yg.a e11) {
                c0Var = c0Var2;
                e10 = e11;
                e0Var = e0Var2;
                if (e10.f36614a == e0Var) {
                    throw e10;
                }
                ug.e0.o(g0Var.getContext());
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e0Var = g0Var.f36082b;
            c0Var = g0Var.f36081a;
            try {
                n5.y(obj);
            } catch (yg.a e12) {
                e10 = e12;
                if (e10.f36614a == e0Var) {
                    throw e10;
                }
                ug.e0.o(g0Var.getContext());
            }
        }
        Object obj3 = c0Var.f26126a;
        if (obj3 != rVar) {
            return obj3;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object p(g gVar, kg.e eVar, ag.c cVar) {
        h0 h0Var;
        kotlin.jvm.internal.c0 c0Var;
        yg.a e10;
        androidx.room.l lVar;
        ea.r rVar = yg.c.f36620b;
        if (cVar instanceof h0) {
            h0Var = (h0) cVar;
            int i4 = h0Var.f36094d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                h0Var.f36094d = i4 - Integer.MIN_VALUE;
            } else {
                h0Var = new h0(cVar);
            }
        } else {
            h0Var = new h0(cVar);
        }
        Object obj = h0Var.f36093c;
        Object obj2 = bg.a.f2840a;
        int i10 = h0Var.f36094d;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            c0Var2.f26126a = rVar;
            androidx.room.l lVar2 = new androidx.room.l(15, eVar, c0Var2);
            try {
                h0Var.f36091a = c0Var2;
                h0Var.f36092b = lVar2;
                h0Var.f36094d = 1;
                if (gVar.collect(lVar2, h0Var) == obj2) {
                    return obj2;
                }
                c0Var = c0Var2;
            } catch (yg.a e11) {
                c0Var = c0Var2;
                e10 = e11;
                lVar = lVar2;
                if (e10.f36614a == lVar) {
                    throw e10;
                }
                ug.e0.o(h0Var.getContext());
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = h0Var.f36092b;
            c0Var = h0Var.f36091a;
            try {
                n5.y(obj);
            } catch (yg.a e12) {
                e10 = e12;
                if (e10.f36614a == lVar) {
                    throw e10;
                }
                ug.e0.o(h0Var.getContext());
            }
        }
        Object obj3 = c0Var.f26126a;
        if (obj3 != rVar) {
            return obj3;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(g gVar, cg.c cVar) {
        i0 i0Var;
        kotlin.jvm.internal.c0 c0Var;
        yg.a e10;
        e0 e0Var;
        if (cVar instanceof i0) {
            i0Var = (i0) cVar;
            int i4 = i0Var.f36100d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i0Var.f36100d = i4 - Integer.MIN_VALUE;
            } else {
                i0Var = new i0(cVar);
            }
        } else {
            i0Var = new i0(cVar);
        }
        Object obj = i0Var.f36099c;
        Object obj2 = bg.a.f2840a;
        int i10 = i0Var.f36100d;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            e0 e0Var2 = new e0(c0Var2, 1);
            try {
                i0Var.f36097a = c0Var2;
                i0Var.f36098b = e0Var2;
                i0Var.f36100d = 1;
                if (gVar.collect(e0Var2, i0Var) == obj2) {
                    return obj2;
                }
                c0Var = c0Var2;
            } catch (yg.a e11) {
                c0Var = c0Var2;
                e10 = e11;
                e0Var = e0Var2;
                if (e10.f36614a == e0Var) {
                    throw e10;
                }
                ug.e0.o(i0Var.getContext());
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e0Var = i0Var.f36098b;
            c0Var = i0Var.f36097a;
            try {
                n5.y(obj);
            } catch (yg.a e12) {
                e10 = e12;
                if (e10.f36614a == e0Var) {
                    throw e10;
                }
                ug.e0.o(i0Var.getContext());
            }
        }
        return c0Var.f26126a;
    }

    public static final g r(t0 t0Var, ag.h hVar, int i4, wg.a aVar) {
        return ((i4 == 0 || i4 == -3) && aVar == wg.a.f35065a) ? t0Var : new yg.g(i4, hVar, aVar, t0Var);
    }

    public static final b2 s(g gVar, ug.c0 c0Var) {
        return ug.e0.D(c0Var, null, null, new t3(gVar, (ag.c) null, 24), 3);
    }

    public static final d t(g... gVarArr) {
        int i4 = d0.f36063a;
        return new d(gVarArr.length == 0 ? wf.t.f35060a : new g2(gVarArr, 2), ag.i.f965a, -2, wg.a.f35065a);
    }

    public static final androidx.room.m u(q0 q0Var, kg.e eVar) {
        return new androidx.room.m(6, q0Var, eVar);
    }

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
    public static final r0 v(g gVar, ug.c0 c0Var, int i4) {
        u8.m mVarL = l(gVar, i4);
        w0 w0VarA = a(i4, mVarL.f33374b, (wg.a) mVarL.f33376d);
        ag.h hVar = (ag.h) mVarL.f33377e;
        g gVar2 = (g) mVarL.f33375c;
        b1 b1Var = z0.f36222a;
        ug.e0.C(c0Var, hVar, b1Var.equals(b1Var) ? ug.d0.f33522a : ug.d0.f33525d, new h2(b1Var, gVar2, w0VarA, f36117b, (ag.c) null));
        return new r0(w0VarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object w(g gVar, cg.c cVar) {
        j0 j0Var;
        kotlin.jvm.internal.c0 c0Var;
        ea.r rVar = yg.c.f36620b;
        if (cVar instanceof j0) {
            j0Var = (j0) cVar;
            int i4 = j0Var.f36110c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                j0Var.f36110c = i4 - Integer.MIN_VALUE;
            } else {
                j0Var = new j0(cVar);
            }
        } else {
            j0Var = new j0(cVar);
        }
        Object obj = j0Var.f36109b;
        Object obj2 = bg.a.f2840a;
        int i10 = j0Var.f36110c;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            c0Var2.f26126a = rVar;
            h e0Var = new e0(c0Var2, 2);
            j0Var.f36108a = c0Var2;
            j0Var.f36110c = 1;
            if (gVar.collect(e0Var, j0Var) == obj2) {
                return obj2;
            }
            c0Var = c0Var2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = j0Var.f36108a;
            n5.y(obj);
        }
        Object obj3 = c0Var.f26126a;
        if (obj3 != rVar) {
            return obj3;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    public static final s0 x(g gVar, ug.c0 c0Var, a1 a1Var, Serializable serializable) {
        u8.m mVarL = l(gVar, 1);
        h1 h1VarC = c(serializable);
        ug.e0.C(c0Var, (ag.h) mVarL.f33377e, a1Var.equals(z0.f36222a) ? ug.d0.f33522a : ug.d0.f33525d, new h2(a1Var, (g) mVarL.f33375c, h1VarC, serializable, (ag.c) null));
        return new s0(h1VarC);
    }
}
