package b5;

import androidx.room.b1;
import androidx.room.c1;
import cf.n5;
import cf.sj;
import cf.t5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements c1, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zb.d f2038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f2039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wf.k f2041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f2042e;

    public d0(zb.d connectionElementKey, i iVar, boolean z2) {
        kotlin.jvm.internal.m.f(connectionElementKey, "connectionElementKey");
        this.f2038a = connectionElementKey;
        this.f2039b = iVar;
        this.f2040c = z2;
        this.f2041d = new wf.k();
    }

    @Override // androidx.room.c1
    public final Object a(b1 b1Var, kg.e eVar, cg.i iVar) {
        if (this.f2042e) {
            sj.u(21, "Connection is recycled");
            throw null;
        }
        a aVar = (a) iVar.getContext().get(this.f2038a);
        if (aVar != null && aVar.f2014b == this) {
            return g(b1Var, eVar, iVar);
        }
        sj.u(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // b5.e0
    public final g5.a b() {
        return this.f2039b;
    }

    @Override // androidx.room.c1
    public final Boolean c(ag.c cVar) {
        if (this.f2042e) {
            sj.u(21, "Connection is recycled");
            throw null;
        }
        a aVar = (a) cVar.getContext().get(this.f2038a);
        if (aVar != null && aVar.f2014b == this) {
            return Boolean.valueOf(!this.f2041d.isEmpty() || this.f2039b.f2061a.g());
        }
        sj.u(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.x
    public final Object d(String str, kg.c cVar, cg.c cVar2) {
        c0 c0Var;
        i iVar;
        if (cVar2 instanceof c0) {
            c0Var = (c0) cVar2;
            int i4 = c0Var.f2034f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0Var.f2034f = i4 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(this, cVar2);
            }
        } else {
            c0Var = new c0(this, cVar2);
        }
        Object obj = c0Var.f2032d;
        bg.a aVar = bg.a.f2840a;
        int i10 = c0Var.f2034f;
        if (i10 == 0) {
            n5.y(obj);
            if (this.f2042e) {
                sj.u(21, "Connection is recycled");
                throw null;
            }
            a aVar2 = (a) c0Var.getContext().get(this.f2038a);
            if (aVar2 == null || aVar2.f2014b != this) {
                sj.u(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            iVar = this.f2039b;
            c0Var.f2029a = str;
            c0Var.f2030b = cVar;
            c0Var.f2031c = iVar;
            c0Var.f2034f = 1;
            if (iVar.f2062b.I(c0Var) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i iVar2 = c0Var.f2031c;
            cVar = c0Var.f2030b;
            String str2 = c0Var.f2029a;
            n5.y(obj);
            iVar = iVar2;
            str = str2;
        }
        try {
            x xVar = new x(this, this.f2039b.j0(str));
            try {
                Object objInvoke = cVar.invoke(xVar);
                t5.e(xVar, null);
                iVar.Q(null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    t5.e(xVar, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            iVar.Q(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(b1 b1Var, cg.c cVar) {
        z zVar;
        i iVar;
        wf.k kVar = this.f2041d;
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i4 = zVar.f2133e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zVar.f2133e = i4 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, cVar);
            }
        } else {
            zVar = new z(this, cVar);
        }
        Object obj = zVar.f2131c;
        bg.a aVar = bg.a.f2840a;
        int i10 = zVar.f2133e;
        i iVar2 = this.f2039b;
        if (i10 == 0) {
            n5.y(obj);
            zVar.f2129a = b1Var;
            zVar.f2130b = iVar2;
            zVar.f2133e = 1;
            if (iVar2.f2062b.I(zVar) == aVar) {
                return aVar;
            }
            iVar = iVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i iVar3 = zVar.f2130b;
            b1 b1Var2 = zVar.f2129a;
            n5.y(obj);
            iVar = iVar3;
            b1Var = b1Var2;
        }
        try {
            int i11 = kVar.f35058c;
            if (kVar.isEmpty()) {
                int iOrdinal = b1Var.ordinal();
                if (iOrdinal == 0) {
                    sj.f(iVar2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    sj.f(iVar2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                    sj.f(iVar2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                sj.f(iVar2, "SAVEPOINT '" + i11 + '\'');
            }
            kVar.addLast(new y(i11));
            vf.r rVar = vf.r.f34459a;
            iVar.Q(null);
            return rVar;
        } catch (Throwable th2) {
            iVar.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z2, cg.c cVar) {
        a0 a0Var;
        i iVar;
        wf.k kVar = this.f2041d;
        if (cVar instanceof a0) {
            a0Var = (a0) cVar;
            int i4 = a0Var.f2019e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a0Var.f2019e = i4 - Integer.MIN_VALUE;
            } else {
                a0Var = new a0(this, cVar);
            }
        } else {
            a0Var = new a0(this, cVar);
        }
        Object obj = a0Var.f2017c;
        bg.a aVar = bg.a.f2840a;
        int i10 = a0Var.f2019e;
        i iVar2 = this.f2039b;
        if (i10 == 0) {
            n5.y(obj);
            a0Var.f2016b = iVar2;
            a0Var.f2015a = z2;
            a0Var.f2019e = 1;
            if (iVar2.f2062b.I(a0Var) == aVar) {
                return aVar;
            }
            iVar = iVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = a0Var.f2015a;
            iVar = a0Var.f2016b;
            n5.y(obj);
        }
        try {
            if (kVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            y yVar = (y) wf.r.b0(kVar);
            if (z2) {
                yVar.getClass();
                if (kVar.isEmpty()) {
                    sj.f(iVar2, "END TRANSACTION");
                } else {
                    sj.f(iVar2, "RELEASE SAVEPOINT '" + yVar.f2128a + '\'');
                }
            } else if (kVar.isEmpty()) {
                sj.f(iVar2, "ROLLBACK TRANSACTION");
            } else {
                sj.f(iVar2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + yVar.f2128a + '\'');
            }
            vf.r rVar = vf.r.f34459a;
            iVar.Q(null);
            return rVar;
        } catch (Throwable th2) {
            iVar.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
    
        if (f(false, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, kg.e] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v4, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [b5.d0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.room.b1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.room.b1] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(androidx.room.b1 r9, kg.e r10, cg.c r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof b5.b0
            if (r0 == 0) goto L13
            r0 = r11
            b5.b0 r0 = (b5.b0) r0
            int r1 = r0.f2025f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2025f = r1
            goto L18
        L13:
            b5.b0 r0 = new b5.b0
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f2023d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f2025f
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L5d
            if (r2 == r7) goto L54
            if (r2 == r6) goto L4b
            if (r2 == r5) goto L45
            r9 = 4
            if (r2 == r9) goto L45
            if (r2 == r4) goto L38
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Throwable r9 = r0.f2021b
            java.lang.Object r10 = r0.f2020a
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            cf.n5.y(r11)     // Catch: android.database.SQLException -> L43
            goto La7
        L43:
            r11 = move-exception
            goto La2
        L45:
            java.lang.Object r9 = r0.f2020a
            cf.n5.y(r11)
            return r9
        L4b:
            int r9 = r0.f2022c
            cf.n5.y(r11)     // Catch: java.lang.Throwable -> L51
            goto L84
        L51:
            r9 = move-exception
            r10 = r9
            goto L93
        L54:
            java.lang.Object r9 = r0.f2020a
            r10 = r9
            kg.e r10 = (kg.e) r10
            cf.n5.y(r11)
            goto L6f
        L5d:
            cf.n5.y(r11)
            if (r9 != 0) goto L64
            androidx.room.b1 r9 = androidx.room.b1.f1573a
        L64:
            r0.f2020a = r10
            r0.f2025f = r7
            java.lang.Object r9 = r8.e(r9, r0)
            if (r9 != r1) goto L6f
            goto La1
        L6f:
            b5.m r9 = new b5.m     // Catch: java.lang.Throwable -> L51
            r11 = 1
            r9.<init>(r8, r11)     // Catch: java.lang.Throwable -> L51
            r11 = 0
            r0.f2020a = r11     // Catch: java.lang.Throwable -> L51
            r0.f2022c = r7     // Catch: java.lang.Throwable -> L51
            r0.f2025f = r6     // Catch: java.lang.Throwable -> L51
            java.lang.Object r11 = r10.invoke(r9, r0)     // Catch: java.lang.Throwable -> L51
            if (r11 != r1) goto L83
            goto La1
        L83:
            r9 = r7
        L84:
            if (r9 == 0) goto L87
            r3 = r7
        L87:
            r0.f2020a = r11
            r0.f2025f = r5
            java.lang.Object r9 = r8.f(r3, r0)
            if (r9 != r1) goto L92
            goto La1
        L92:
            return r11
        L93:
            throw r10     // Catch: java.lang.Throwable -> L94
        L94:
            r9 = move-exception
            r0.f2020a = r10     // Catch: android.database.SQLException -> L43
            r0.f2021b = r9     // Catch: android.database.SQLException -> L43
            r0.f2025f = r4     // Catch: android.database.SQLException -> L43
            java.lang.Object r10 = r8.f(r3, r0)     // Catch: android.database.SQLException -> L43
            if (r10 != r1) goto La7
        La1:
            return r1
        La2:
            if (r10 == 0) goto La8
            cf.a5.f(r10, r11)
        La7:
            throw r9
        La8:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.d0.g(androidx.room.b1, kg.e, cg.c):java.lang.Object");
    }
}
