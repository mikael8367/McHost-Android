package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ h f36065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f36066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f36067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, ag.c cVar) {
        super(3, cVar);
        this.f36067d = e1Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        d1 d1Var = new d1(this.f36067d, (ag.c) obj3);
        d1Var.f36065b = (h) obj;
        d1Var.f36066c = iIntValue;
        return d1Var.invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[PHI: r1
      0x0064: PHI (r1v3 xg.h) = (r1v2 xg.h), (r1v6 xg.h) binds: [B:25:0x0061, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r1.emit(r9, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r1.emit(r9, r8) == r0) goto L32;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r8.f36064a
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L34
            if (r1 == r6) goto L30
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            goto L30
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            xg.h r1 = r8.f36065b
            cf.n5.y(r9)
            goto L74
        L24:
            xg.h r1 = r8.f36065b
            cf.n5.y(r9)
            goto L64
        L2a:
            xg.h r1 = r8.f36065b
            cf.n5.y(r9)
            goto L57
        L30:
            cf.n5.y(r9)
            goto L82
        L34:
            cf.n5.y(r9)
            xg.h r1 = r8.f36065b
            int r9 = r8.f36066c
            if (r9 <= 0) goto L48
            xg.y0 r9 = xg.y0.f36214a
            r8.f36064a = r6
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L82
            goto L81
        L48:
            xg.e1 r9 = r8.f36067d
            long r6 = r9.f36073a
            r8.f36065b = r1
            r8.f36064a = r5
            java.lang.Object r9 = ug.e0.n(r6, r8)
            if (r9 != r0) goto L57
            goto L81
        L57:
            xg.y0 r9 = xg.y0.f36215b
            r8.f36065b = r1
            r8.f36064a = r4
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L64
            goto L81
        L64:
            r8.f36065b = r1
            r8.f36064a = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r9 = ug.e0.n(r3, r8)
            if (r9 != r0) goto L74
            goto L81
        L74:
            xg.y0 r9 = xg.y0.f36216c
            r3 = 0
            r8.f36065b = r3
            r8.f36064a = r2
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L82
        L81:
            return r0
        L82:
            vf.r r9 = vf.r.f34459a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: xg.d1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
