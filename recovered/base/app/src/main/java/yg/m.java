package yg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wg.h f36640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36641b;

    public m(wg.h hVar, int i4) {
        this.f36640a = hVar;
        this.f36641b = i4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (ug.e0.S(r0) == r1) goto L21;
     */
    @Override // xg.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, ag.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof yg.l
            if (r0 == 0) goto L13
            r0 = r7
            yg.l r0 = (yg.l) r0
            int r1 = r0.f36639c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36639c = r1
            goto L18
        L13:
            yg.l r0 = new yg.l
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f36637a
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f36639c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r7)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            cf.n5.y(r7)
            goto L4b
        L36:
            cf.n5.y(r7)
            wf.w r7 = new wf.w
            int r2 = r5.f36641b
            r7.<init>(r2, r6)
            r0.f36639c = r4
            wg.h r6 = r5.f36640a
            java.lang.Object r6 = r6.g(r0, r7)
            if (r6 != r1) goto L4b
            goto L53
        L4b:
            r0.f36639c = r3
            java.lang.Object r6 = ug.e0.S(r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            vf.r r6 = vf.r.f34459a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yg.m.emit(java.lang.Object, ag.c):java.lang.Object");
    }
}
