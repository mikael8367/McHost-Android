package df;

import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends cg.i implements kg.e {
    public final /* synthetic */ kg.c C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug.i0 f20254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f20255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f20257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20259f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(ServerProcess serverProcess, String str, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f20258e = serverProcess;
        this.f20259f = str;
        this.C = cVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        w1 w1Var = new w1(this.f20258e, this.f20259f, this.C, cVar);
        w1Var.f20257d = obj;
        return w1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        if (r0.await(r13) == r1) goto L16;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f20257d
            ug.c0 r0 = (ug.c0) r0
            bg.a r1 = bg.a.f2840a
            int r2 = r13.f20256c
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L25
            if (r2 == r3) goto L1d
            if (r2 != r4) goto L15
            cf.n5.y(r14)
            goto L6c
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            long r2 = r13.f20255b
            ug.i0 r0 = r13.f20254a
            cf.n5.y(r14)
            goto L5d
        L25:
            cf.n5.y(r14)
            xe.a r14 = xe.a.f35932a
            java.lang.System.currentTimeMillis()
            java.util.concurrent.atomic.AtomicLong r14 = xe.c.f35941a
            long r8 = r14.getAndIncrement()
            ug.d0 r14 = ug.d0.f33522a
            df.v1 r6 = new df.v1
            r11 = 0
            r12 = 1
            com.mcdroid.service.ServerProcess r7 = r13.f20258e
            kg.c r10 = r13.C
            r6.<init>(r7, r8, r10, r11, r12)
            ug.i0 r0 = ug.e0.g(r0, r5, r6, r3)
            wg.h r14 = r7.f18739f0
            df.j0 r2 = new df.j0
            java.lang.String r6 = r13.f20259f
            r2.<init>(r6, r5)
            r13.f20257d = r5
            r13.f20254a = r0
            r13.f20255b = r8
            r13.f20256c = r3
            java.lang.Object r14 = r14.g(r13, r2)
            if (r14 != r1) goto L5c
            goto L6b
        L5c:
            r2 = r8
        L5d:
            r13.f20257d = r5
            r13.f20254a = r5
            r13.f20255b = r2
            r13.f20256c = r4
            java.lang.Object r14 = r0.await(r13)
            if (r14 != r1) goto L6c
        L6b:
            return r1
        L6c:
            vf.r r14 = vf.r.f34459a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: df.w1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
