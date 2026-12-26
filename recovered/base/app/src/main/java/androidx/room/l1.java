package androidx.room;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends cg.i implements kg.e {
    public int C;
    public final /* synthetic */ s[] D;
    public final /* synthetic */ m1 E;
    public final /* synthetic */ c1 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s[] f1681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m1 f1682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c1 f1683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1686f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(s[] sVarArr, m1 m1Var, c1 c1Var, ag.c cVar) {
        super(2, cVar);
        this.D = sVarArr;
        this.E = m1Var;
        this.F = c1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new l1(this.D, this.E, this.F, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l1) create((b5.m) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0076 -> B:26:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r10.C
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto Lc
            if (r1 != r2) goto L1c
        Lc:
            int r1 = r10.f1686f
            int r4 = r10.f1685e
            int r5 = r10.f1684d
            androidx.room.c1 r6 = r10.f1683c
            androidx.room.m1 r7 = r10.f1682b
            androidx.room.s[] r8 = r10.f1681a
            cf.n5.y(r11)
            goto L58
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L24:
            cf.n5.y(r11)
            androidx.room.s[] r11 = r10.D
            int r1 = r11.length
            r4 = 0
            androidx.room.m1 r5 = r10.E
            androidx.room.c1 r6 = r10.F
            r8 = r11
            r11 = r4
            r7 = r5
        L32:
            if (r4 >= r1) goto L79
            r5 = r8[r4]
            int r9 = r11 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L76
            if (r5 == r3) goto L61
            if (r5 != r2) goto L5a
            r10.f1681a = r8
            r10.f1682b = r7
            r10.f1683c = r6
            r10.f1684d = r9
            r10.f1685e = r4
            r10.f1686f = r1
            r10.C = r2
            java.lang.Object r11 = androidx.room.m1.d(r7, r6, r11, r10)
            if (r11 != r0) goto L57
            goto L75
        L57:
            r5 = r9
        L58:
            r11 = r5
            goto L77
        L5a:
            bb.m r11 = new bb.m
            r0 = 0
            r11.<init>(r0)
            throw r11
        L61:
            r10.f1681a = r8
            r10.f1682b = r7
            r10.f1683c = r6
            r10.f1684d = r9
            r10.f1685e = r4
            r10.f1686f = r1
            r10.C = r3
            java.lang.Object r11 = androidx.room.m1.c(r7, r6, r11, r10)
            if (r11 != r0) goto L57
        L75:
            return r0
        L76:
            r11 = r9
        L77:
            int r4 = r4 + r3
            goto L32
        L79:
            vf.r r11 = vf.r.f34459a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.l1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
