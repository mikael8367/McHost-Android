package v;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i1 f33786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r0 f33787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u.e1 f33788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f33790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m1.d f33791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0.a1 f33792g = l0.p.M(Boolean.FALSE, l0.o0.f26392e);

    public o1(i1 i1Var, r0 r0Var, u.e1 e1Var, boolean z2, n nVar, m1.d dVar) {
        this.f33786a = i1Var;
        this.f33787b = r0Var;
        this.f33788c = e1Var;
        this.f33789d = z2;
        this.f33790e = nVar;
        this.f33791f = dVar;
    }

    public final long a(y0 y0Var, long j, int i4) {
        d0.n1 n1Var = new d0.n1(this, i4, 3, y0Var);
        u.e1 e1Var = this.f33788c;
        if (i4 == 4) {
            return ((c1.c) n1Var.invoke(new c1.c(j))).f2940a;
        }
        return (e1Var == null || !(this.f33786a.c() || this.f33786a.b())) ? ((c1.c) n1Var.invoke(new c1.c(j))).f2940a : e1Var.b(j, i4, n1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, cg.c cVar) {
        j1 j1Var;
        kotlin.jvm.internal.b0 b0Var;
        if (cVar instanceof j1) {
            j1Var = (j1) cVar;
            int i4 = j1Var.f33747d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                j1Var.f33747d = i4 - Integer.MIN_VALUE;
            } else {
                j1Var = new j1(this, cVar);
            }
        } else {
            j1Var = new j1(this, cVar);
        }
        Object obj = j1Var.f33745b;
        bg.a aVar = bg.a.f2840a;
        int i10 = j1Var.f33747d;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.b0 b0Var2 = new kotlin.jvm.internal.b0();
            b0Var2.f26124a = j;
            i1 i1Var = this.f33786a;
            l1 l1Var = new l1(this, b0Var2, j, null);
            j1Var.f33744a = b0Var2;
            j1Var.f33747d = 1;
            if (i1Var.e(u.x0.f33182a, l1Var, j1Var) == aVar) {
                return aVar;
            }
            b0Var = b0Var2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b0Var = j1Var.f33744a;
            n5.y(obj);
        }
        return new m2.p(b0Var.f26124a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r2.d(r7, r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (r9.invoke(r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r7, cg.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof v.m1
            if (r0 == 0) goto L13
            r0 = r9
            v.m1 r0 = (v.m1) r0
            int r1 = r0.f33774d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33774d = r1
            goto L18
        L13:
            v.m1 r0 = new v.m1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f33772b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33774d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L2f
            if (r2 != r3) goto L27
            goto L2f
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            v.o1 r7 = r0.f33771a
            cf.n5.y(r9)
            goto L86
        L35:
            cf.n5.y(r9)
            l0.a1 r9 = r6.f33792g
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r9.setValue(r2)
            v.r0 r9 = r6.f33787b
            v.r0 r2 = v.r0.f33812b
            r5 = 0
            if (r9 != r2) goto L4b
            long r7 = m2.p.a(r7, r5, r5, r4)
            goto L4f
        L4b:
            long r7 = m2.p.a(r7, r5, r5, r3)
        L4f:
            v.n1 r9 = new v.n1
            r2 = 0
            r9.<init>(r6, r2)
            u.e1 r2 = r6.f33788c
            if (r2 == 0) goto L76
            v.i1 r5 = r6.f33786a
            boolean r5 = r5.c()
            if (r5 != 0) goto L69
            v.i1 r5 = r6.f33786a
            boolean r5 = r5.b()
            if (r5 == 0) goto L76
        L69:
            r0.f33771a = r6
            r0.f33774d = r4
            java.lang.Object r7 = r2.d(r7, r9, r0)
            if (r7 != r1) goto L74
            goto L85
        L74:
            r7 = r6
            goto L86
        L76:
            m2.p r2 = new m2.p
            r2.<init>(r7)
            r0.f33771a = r6
            r0.f33774d = r3
            java.lang.Object r7 = r9.invoke(r2, r0)
            if (r7 != r1) goto L74
        L85:
            return r1
        L86:
            l0.a1 r7 = r7.f33792g
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.setValue(r8)
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v.o1.c(long, cg.c):java.lang.Object");
    }

    public final long d(float f10) {
        if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return this.f33787b == r0.f33812b ? d9.a.a(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10);
        }
        int i4 = c1.c.f2939e;
        return c1.c.f2936b;
    }
}
