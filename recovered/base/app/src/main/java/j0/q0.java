package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t.b f24473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f24474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w.j f24476e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(t.b bVar, float f10, boolean z2, t1 t1Var, w.j jVar, ag.c cVar) {
        super(2, cVar);
        this.f24473b = bVar;
        this.f24474c = f10;
        this.f24475d = z2;
        this.f24476e = jVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new q0(this.f24473b, this.f24474c, this.f24475d, null, this.f24476e, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r8.e(r7, r1) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
    
        if (j0.z1.a(r8, r4, r1, r7.f24476e, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        return r0;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r7.f24472a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            cf.n5.y(r8)
            goto L81
        L19:
            cf.n5.y(r8)
            t.b r8 = r7.f24473b
            l0.a1 r1 = r8.f32331e
            java.lang.Object r1 = r1.getValue()
            m2.e r1 = (m2.e) r1
            float r1 = r1.f28101a
            float r4 = r7.f24474c
            boolean r1 = m2.e.a(r1, r4)
            if (r1 != 0) goto L81
            boolean r1 = r7.f24475d
            if (r1 != 0) goto L42
            m2.e r1 = new m2.e
            r1.<init>(r4)
            r7.f24472a = r3
            java.lang.Object r8 = r8.e(r7, r1)
            if (r8 != r0) goto L81
            goto L80
        L42:
            l0.a1 r1 = r8.f32331e
            java.lang.Object r1 = r1.getValue()
            m2.e r1 = (m2.e) r1
            float r1 = r1.f28101a
            r3 = 0
            boolean r3 = m2.e.a(r1, r3)
            if (r3 == 0) goto L5b
            w.m r1 = new w.m
            long r5 = c1.c.f2936b
            r1.<init>(r5)
            goto L76
        L5b:
            r3 = 0
            boolean r3 = m2.e.a(r1, r3)
            if (r3 == 0) goto L68
            w.h r1 = new w.h
            r1.<init>()
            goto L76
        L68:
            r3 = 0
            boolean r1 = m2.e.a(r1, r3)
            if (r1 == 0) goto L75
            w.d r1 = new w.d
            r1.<init>()
            goto L76
        L75:
            r1 = 0
        L76:
            r7.f24472a = r2
            w.j r2 = r7.f24476e
            java.lang.Object r8 = j0.z1.a(r8, r4, r1, r2, r7)
            if (r8 != r0) goto L81
        L80:
            return r0
        L81:
            vf.r r8 = vf.r.f34459a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
