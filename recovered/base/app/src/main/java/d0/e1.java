package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends cg.h implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19015b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f19017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19019f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e1(ag.h hVar, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f19018e = hVar;
        this.f19019f = (cg.h) eVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [cg.h, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19015b) {
            case 0:
                e1 e1Var = new e1((h1) this.f19019f, cVar);
                e1Var.f19017d = obj;
                return e1Var;
            default:
                e1 e1Var2 = new e1((ag.h) this.f19018e, (cg.h) this.f19019f, cVar);
                e1Var2.f19017d = obj;
                return e1Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        n1.z zVar = (n1.z) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19015b) {
            case 0:
                break;
        }
        return ((e1) create(zVar, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, n1.z] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, n1.z] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19, types: [cg.h, kg.e] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0060 -> B:14:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0075 -> B:14:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00d0 -> B:55:0x00d3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:69:0x00f6
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, ag.c cVar) {
        super(2, cVar);
        this.f19019f = h1Var;
    }
}
