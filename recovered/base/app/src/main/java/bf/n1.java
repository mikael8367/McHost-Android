package bf;

import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends cg.i implements kg.e {
    public final /* synthetic */ String C;
    public final /* synthetic */ r0 D;
    public final /* synthetic */ long E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerService f2595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe.g f2596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c2 f2597f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(ServerService serverService, xe.g gVar, c2 c2Var, String str, r0 r0Var, long j, ag.c cVar) {
        super(2, cVar);
        this.f2595d = serverService;
        this.f2596e = gVar;
        this.f2597f = c2Var;
        this.C = str;
        this.D = r0Var;
        this.E = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        n1 n1Var = new n1(this.f2595d, this.f2596e, this.f2597f, this.C, this.D, this.E, cVar);
        n1Var.f2594c = obj;
        return n1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078 A[Catch: all -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:37:0x0078, B:11:0x0021), top: B:46:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088 A[PHI: r2
      0x0088: PHI (r2v1 int) = (r2v2 int), (r2v7 int), (r2v7 int), (r2v12 int) binds: [B:40:0x0085, B:36:0x0076, B:38:0x0082, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
    
        if (ug.e0.n(500, r9) == r1) goto L43;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0094 -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws bf.b1 {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f2594c
            ug.c0 r0 = (ug.c0) r0
            bg.a r1 = bg.a.f2840a
            int r2 = r9.f2593b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L27
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L17
            int r2 = r9.f2592a
            cf.n5.y(r10)
        L15:
            r10 = r2
            goto L2b
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1f:
            int r2 = r9.f2592a
            cf.n5.y(r10)     // Catch: java.lang.Throwable -> L25
            goto L88
        L25:
            r10 = move-exception
            goto L85
        L27:
            cf.n5.y(r10)
            r10 = 0
        L2b:
            bf.r0 r2 = r9.D
            long r5 = r9.E
            bf.c2 r7 = r9.f2597f
            java.lang.String r8 = r9.C
            bf.c2.h(r7, r8, r2, r5)
            com.mcdroid.service.ServerService r2 = r9.f2595d
            com.mcdroid.service.ServerProcess r2 = r2.f18785f
            r5 = 0
            if (r2 == 0) goto L44
            xe.g r6 = r2.f18728a
            if (r6 == 0) goto L44
            java.lang.String r6 = r6.f35954a
            goto L45
        L44:
            r6 = r5
        L45:
            xe.g r8 = r9.f2596e
            java.lang.String r8 = r8.f35954a
            boolean r6 = kotlin.jvm.internal.m.a(r6, r8)
            if (r6 == 0) goto L5f
            xg.s0 r6 = r2.W
            xg.f1 r6 = r6.f36175a
            java.lang.Object r6 = r6.getValue()
            xe.i r8 = xe.i.f35982c
            if (r6 == r8) goto L5c
            goto L5f
        L5c:
            vf.r r10 = vf.r.f34459a
            return r10
        L5f:
            if (r2 == 0) goto L6e
            xg.s0 r2 = r2.W
            if (r2 == 0) goto L6e
            xg.f1 r2 = r2.f36175a
            java.lang.Object r2 = r2.getValue()
            r5 = r2
            xe.i r5 = (xe.i) r5
        L6e:
            xe.i r2 = xe.i.f35983d
            if (r5 == r2) goto L97
            int r2 = r10 + 1
            int r10 = r10 % 10
            if (r10 != 0) goto L88
            r9.f2594c = r0     // Catch: java.lang.Throwable -> L25
            r9.f2592a = r2     // Catch: java.lang.Throwable -> L25
            r9.f2593b = r4     // Catch: java.lang.Throwable -> L25
            java.lang.Object r10 = r7.m(r9)     // Catch: java.lang.Throwable -> L25
            if (r10 != r1) goto L88
            goto L96
        L85:
            cf.n5.i(r10)
        L88:
            r9.f2594c = r0
            r9.f2592a = r2
            r9.f2593b = r3
            r5 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = ug.e0.n(r5, r9)
            if (r10 != r1) goto L15
        L96:
            return r1
        L97:
            bf.b1 r10 = new bf.b1
            java.lang.String r0 = "SERVER_START_FAILED"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.n1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
