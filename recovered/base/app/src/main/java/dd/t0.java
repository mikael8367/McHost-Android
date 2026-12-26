package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f19682f = Math.random();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f19683g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra.e f19684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cc.d f19685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gd.j f19686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f19687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ag.h f19688e;

    public t0(ra.e firebaseApp, cc.d firebaseInstallations, gd.j sessionSettings, l eventGDTLogger, ag.h backgroundDispatcher) {
        kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
        kotlin.jvm.internal.m.f(firebaseInstallations, "firebaseInstallations");
        kotlin.jvm.internal.m.f(sessionSettings, "sessionSettings");
        kotlin.jvm.internal.m.f(eventGDTLogger, "eventGDTLogger");
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        this.f19684a = firebaseApp;
        this.f19685b = firebaseInstallations;
        this.f19686c = sessionSettings;
        this.f19687d = eventGDTLogger;
        this.f19688e = backgroundDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        if (r0.b(r1) == r7) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(dd.t0 r6, cg.c r7) {
        /*
            gd.j r0 = r6.f19686c
            boolean r1 = r7 instanceof dd.s0
            if (r1 == 0) goto L15
            r1 = r7
            dd.s0 r1 = (dd.s0) r1
            int r2 = r1.f19679c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f19679c = r2
            goto L1a
        L15:
            dd.s0 r1 = new dd.s0
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r6 = r1.f19677a
            bg.a r7 = bg.a.f2840a
            int r2 = r1.f19679c
            r3 = 2
            r4 = 1
            java.lang.String r5 = "FirebaseSessions"
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            cf.n5.y(r6)
            goto L7f
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            cf.n5.y(r6)
            goto L48
        L3a:
            cf.n5.y(r6)
            ed.c r6 = ed.c.f20872a
            r1.f19679c = r4
            java.lang.Object r6 = r6.b(r1)
            if (r6 != r7) goto L48
            goto L7e
        L48:
            java.util.Map r6 = (java.util.Map) r6
            java.util.Collection r6 = r6.values()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L5e
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L5e
            goto Lb4
        L5e:
            java.util.Iterator r6 = r6.iterator()
        L62:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lb4
            java.lang.Object r2 = r6.next()
            hb.i r2 = (hb.i) r2
            hb.v r2 = r2.f23279a
            boolean r2 = r2.a()
            if (r2 == 0) goto L62
            r1.f19679c = r3
            java.lang.Object r6 = r0.b(r1)
            if (r6 != r7) goto L7f
        L7e:
            return r7
        L7f:
            gd.n r6 = r0.f22258a
            java.lang.Boolean r6 = r6.a()
            if (r6 == 0) goto L8c
        L87:
            boolean r4 = r6.booleanValue()
            goto L95
        L8c:
            gd.n r6 = r0.f22259b
            java.lang.Boolean r6 = r6.a()
            if (r6 == 0) goto L95
            goto L87
        L95:
            if (r4 != 0) goto L9f
            java.lang.String r6 = "Sessions SDK disabled through settings API. Events will not be sent."
            android.util.Log.d(r5, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L9f:
            double r6 = dd.t0.f19682f
            double r0 = r0.a()
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 > 0) goto Lac
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        Lac:
            java.lang.String r6 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r5, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        Lb4:
            java.lang.String r6 = "Sessions SDK disabled through data collection. Events will not be sent."
            android.util.Log.d(r5, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: dd.t0.a(dd.t0, cg.c):java.lang.Object");
    }
}
