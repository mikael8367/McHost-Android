package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y6 extends cg.i implements kg.e {
    public int C;
    public int D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ String G;
    public final /* synthetic */ String H;
    public final /* synthetic */ z6 I;
    public final /* synthetic */ int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f5332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z6 f5334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f5335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(String str, String str2, z6 z6Var, int i4, ag.c cVar) {
        super(2, cVar);
        this.G = str;
        this.H = str2;
        this.I = z6Var;
        this.J = i4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        y6 y6Var = new y6(this.G, this.H, this.I, this.J, cVar);
        y6Var.F = obj;
        return y6Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y6) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x007e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0093  */
    /* JADX WARN: Code duplicated, block: B:25:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0104 A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #8 {all -> 0x015c, blocks: (B:23:0x00ea, B:26:0x0104, B:30:0x0115, B:36:0x0124), top: B:114:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0114  */
    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
    /* JADX WARN: Code duplicated, block: B:53:0x0172 A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:49:0x0164, B:50:0x016f, B:53:0x0172, B:55:0x017c, B:59:0x019d, B:60:0x01a0, B:58:0x0187, B:61:0x01a1, B:63:0x01a5, B:73:0x01d8, B:83:0x0209, B:84:0x020c, B:85:0x020d, B:86:0x0216, B:81:0x0207, B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:101:0x0100, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x017c A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:49:0x0164, B:50:0x016f, B:53:0x0172, B:55:0x017c, B:59:0x019d, B:60:0x01a0, B:58:0x0187, B:61:0x01a1, B:63:0x01a5, B:73:0x01d8, B:83:0x0209, B:84:0x020c, B:85:0x020d, B:86:0x0216, B:81:0x0207, B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:101:0x0100, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:58:0x0187 A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:49:0x0164, B:50:0x016f, B:53:0x0172, B:55:0x017c, B:59:0x019d, B:60:0x01a0, B:58:0x0187, B:61:0x01a1, B:63:0x01a5, B:73:0x01d8, B:83:0x0209, B:84:0x020c, B:85:0x020d, B:86:0x0216, B:81:0x0207, B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:101:0x0100, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a1 A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:49:0x0164, B:50:0x016f, B:53:0x0172, B:55:0x017c, B:59:0x019d, B:60:0x01a0, B:58:0x0187, B:61:0x01a1, B:63:0x01a5, B:73:0x01d8, B:83:0x0209, B:84:0x020c, B:85:0x020d, B:86:0x0216, B:81:0x0207, B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:101:0x0100, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a5 A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #0 {all -> 0x0170, blocks: (B:49:0x0164, B:50:0x016f, B:53:0x0172, B:55:0x017c, B:59:0x019d, B:60:0x01a0, B:58:0x0187, B:61:0x01a1, B:63:0x01a5, B:73:0x01d8, B:83:0x0209, B:84:0x020c, B:85:0x020d, B:86:0x0216, B:81:0x0207, B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:101:0x0100, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf A[Catch: all -> 0x01cb, TryCatch #6 {all -> 0x01cb, blocks: (B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:110:0x01b2, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c6 A[Catch: all -> 0x01cb, LOOP:0: B:110:0x01b2->B:68:0x01c6, LOOP_END, TryCatch #6 {all -> 0x01cb, blocks: (B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:110:0x01b2, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0203 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x020d A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:49:0x0164, B:50:0x016f, B:53:0x0172, B:55:0x017c, B:59:0x019d, B:60:0x01a0, B:58:0x0187, B:61:0x01a1, B:63:0x01a5, B:73:0x01d8, B:83:0x0209, B:84:0x020c, B:85:0x020d, B:86:0x0216, B:81:0x0207, B:64:0x01b2, B:66:0x01bf, B:68:0x01c6, B:71:0x01ce, B:72:0x01d7), top: B:101:0x0100, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0241  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0149, code lost:
    
        if (ug.e0.l(r14, r19) == r6) goto L97;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x0187, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0149 -> B:41:0x014d). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.y6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
