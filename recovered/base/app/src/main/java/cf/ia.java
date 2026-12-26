package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ia extends cg.i implements kg.e {
    public int C;
    public int D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ String G;
    public final /* synthetic */ wa H;
    public final /* synthetic */ kg.e I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f3975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public wa f3976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3980f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(ag.c cVar, wa waVar, String str, kg.e eVar) {
        super(2, cVar);
        this.G = str;
        this.H = waVar;
        this.I = eVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        ia iaVar = new ia(cVar, this.H, this.G, this.I);
        iaVar.F = obj;
        return iaVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ia) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x011a  */
    /* JADX WARN: Code duplicated, block: B:33:0x012a A[Catch: all -> 0x011d, TRY_LEAVE, TryCatch #7 {all -> 0x011d, blocks: (B:26:0x010c, B:31:0x0124, B:33:0x012a, B:41:0x0162, B:42:0x016a, B:45:0x0171, B:50:0x0192, B:51:0x0195, B:49:0x017b), top: B:96:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0162 A[Catch: all -> 0x011d, TRY_ENTER, TryCatch #7 {all -> 0x011d, blocks: (B:26:0x010c, B:31:0x0124, B:33:0x012a, B:41:0x0162, B:42:0x016a, B:45:0x0171, B:50:0x0192, B:51:0x0195, B:49:0x017b), top: B:96:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x016b A[Catch: all -> 0x01e7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01e7, blocks: (B:24:0x00d2, B:43:0x016b, B:53:0x0197), top: B:89:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0171 A[Catch: all -> 0x011d, TRY_ENTER, TryCatch #7 {all -> 0x011d, blocks: (B:26:0x010c, B:31:0x0124, B:33:0x012a, B:41:0x0162, B:42:0x016a, B:45:0x0171, B:50:0x0192, B:51:0x0195, B:49:0x017b), top: B:96:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0177  */
    /* JADX WARN: Code duplicated, block: B:49:0x017b A[Catch: all -> 0x011d, TryCatch #7 {all -> 0x011d, blocks: (B:26:0x010c, B:31:0x0124, B:33:0x012a, B:41:0x0162, B:42:0x016a, B:45:0x0171, B:50:0x0192, B:51:0x0195, B:49:0x017b), top: B:96:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0196  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x020d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x020f  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014f, code lost:
    
        if (ug.e0.l(r8, r17) == r2) goto L79;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x017b, please report this as an issue */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [cf.wa, java.lang.Object, kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r4v3, types: [cf.wa, java.lang.Object, java.lang.Throwable, kotlin.jvm.internal.c0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x014f -> B:38:0x0153). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ia.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
