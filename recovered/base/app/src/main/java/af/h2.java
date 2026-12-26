package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h2 extends cg.i implements kg.e {
    public final /* synthetic */ jf.i C;
    public final /* synthetic */ t.b D;
    public final /* synthetic */ t.b E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(o3 o3Var, double d10, double d11, jf.i iVar, t.b bVar, t.b bVar2, ag.c cVar) {
        super(2, cVar);
        this.f596d = o3Var;
        this.f597e = d10;
        this.f598f = d11;
        this.C = iVar;
        this.D = bVar;
        this.E = bVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new h2(this.f596d, this.f597e, this.f598f, this.C, this.D, this.E, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
    
        if (ug.e0.m(r8, r14) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a7, code lost:
    
        if (r2.e(r14, r15) == r0) goto L27;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r14.f595c
            t.b r2 = r14.E
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L27
            if (r1 == r5) goto L1e
            if (r1 == r4) goto L11
            if (r1 != r3) goto L16
        L11:
            cf.n5.y(r15)
            goto Laa
        L16:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1e:
            float r1 = r14.f594b
            float r3 = r14.f593a
            cf.n5.y(r15)
            goto L98
        L27:
            cf.n5.y(r15)
            af.o3 r15 = r14.f596d
            double r6 = r15.f733c
            double r8 = r14.f597e
            double r6 = r6 - r8
            float r10 = (float) r6
            double r6 = r15.f735e
            double r8 = r14.f598f
            double r6 = r6 - r8
            float r12 = (float) r6
            jf.i r15 = r14.C
            jf.d r15 = r15.f25034a
            jf.d r1 = jf.d.f25020c
            t.b r6 = r14.D
            if (r15 == r1) goto L84
            java.lang.Object r15 = r6.d()
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            float r15 = r10 - r15
            float r15 = java.lang.Math.abs(r15)
            r1 = 1124073472(0x43000000, float:128.0)
            int r15 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r15 > 0) goto L84
            java.lang.Object r15 = r2.d()
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            float r15 = r12 - r15
            float r15 = java.lang.Math.abs(r15)
            int r15 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r15 <= 0) goto L6d
            goto L84
        L6d:
            af.g2 r8 = new af.g2
            t.b r11 = r14.E
            r13 = 0
            t.b r9 = r14.D
            r8.<init>(r9, r10, r11, r12, r13)
            r14.f593a = r10
            r14.f594b = r12
            r14.f595c = r3
            java.lang.Object r15 = ug.e0.m(r8, r14)
            if (r15 != r0) goto Laa
            goto La9
        L84:
            java.lang.Float r15 = new java.lang.Float
            r15.<init>(r10)
            r14.f593a = r10
            r14.f594b = r12
            r14.f595c = r5
            java.lang.Object r15 = r6.e(r14, r15)
            if (r15 != r0) goto L96
            goto La9
        L96:
            r3 = r10
            r1 = r12
        L98:
            java.lang.Float r15 = new java.lang.Float
            r15.<init>(r1)
            r14.f593a = r3
            r14.f594b = r1
            r14.f595c = r4
            java.lang.Object r15 = r2.e(r14, r15)
            if (r15 != r0) goto Laa
        La9:
            return r0
        Laa:
            vf.r r15 = vf.r.f34459a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: af.h2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
