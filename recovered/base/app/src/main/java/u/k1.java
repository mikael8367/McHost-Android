package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f33111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n1 f33112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f33113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f33114e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(boolean z2, n1 n1Var, float f10, float f11, ag.c cVar) {
        super(2, cVar);
        this.f33111b = z2;
        this.f33112c = n1Var;
        this.f33113d = f10;
        this.f33114e = f11;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new k1(this.f33111b, this.f33112c, this.f33113d, this.f33114e, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (v.i0.d(r4, r5.f33113d, t.c.o(7, null), r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (v.i0.d(r4, r5.f33114e, t.c.o(7, null), r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return r0;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r5.f33110a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            cf.n5.y(r6)
            goto L40
        L19:
            cf.n5.y(r6)
            boolean r6 = r5.f33111b
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableState"
            u.n1 r4 = r5.f33112c
            if (r6 == 0) goto L32
            kotlin.jvm.internal.m.d(r4, r1)
            r5.f33110a = r3
            float r6 = r5.f33113d
            java.lang.Object r6 = v.i0.e(r4, r6, r5)
            if (r6 != r0) goto L40
            goto L3f
        L32:
            kotlin.jvm.internal.m.d(r4, r1)
            r5.f33110a = r2
            float r6 = r5.f33114e
            java.lang.Object r6 = v.i0.e(r4, r6, r5)
            if (r6 != r0) goto L40
        L3f:
            return r0
        L40:
            vf.r r6 = vf.r.f34459a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u.k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
