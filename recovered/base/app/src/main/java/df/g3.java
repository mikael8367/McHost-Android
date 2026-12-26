package df;

import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g3 extends cg.i implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ ug.c0 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f19883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f19884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f19885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f19886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe.g f19887f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(ServerService serverService, xe.g gVar, Long l10, xe.g gVar2, long j, boolean z2, ug.c0 c0Var, ag.c cVar) {
        super(2, cVar);
        this.f19884c = serverService;
        this.f19885d = gVar;
        this.f19886e = l10;
        this.f19887f = gVar2;
        this.C = j;
        this.D = z2;
        this.E = c0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        g3 g3Var = new g3(this.f19884c, this.f19885d, this.f19886e, this.f19887f, this.C, this.D, this.E, cVar);
        g3Var.f19883b = ((Number) obj).longValue();
        return g3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g3) create(Long.valueOf(((Number) obj).longValue()), (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r5 == r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (com.mcdroid.service.ServerService.e(r15, r14, r6, r18) == r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [long] */
    /* JADX WARN: Type inference failed for: r16v3, types: [long] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            r18 = this;
            r1 = r18
            xe.g r0 = r1.f19887f
            java.lang.String r0 = r0.f35954a
            long r2 = r1.f19883b
            bg.a r4 = bg.a.f2840a
            int r5 = r1.f19882a
            boolean r6 = r1.D
            java.lang.String r7 = "OWNER_OVERRIDE"
            long r8 = r1.C
            java.lang.Long r10 = r1.f19886e
            vf.r r11 = vf.r.f34459a
            r12 = 2
            r13 = 1
            xe.g r14 = r1.f19885d
            com.mcdroid.service.ServerService r15 = r1.f19884c
            if (r5 == 0) goto L39
            if (r5 == r13) goto L30
            if (r5 != r12) goto L28
            cf.n5.y(r19)
            r16 = r8
            goto L83
        L28:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L30:
            cf.n5.y(r19)     // Catch: java.lang.Exception -> L36
            r16 = r8
            goto L62
        L36:
            r16 = r8
            goto L5b
        L39:
            cf.n5.y(r19)
            af.x r5 = r15.r()     // Catch: java.lang.Exception -> L36
            r1.f19883b = r2     // Catch: java.lang.Exception -> L36
            r1.f19882a = r13     // Catch: java.lang.Exception -> L36
            bh.e r13 = ug.p0.f33590a     // Catch: java.lang.Exception -> L36
            bh.d r13 = bh.d.f2868b     // Catch: java.lang.Exception -> L36
            af.r r12 = new af.r     // Catch: java.lang.Exception -> L36
            r16 = r8
            r8 = 0
            r12.<init>(r5, r14, r8)     // Catch: java.lang.Exception -> L5b
            java.lang.Object r5 = ug.e0.P(r13, r12, r1)     // Catch: java.lang.Exception -> L5b
            if (r5 != r4) goto L57
            goto L58
        L57:
            r5 = r11
        L58:
            if (r5 != r4) goto L62
            goto L82
        L5b:
            java.util.List r5 = com.mcdroid.service.ServerService.f18777k0
            java.lang.String r5 = "[McHost] Live Map could not be prepared; server startup continues."
            r15.l(r5)
        L62:
            if (r10 == 0) goto L77
            bf.c2 r5 = r15.t()
            long r8 = r5.d(r0)
            int r5 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r5 != 0) goto L71
            goto L77
        L71:
            bf.b1 r0 = new bf.b1
            r0.<init>(r7)
            throw r0
        L77:
            r1.f19883b = r2
            r5 = 2
            r1.f19882a = r5
            java.lang.Object r5 = com.mcdroid.service.ServerService.e(r15, r14, r6, r1)
            if (r5 != r4) goto L83
        L82:
            return r4
        L83:
            if (r10 == 0) goto Lab
            bf.c2 r4 = r15.t()
            long r4 = r4.d(r0)
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 != 0) goto L92
            goto Lab
        L92:
            df.l4 r0 = r15.w()
            r0.T()
            df.l4 r0 = r15.w()     // Catch: java.lang.Throwable -> La1
            r0.R()     // Catch: java.lang.Throwable -> La1
            goto La5
        La1:
            r0 = move-exception
            cf.n5.i(r0)
        La5:
            bf.b1 r0 = new bf.b1
            r0.<init>(r7)
            throw r0
        Lab:
            java.util.List r0 = com.mcdroid.service.ServerService.f18777k0
            r15.C(r14, r6, r2)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: df.g3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
