package cf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w9 extends cg.i implements kg.c {
    public final /* synthetic */ String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public wa f5170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f5172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa f5175f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(wa waVar, String str, ag.c cVar) {
        super(1, cVar);
        this.f5175f = waVar;
        this.C = str;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new w9(this.f5175f, this.C, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((w9) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0047->B:24:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r12 == r0) goto L18;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r11.f5174e
            r2 = 0
            java.lang.String r3 = r11.C
            cf.wa r4 = r11.f5175f
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2b
            if (r1 == r6) goto L27
            if (r1 != r5) goto L1f
            int r1 = r11.f5173d
            java.util.Iterator r3 = r11.f5172c
            java.lang.String r4 = r11.f5171b
            cf.wa r7 = r11.f5170a
            cf.n5.y(r12)
            r12 = r4
            r4 = r7
            goto L47
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L27:
            cf.n5.y(r12)
            goto L3d
        L2b:
            cf.n5.y(r12)
            com.mcdroid.data.db.AppDatabase r12 = r4.f5177b
            we.d r12 = r12.c()
            r11.f5174e = r6
            java.lang.Object r12 = r12.o(r3, r11)
            if (r12 != r0) goto L3d
            goto L75
        L3d:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r1 = r3
            r3 = r12
            r12 = r1
            r1 = r2
        L47:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L76
            java.lang.Object r7 = r3.next()
            we.b r7 = (we.b) r7
            com.mcdroid.data.db.AppDatabase r8 = r4.f5177b
            we.d r8 = r8.c()
            java.lang.String r7 = r7.f34972b
            r11.f5170a = r4
            r11.f5171b = r12
            r11.f5172c = r3
            r11.f5173d = r1
            r11.f5174e = r5
            java.lang.Object r8 = r8.f34990b
            com.mcdroid.data.db.AppDatabase_Impl r8 = (com.mcdroid.data.db.AppDatabase_Impl) r8
            af.s2 r9 = new af.s2
            r10 = 3
            r9.<init>(r12, r10, r7)
            java.lang.Object r7 = cf.th.J(r11, r8, r9, r2, r6)
            if (r7 != r0) goto L47
        L75:
            return r0
        L76:
            vf.r r12 = vf.r.f34459a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.w9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
