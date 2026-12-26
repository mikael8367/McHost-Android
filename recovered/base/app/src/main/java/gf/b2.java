package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(boolean z2, l2 l2Var, String str, String str2, ag.c cVar) {
        super(1, cVar);
        this.f22325b = z2;
        this.f22326c = l2Var;
        this.f22327d = str;
        this.f22328e = str2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new b2(this.f22325b, this.f22326c, this.f22327d, this.f22328e, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((b2) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (r13 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r13 == r0) goto L19;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws qf.t5 {
        /*
            r12 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r12.f22324a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            cf.n5.y(r13)
            goto L59
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            cf.n5.y(r13)
            goto L41
        L1c:
            cf.n5.y(r13)
            boolean r13 = r12.f22325b
            r8 = 0
            r10 = 30000(0x7530, double:1.4822E-319)
            java.lang.String r7 = r12.f22328e
            java.lang.String r6 = r12.f22327d
            gf.l2 r1 = r12.f22326c
            if (r13 == 0) goto L44
            qf.r0 r5 = r1.f22574g
            r12.f22324a = r3
            r5.getClass()
            af.l3 r4 = new af.l3
            r9 = 8
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r13 = r5.d(r10, r4, r12)
            if (r13 != r0) goto L41
            goto L58
        L41:
            qf.j0 r13 = (qf.j0) r13
            return r13
        L44:
            qf.r0 r5 = r1.f22574g
            r12.f22324a = r2
            r5.getClass()
            af.l3 r4 = new af.l3
            r9 = 9
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r13 = r5.d(r10, r4, r12)
            if (r13 != r0) goto L59
        L58:
            return r0
        L59:
            qf.j0 r13 = (qf.j0) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.b2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
