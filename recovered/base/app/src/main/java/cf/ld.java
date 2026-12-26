package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ld extends cg.i implements kg.e {
    public int C;
    public int D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ kotlin.jvm.internal.k G;
    public final /* synthetic */ String H;
    public final /* synthetic */ od I;
    public final /* synthetic */ cg.i J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f4252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public od f4253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4257f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ld(kg.c cVar, String str, od odVar, kg.e eVar, ag.c cVar2) {
        super(2, cVar2);
        this.G = (kotlin.jvm.internal.k) cVar;
        this.H = str;
        this.I = odVar;
        this.J = (cg.i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kg.c, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r4v0, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        ld ldVar = new ld(this.G, this.H, this.I, this.J, cVar);
        ldVar.F = obj;
        return ldVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ld) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0269 A[Catch: all -> 0x027a, TryCatch #17 {all -> 0x027a, blocks: (B:117:0x025e, B:119:0x0269, B:121:0x026d, B:123:0x0271, B:127:0x027c, B:128:0x0284, B:129:0x028c), top: B:155:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:121:0x026d A[Catch: all -> 0x027a, TryCatch #17 {all -> 0x027a, blocks: (B:117:0x025e, B:119:0x0269, B:121:0x026d, B:123:0x0271, B:127:0x027c, B:128:0x0284, B:129:0x028c), top: B:155:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0271 A[Catch: all -> 0x027a, TryCatch #17 {all -> 0x027a, blocks: (B:117:0x025e, B:119:0x0269, B:121:0x026d, B:123:0x0271, B:127:0x027c, B:128:0x0284, B:129:0x028c), top: B:155:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:127:0x027c A[Catch: all -> 0x027a, TryCatch #17 {all -> 0x027a, blocks: (B:117:0x025e, B:119:0x0269, B:121:0x026d, B:123:0x0271, B:127:0x027c, B:128:0x0284, B:129:0x028c), top: B:155:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0284 A[Catch: all -> 0x027a, TryCatch #17 {all -> 0x027a, blocks: (B:117:0x025e, B:119:0x0269, B:121:0x026d, B:123:0x0271, B:127:0x027c, B:128:0x0284, B:129:0x028c), top: B:155:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:129:0x028c A[Catch: all -> 0x027a, ORIG_RETURN, TRY_LEAVE, TryCatch #17 {all -> 0x027a, blocks: (B:117:0x025e, B:119:0x0269, B:121:0x026d, B:123:0x0271, B:127:0x027c, B:128:0x0284, B:129:0x028c), top: B:155:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02a6 A[PHI: r6
      0x02a6: PHI (r6v1 bg.a) = (r6v2 bg.a), (r6v6 bg.a), (r6v30 bg.a), (r6v31 bg.a) binds: [B:131:0x02a4, B:74:0x01e9, B:47:0x0163, B:69:0x01c4] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:142:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x0123 A[Catch: all -> 0x0186, TRY_LEAVE, TryCatch #4 {all -> 0x0186, blocks: (B:34:0x011b, B:36:0x0123, B:44:0x013c), top: B:142:0x011b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x018f  */
    /* JADX WARN: Code duplicated, block: B:63:0x019e  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a8 A[Catch: all -> 0x01ff, TRY_LEAVE, TryCatch #21 {all -> 0x01ff, blocks: (B:64:0x01a2, B:66:0x01a8), top: B:163:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0163, code lost:
    
        if (ug.e0.l(r20, r19) == r6) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kg.c, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, kg.e] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, kg.c] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v5, types: [cf.od, java.lang.Object, java.lang.Throwable, kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [ag.c, ag.h] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0163 -> B:49:0x0167). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ld.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
