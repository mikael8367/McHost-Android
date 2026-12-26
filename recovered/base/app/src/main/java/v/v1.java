package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends cg.h implements kg.e {
    public /* synthetic */ Object C;
    public final /* synthetic */ ug.c0 D;
    public final /* synthetic */ kg.f E;
    public final /* synthetic */ kg.c F;
    public final /* synthetic */ kg.c G;
    public final /* synthetic */ u0 H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f33849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f33850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(ug.c0 c0Var, kg.f fVar, kg.c cVar, kg.c cVar2, u0 u0Var, ag.c cVar3) {
        super(2, cVar3);
        this.D = c0Var;
        this.E = fVar;
        this.F = cVar;
        this.G = cVar2;
        this.H = u0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        v1 v1Var = new v1(this.D, this.E, this.F, this.G, this.H, cVar);
        v1Var.C = obj;
        return v1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v1) create((n1.z) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x016c A[Catch: j -> 0x0176, TryCatch #4 {j -> 0x0176, blocks: (B:57:0x0166, B:59:0x016c, B:61:0x0179), top: B:89:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0179 A[Catch: j -> 0x0176, TRY_LEAVE, TryCatch #4 {j -> 0x0176, blocks: (B:57:0x0166, B:59:0x016c, B:61:0x0179), top: B:89:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        if (r10.k(r13, r13, r19) == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
    
        if (v.x1.a(r6, r19) == r1) goto L68;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.v1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
