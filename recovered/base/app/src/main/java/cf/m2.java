package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 extends cg.i implements kg.e {
    public final /* synthetic */ kg.h C;
    public final /* synthetic */ j0 D;
    public final /* synthetic */ n6 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f4299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ File f4300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f4301f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(boolean z2, v2 v2Var, File file, h0 h0Var, kg.h hVar, j0 j0Var, n6 n6Var, ag.c cVar) {
        super(2, cVar);
        this.f4298c = z2;
        this.f4299d = v2Var;
        this.f4300e = file;
        this.f4301f = h0Var;
        this.C = hVar;
        this.D = j0Var;
        this.E = n6Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new m2(this.f4298c, this.f4299d, this.f4300e, this.f4301f, this.C, this.D, this.E, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r0 == r6) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r0 == r6) goto L29;
     */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable, java.lang.Object] */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Exception {
        /*
            r16 = this;
            r5 = r16
            bg.a r6 = bg.a.f2840a
            int r0 = r5.f4297b
            cf.j0 r1 = r5.D
            r2 = 4
            r3 = 3
            r4 = 1
            kg.h r7 = r5.C
            r8 = 2
            cf.v2 r9 = r5.f4299d
            if (r0 == 0) goto L3b
            if (r0 == r4) goto L35
            if (r0 == r8) goto L2f
            if (r0 == r3) goto L29
            if (r0 != r2) goto L21
            java.io.File r0 = r5.f4296a
            cf.n5.y(r17)
            goto Laa
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L29:
            java.io.File r0 = r5.f4296a
            cf.n5.y(r17)
            goto L75
        L2f:
            cf.n5.y(r17)
            r0 = r17
            goto L68
        L35:
            cf.n5.y(r17)
            r0 = r17
            goto L4f
        L3b:
            cf.n5.y(r17)
            boolean r0 = r5.f4298c
            java.io.File r10 = r5.f4300e
            if (r0 == 0) goto L52
            r5.f4297b = r4
            cf.h0 r0 = r5.f4301f
            java.lang.Object r0 = cf.v2.a(r9, r10, r0, r7, r5)
            if (r0 != r6) goto L4f
            goto La8
        L4f:
            java.io.File r0 = (java.io.File) r0
            goto L6a
        L52:
            r5.f4297b = r8
            cf.d r0 = cf.v2.f5054h
            java.io.File r0 = new java.io.File
            java.io.File r4 = r10.getParentFile()
            java.lang.String r8 = "cf-server"
            r0.<init>(r4, r8)
            java.lang.Object r0 = r9.g(r10, r7, r0, r5)
            if (r0 != r6) goto L68
            goto La8
        L68:
            java.io.File r0 = (java.io.File) r0
        L6a:
            r5.f4296a = r0
            r5.f4297b = r3
            java.lang.Object r3 = r9.j(r0, r1, r7, r5)
            if (r3 != r6) goto L75
            goto La8
        L75:
            cf.s0 r3 = cf.t0.a(r0)
            java.io.File r4 = new java.io.File
            java.lang.String r7 = ".mchost-client-only.txt"
            r4.<init>(r0, r7)
            java.lang.Object r10 = r3.f4796a
            r14 = 0
            r15 = 62
            java.lang.String r11 = "\n"
            r12 = 0
            r13 = 0
            java.lang.String r3 = wf.m.s0(r10, r11, r12, r13, r14, r15)
            hg.l.H(r4, r3)
            cf.td r3 = cf.td.f4937a
            java.lang.String r4 = r1.f4010b
            cf.q7 r1 = r1.f4011c
            cf.z6 r7 = r9.f5060e
            r5.f4296a = r0
            r5.f4297b = r2
            r2 = r1
            r1 = r0
            r0 = r3
            r3 = r2
            r2 = r4
            r4 = r7
            java.lang.Object r0 = r0.a(r1, r2, r3, r4, r5)
            if (r0 != r6) goto La9
        La8:
            return r6
        La9:
            r0 = r1
        Laa:
            cf.we r1 = new cf.we
            cf.n6 r2 = r5.E
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.m2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
