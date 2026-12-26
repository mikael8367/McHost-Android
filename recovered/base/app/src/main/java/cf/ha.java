package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ha extends cg.i implements kg.e {
    public kg.e C;
    public int D;
    public final /* synthetic */ wa E;
    public final /* synthetic */ String F;
    public final /* synthetic */ cg.i G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public wa f3878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3879f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ha(ag.c cVar, wa waVar, String str, kg.e eVar) {
        super(2, cVar);
        this.E = waVar;
        this.F = str;
        this.G = (cg.i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new ha(cVar, this.E, this.F, this.G);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ha) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:41|16|(1:32)(1:19)) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        r6 = 0;
        r10 = r7;
        r7 = r13;
        r13 = r0;
        r0 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b0 -> B:34:0x00b1). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            bg.a r1 = bg.a.f2840a
            int r0 = r12.D
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L3f
            if (r0 == r4) goto L25
            if (r0 != r3) goto L1d
            int r0 = r12.f3875b
            int r5 = r12.f3874a
            kg.e r6 = r12.C
            java.lang.String r7 = r12.f3879f
            cf.wa r8 = r12.f3878e
            cf.n5.y(r13)
            r9 = r6
            goto Lb1
        L1d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L25:
            int r5 = r12.f3877d
            int r6 = r12.f3876c
            int r7 = r12.f3875b
            int r8 = r12.f3874a
            kg.e r9 = r12.C
            java.lang.String r10 = r12.f3879f
            cf.wa r11 = r12.f3878e
            cf.n5.y(r13)     // Catch: java.io.IOException -> L37
            return r13
        L37:
            r0 = move-exception
            r13 = r0
            r0 = r7
            r7 = r6
            r6 = r5
            r5 = r8
            r8 = r11
            goto L81
        L3f:
            cf.n5.y(r13)
            cf.wa r13 = r12.E
            java.lang.String r0 = r12.F
            cg.i r5 = r12.G
            r8 = r13
            r7 = r0
            r13 = r2
            r9 = r5
            r5 = r3
        L4d:
            if (r13 >= r5) goto Lbc
            r12.f3878e = r8     // Catch: java.io.IOException -> L7f
            r12.f3879f = r7     // Catch: java.io.IOException -> L7f
            r0 = r9
            kg.e r0 = (kg.e) r0     // Catch: java.io.IOException -> L7f
            r12.C = r0     // Catch: java.io.IOException -> L7f
            r12.f3874a = r5     // Catch: java.io.IOException -> L7f
            r12.f3875b = r13     // Catch: java.io.IOException -> L7f
            r12.f3876c = r13     // Catch: java.io.IOException -> L7f
            r12.f3877d = r2     // Catch: java.io.IOException -> L7f
            r12.D = r4     // Catch: java.io.IOException -> L7f
            r8.getClass()     // Catch: java.io.IOException -> L7f
            bh.e r0 = ug.p0.f33590a     // Catch: java.io.IOException -> L7f
            bh.d r0 = bh.d.f2868b     // Catch: java.io.IOException -> L7f
            a0.j r6 = new a0.j     // Catch: java.io.IOException -> L7f
            r11 = 8
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.io.IOException -> L7f
            java.lang.Object r13 = ug.e0.P(r0, r6, r12)     // Catch: java.io.IOException -> L7f
            if (r13 != r1) goto L78
            goto Laf
        L78:
            return r13
        L79:
            r6 = r2
            r10 = r7
            r7 = r13
            r13 = r0
            r0 = r7
            goto L81
        L7f:
            r0 = move-exception
            goto L79
        L81:
            ag.h r11 = r12.getContext()
            ug.e0.o(r11)
            boolean r11 = r13 instanceof java.net.SocketTimeoutException
            if (r11 != 0) goto L92
            boolean r11 = r13 instanceof java.net.SocketException
            if (r11 == 0) goto L91
            goto L92
        L91:
            throw r13
        L92:
            if (r7 == r4) goto Lb4
            r12.f3878e = r8
            r12.f3879f = r10
            r13 = r9
            kg.e r13 = (kg.e) r13
            r12.C = r13
            r12.f3874a = r5
            r12.f3875b = r0
            r12.f3876c = r7
            r12.f3877d = r6
            r12.D = r3
            r6 = 400(0x190, double:1.976E-321)
            java.lang.Object r13 = ug.e0.n(r6, r12)
            if (r13 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            r7 = r10
        Lb1:
            int r13 = r0 + 1
            goto L4d
        Lb4:
            cf.be r0 = new cf.be
            java.lang.String r1 = "Modrinth connection interrupted. Please retry."
            r0.<init>(r1, r13)
            throw r0
        Lbc:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unreachable network retry state"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ha.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
