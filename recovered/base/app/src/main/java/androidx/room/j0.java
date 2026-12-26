package androidx.room;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends cg.i implements kg.e {
    public final /* synthetic */ String[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String[] f1648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f1653f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(boolean z2, String[] strArr, ag.c cVar) {
        super(2, cVar);
        this.f1653f = z2;
        this.C = strArr;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        j0 j0Var = new j0(this.f1653f, this.C, cVar);
        j0Var.f1652e = obj;
        return j0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((b5.m) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (v6.a.f(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (v6.a.f(r6, r10, r9) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r9.f1651d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            int r1 = r9.f1650c
            int r4 = r9.f1649b
            java.lang.String[] r5 = r9.f1648a
            java.lang.Object r6 = r9.f1652e
            b5.m r6 = (b5.m) r6
            cf.n5.y(r10)
            goto L68
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            java.lang.Object r1 = r9.f1652e
            b5.m r1 = (b5.m) r1
            cf.n5.y(r10)
            goto L43
        L2a:
            cf.n5.y(r10)
            java.lang.Object r10 = r9.f1652e
            r1 = r10
            b5.m r1 = (b5.m) r1
            boolean r10 = r9.f1653f
            if (r10 == 0) goto L43
            r9.f1652e = r1
            r9.f1651d = r3
            java.lang.String r10 = "PRAGMA defer_foreign_keys = TRUE"
            java.lang.Object r10 = v6.a.f(r1, r10, r9)
            if (r10 != r0) goto L43
            goto L67
        L43:
            java.lang.String[] r10 = r9.C
            int r4 = r10.length
            r5 = 0
            r6 = r1
            r1 = r4
            r4 = r5
            r5 = r10
        L4b:
            if (r4 >= r1) goto L6a
            r10 = r5[r4]
            java.lang.String r7 = "DELETE FROM `"
            r8 = 96
            java.lang.String r10 = a4.a.f(r8, r7, r10)
            r9.f1652e = r6
            r9.f1648a = r5
            r9.f1649b = r4
            r9.f1650c = r1
            r9.f1651d = r2
            java.lang.Object r10 = v6.a.f(r6, r10, r9)
            if (r10 != r0) goto L68
        L67:
            return r0
        L68:
            int r4 = r4 + r3
            goto L4b
        L6a:
            vf.r r10 = vf.r.f34459a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
