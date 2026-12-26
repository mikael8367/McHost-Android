package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends cg.h implements kg.e {
    public final /* synthetic */ k C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f33933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f33937f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, ag.c cVar) {
        super(2, cVar);
        this.C = kVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        j jVar = new j(this.C, cVar);
        jVar.f33937f = obj;
        return jVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((rg.k) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:26:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00be -> B:37:0x00bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0097
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            v0.k r1 = r0.C
            long r2 = r1.f33939a
            int r4 = r1.f33941c
            long r5 = r1.f33940b
            bg.a r7 = bg.a.f2840a
            int r8 = r0.f33936e
            r9 = 0
            r12 = 3
            r13 = 2
            r14 = 64
            r16 = 0
            r18 = 1
            r10 = 1
            if (r8 == 0) goto L4c
            if (r8 == r10) goto L3d
            if (r8 == r13) goto L33
            if (r8 != r12) goto L2b
            int r1 = r0.f33934c
            java.lang.Object r5 = r0.f33937f
            rg.k r5 = (rg.k) r5
            cf.n5.y(r24)
            goto Lbf
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L33:
            int r1 = r0.f33934c
            java.lang.Object r8 = r0.f33937f
            rg.k r8 = (rg.k) r8
            cf.n5.y(r24)
            goto L95
        L3d:
            int r1 = r0.f33935d
            int r8 = r0.f33934c
            int[] r11 = r0.f33933b
            java.lang.Object r15 = r0.f33937f
            rg.k r15 = (rg.k) r15
            cf.n5.y(r24)
            int r8 = r8 + r10
            goto L5a
        L4c:
            cf.n5.y(r24)
            java.lang.Object r8 = r0.f33937f
            r15 = r8
            rg.k r15 = (rg.k) r15
            int[] r11 = r1.f33942d
            if (r11 == 0) goto L71
            int r1 = r11.length
            r8 = 0
        L5a:
            if (r8 >= r1) goto L71
            r2 = r11[r8]
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            r0.f33937f = r15
            r0.f33933b = r11
            r0.f33934c = r8
            r0.f33935d = r1
            r0.f33936e = r10
            r15.e(r3, r0)
            return r7
        L71:
            int r1 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r1 == 0) goto L98
            r8 = r15
            r1 = 0
        L77:
            if (r1 >= r14) goto L97
            long r21 = r18 << r1
            long r21 = r5 & r21
            int r11 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r11 == 0) goto L95
            int r4 = r4 + r1
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r4)
            r0.f33937f = r8
            r0.f33933b = r9
            r0.f33934c = r1
            r0.f33936e = r13
            r8.e(r2, r0)
            bg.a r1 = bg.a.f2840a
            return r7
        L95:
            int r1 = r1 + r10
            goto L77
        L97:
            r15 = r8
        L98:
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 == 0) goto Lc2
            r5 = r15
            r15 = 0
        L9e:
            if (r15 >= r14) goto Lc2
            long r20 = r18 << r15
            long r20 = r2 & r20
            int r1 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbe
            int r1 = r15 + 64
            int r1 = r1 + r4
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            r0.f33937f = r5
            r0.f33933b = r9
            r0.f33934c = r15
            r0.f33936e = r12
            r5.e(r2, r0)
            bg.a r1 = bg.a.f2840a
            return r7
        Lbe:
            r1 = r15
        Lbf:
            int r15 = r1 + 1
            goto L9e
        Lc2:
            vf.r r1 = vf.r.f34459a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
