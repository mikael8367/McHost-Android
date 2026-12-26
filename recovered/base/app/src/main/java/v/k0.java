package v;

import cf.pj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends s1.n implements s1.f1, s1.l {
    public kotlin.jvm.internal.n L;
    public boolean M;
    public w.k N;
    public kg.a O;
    public kg.f P;
    public kg.f Q;
    public boolean R;
    public final a S = new a(this, 0);
    public final s1.f0 T = new s1.f0(this, 12);
    public final o1.b U = new o1.b();
    public boolean V;
    public final n1.a0 W;
    public final wg.h X;
    public w.b Y;
    public l0 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public r0 f33750a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public b0 f33751b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final j0 f33752c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final u f33753d0;

    /* JADX WARN: Multi-variable type inference failed */
    public k0(l0 l0Var, kg.c cVar, r0 r0Var, boolean z2, w.k kVar, kg.a aVar, kg.f fVar, kg.f fVar2, boolean z8) {
        this.L = (kotlin.jvm.internal.n) cVar;
        this.M = z2;
        this.N = kVar;
        this.O = aVar;
        this.P = fVar;
        this.Q = fVar2;
        this.R = z8;
        qf.q0 q0Var = new qf.q0(this, (ag.c) null, 11);
        n1.h hVar = n1.x.f28351a;
        n1.a0 a0Var = new n1.a0(q0Var);
        z0(a0Var);
        this.W = a0Var;
        this.X = pj.c(Integer.MAX_VALUE, 6, null);
        this.Z = l0Var;
        this.f33750a0 = r0Var;
        this.f33751b0 = i0.f33742a;
        this.f33752c0 = new j0(this);
        this.f33753d0 = r0Var == r0.f33811a ? a0.f33661b : a0.f33660a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r2.a(r6, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r8.invoke(r9, r10, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A0(v.k0 r8, ug.c0 r9, cg.c r10) {
        /*
            boolean r0 = r10 instanceof v.d
            if (r0 == 0) goto L13
            r0 = r10
            v.d r0 = (v.d) r0
            int r1 = r0.f33688e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33688e = r1
            goto L18
        L13:
            v.d r0 = new v.d
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f33686c
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33688e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            cf.n5.y(r10)
            goto L70
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            ug.c0 r9 = r0.f33685b
            v.k0 r8 = r0.f33684a
            cf.n5.y(r10)
            goto L58
        L3b:
            cf.n5.y(r10)
            w.b r10 = r8.Y
            if (r10 == 0) goto L5a
            w.k r2 = r8.N
            if (r2 == 0) goto L58
            w.a r6 = new w.a
            r6.<init>(r10)
            r0.f33684a = r8
            r0.f33685b = r9
            r0.f33688e = r4
            java.lang.Object r10 = r2.a(r6, r0)
            if (r10 != r1) goto L58
            goto L6f
        L58:
            r8.Y = r5
        L5a:
            kg.f r8 = r8.Q
            long r6 = m2.p.f28126b
            m2.p r10 = new m2.p
            r10.<init>(r6)
            r0.f33684a = r5
            r0.f33685b = r5
            r0.f33688e = r3
            java.lang.Object r8 = r8.invoke(r9, r10, r0)
            if (r8 != r1) goto L70
        L6f:
            return r1
        L70:
            vf.r r8 = vf.r.f34459a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v.k0.A0(v.k0, ug.c0, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r7.invoke(r8, r2, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object B0(v.k0 r7, ug.c0 r8, v.s r9, cg.c r10) {
        /*
            boolean r0 = r10 instanceof v.e
            if (r0 == 0) goto L13
            r0 = r10
            v.e r0 = (v.e) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            v.e r0 = new v.e
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f33699e
            bg.a r1 = bg.a.f2840a
            int r2 = r0.C
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L42
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            cf.n5.y(r10)
            goto Lac
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            w.b r7 = r0.f33698d
            v.s r8 = r0.f33697c
            ug.c0 r9 = r0.f33696b
            v.k0 r2 = r0.f33695a
            cf.n5.y(r10)
            goto L8a
        L42:
            v.s r9 = r0.f33697c
            ug.c0 r8 = r0.f33696b
            v.k0 r7 = r0.f33695a
            cf.n5.y(r10)
            goto L6b
        L4c:
            cf.n5.y(r10)
            w.b r10 = r7.Y
            if (r10 == 0) goto L6b
            w.k r2 = r7.N
            if (r2 == 0) goto L6b
            w.a r6 = new w.a
            r6.<init>(r10)
            r0.f33695a = r7
            r0.f33696b = r8
            r0.f33697c = r9
            r0.C = r5
            java.lang.Object r10 = r2.a(r6, r0)
            if (r10 != r1) goto L6b
            goto Lab
        L6b:
            w.b r10 = new w.b
            r10.<init>()
            w.k r2 = r7.N
            if (r2 == 0) goto L8f
            r0.f33695a = r7
            r0.f33696b = r8
            r0.f33697c = r9
            r0.f33698d = r10
            r0.C = r4
            java.lang.Object r2 = r2.a(r10, r0)
            if (r2 != r1) goto L85
            goto Lab
        L85:
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r7
            r7 = r10
        L8a:
            r10 = r9
            r9 = r8
            r8 = r10
            r10 = r7
            r7 = r2
        L8f:
            r7.Y = r10
            kg.f r7 = r7.P
            long r9 = r9.f33817b
            c1.c r2 = new c1.c
            r2.<init>(r9)
            r9 = 0
            r0.f33695a = r9
            r0.f33696b = r9
            r0.f33697c = r9
            r0.f33698d = r9
            r0.C = r3
            java.lang.Object r7 = r7.invoke(r8, r2, r0)
            if (r7 != r1) goto Lac
        Lab:
            return r1
        Lac:
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v.k0.B0(v.k0, ug.c0, v.s, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r2.a(r6, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (r7.invoke(r8, r2, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C0(v.k0 r7, ug.c0 r8, v.t r9, cg.c r10) {
        /*
            boolean r0 = r10 instanceof v.f
            if (r0 == 0) goto L13
            r0 = r10
            v.f r0 = (v.f) r0
            int r1 = r0.f33712f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33712f = r1
            goto L18
        L13:
            v.f r0 = new v.f
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f33710d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33712f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            cf.n5.y(r10)
            goto L76
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            v.t r9 = r0.f33709c
            ug.c0 r8 = r0.f33708b
            v.k0 r7 = r0.f33707a
            cf.n5.y(r10)
            goto L5c
        L3d:
            cf.n5.y(r10)
            w.b r10 = r7.Y
            if (r10 == 0) goto L5e
            w.k r2 = r7.N
            if (r2 == 0) goto L5c
            w.c r6 = new w.c
            r6.<init>(r10)
            r0.f33707a = r7
            r0.f33708b = r8
            r0.f33709c = r9
            r0.f33712f = r4
            java.lang.Object r10 = r2.a(r6, r0)
            if (r10 != r1) goto L5c
            goto L75
        L5c:
            r7.Y = r5
        L5e:
            kg.f r7 = r7.Q
            long r9 = r9.f33824b
            m2.p r2 = new m2.p
            r2.<init>(r9)
            r0.f33707a = r5
            r0.f33708b = r5
            r0.f33709c = r5
            r0.f33712f = r3
            java.lang.Object r7 = r7.invoke(r8, r2, r0)
            if (r7 != r1) goto L76
        L75:
            return r1
        L76:
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v.k0.C0(v.k0, ug.c0, v.t, cg.c):java.lang.Object");
    }

    public final void D0() {
        w.b bVar = this.Y;
        if (bVar != null) {
            w.k kVar = this.N;
            if (kVar != null) {
                kVar.b(new w.a(bVar));
            }
            this.Y = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0(l0 l0Var, kg.c cVar, r0 r0Var, boolean z2, w.k kVar, kg.a aVar, kg.f fVar, kg.f fVar2, boolean z8) {
        boolean z10;
        boolean z11 = true;
        if (kotlin.jvm.internal.m.a(this.Z, l0Var)) {
            z10 = false;
        } else {
            this.Z = l0Var;
            z10 = true;
        }
        this.L = (kotlin.jvm.internal.n) cVar;
        if (this.f33750a0 != r0Var) {
            this.f33750a0 = r0Var;
            z10 = true;
        }
        if (this.M != z2) {
            this.M = z2;
            if (!z2) {
                D0();
            }
            z10 = true;
        }
        if (!kotlin.jvm.internal.m.a(this.N, kVar)) {
            D0();
            this.N = kVar;
        }
        this.O = aVar;
        this.P = fVar;
        this.Q = fVar2;
        if (this.R != z8) {
            this.R = z8;
        } else {
            z11 = z10;
        }
        if (z11) {
            this.W.B0();
        }
    }

    @Override // s1.f1
    public final void F() {
        this.W.F();
    }

    @Override // s1.f1
    public final void X(n1.h hVar, n1.i iVar, long j) {
        this.W.X(hVar, iVar, j);
    }

    @Override // x0.n
    public final void t0() {
        this.V = false;
        D0();
    }
}
