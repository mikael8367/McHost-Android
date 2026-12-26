package a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.f f13a = new n0.f(new h[16]);

    /* JADX WARN: Code duplicated, block: B:31:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r13 >= r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        if (r6 != r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(c1.d r13, cg.c r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof a0.e
            if (r0 == 0) goto L13
            r0 = r14
            a0.e r0 = (a0.e) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            a0.e r0 = new a0.e
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f11e
            bg.a r1 = bg.a.f2840a
            int r2 = r0.C
            vf.r r3 = vf.r.f34459a
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            int r13 = r0.f10d
            int r2 = r0.f9c
            java.lang.Object[] r5 = r0.f8b
            c1.d r6 = r0.f7a
            cf.n5.y(r14)
            r14 = r6
            goto L88
        L32:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3a:
            cf.n5.y(r14)
            n0.f r14 = r12.f13a
            int r2 = r14.f28283c
            if (r2 <= 0) goto L8b
            java.lang.Object[] r14 = r14.f28281a
            r5 = 0
            r11 = r14
            r14 = r13
            r13 = r5
            r5 = r11
        L4a:
            r6 = r5[r13]
            a0.h r6 = (a0.h) r6
            r0.f7a = r14
            r0.f8b = r5
            r0.f9c = r2
            r0.f10d = r13
            r0.C = r4
            r6.getClass()
            r1.h r7 = a0.c.f6a
            java.lang.Object r7 = r6.d(r7)
            a0.d r7 = (a0.d) r7
            if (r7 != 0) goto L67
            a0.o r7 = r6.J
        L67:
            q1.r r8 = r6.K
            if (r8 == 0) goto L72
            boolean r9 = r8.i()
            if (r9 == 0) goto L72
            goto L73
        L72:
            r8 = 0
        L73:
            if (r8 != 0) goto L77
        L75:
            r6 = r3
            goto L85
        L77:
            a0.g r9 = new a0.g
            r10 = 0
            r9.<init>(r10, r14, r6)
            java.lang.Object r6 = r7.h0(r8, r9, r0)
            bg.a r7 = bg.a.f2840a
            if (r6 != r7) goto L75
        L85:
            if (r6 != r1) goto L88
            return r1
        L88:
            int r13 = r13 + r4
            if (r13 < r2) goto L4a
        L8b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.f.a(c1.d, cg.c):java.lang.Object");
    }
}
