package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f2484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(l0 l0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f2481a = i4;
        this.f2484d = l0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2481a) {
            case 0:
                i0 i0Var = new i0(this.f2484d, cVar, 0);
                i0Var.f2483c = obj;
                return i0Var;
            default:
                i0 i0Var2 = new i0(this.f2484d, cVar, 1);
                i0Var2.f2483c = obj;
                return i0Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2481a) {
            case 0:
                return ((i0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                ((i0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0041 -> B:16:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            int r0 = r7.f2481a
            switch(r0) {
                case 0: goto L44;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r7.f2483c
            ug.c0 r0 = (ug.c0) r0
            bg.a r1 = bg.a.f2840a
            int r2 = r7.f2482b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L24
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L16
            goto L24
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            cf.n5.y(r8)     // Catch: java.lang.Throwable -> L22
            goto L37
        L22:
            r8 = move-exception
            goto L34
        L24:
            cf.n5.y(r8)
        L27:
            bf.l0 r8 = r7.f2484d
            r7.f2483c = r0     // Catch: java.lang.Throwable -> L22
            r7.f2482b = r4     // Catch: java.lang.Throwable -> L22
            java.lang.Object r8 = r8.b(r7)     // Catch: java.lang.Throwable -> L22
            if (r8 != r1) goto L37
            goto L43
        L34:
            cf.n5.i(r8)
        L37:
            r7.f2483c = r0
            r7.f2482b = r3
            r5 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r8 = ug.e0.n(r5, r7)
            if (r8 != r1) goto L27
        L43:
            return r1
        L44:
            java.lang.Object r0 = r7.f2483c
            ug.c0 r0 = (ug.c0) r0
            bg.a r0 = bg.a.f2840a
            int r1 = r7.f2482b
            r2 = 1
            if (r1 == 0) goto L5f
            if (r1 != r2) goto L57
            cf.n5.y(r8)     // Catch: java.lang.Throwable -> L55
            goto L73
        L55:
            r8 = move-exception
            goto L70
        L57:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L5f:
            cf.n5.y(r8)
            bf.l0 r8 = r7.f2484d
            r1 = 0
            r7.f2483c = r1     // Catch: java.lang.Throwable -> L55
            r7.f2482b = r2     // Catch: java.lang.Throwable -> L55
            java.lang.Object r8 = r8.b(r7)     // Catch: java.lang.Throwable -> L55
            if (r8 != r0) goto L73
            goto L75
        L70:
            cf.n5.i(r8)
        L73:
            vf.r r0 = vf.r.f34459a
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
