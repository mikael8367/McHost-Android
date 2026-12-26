package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends cg.h implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33667b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ug.c0 f33670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f33671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ug.c0 c0Var, kg.c cVar, kotlin.jvm.internal.c0 c0Var2, u0 u0Var, ag.c cVar2) {
        super(2, cVar2);
        this.f33670e = c0Var;
        this.f33671f = cVar;
        this.C = c0Var2;
        this.D = u0Var;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33667b) {
            case 0:
                b bVar = new b((ug.c0) this.D, (k0) this.C, cVar);
                bVar.f33669d = obj;
                return bVar;
            case 1:
                b bVar2 = new b(this.f33670e, (kg.f) this.f33671f, (kg.c) this.C, (u0) this.D, cVar);
                bVar2.f33669d = obj;
                return bVar2;
            default:
                b bVar3 = new b(this.f33670e, (kg.c) this.f33671f, (kotlin.jvm.internal.c0) this.C, (u0) this.D, cVar);
                bVar3.f33669d = obj;
                return bVar3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        n1.z zVar = (n1.z) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33667b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((b) create(zVar, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0298  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x015c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0178  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [kg.c, kotlin.jvm.internal.n] */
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
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ag.c, ag.h, ug.d0] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, ug.c0] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r9v5, types: [cg.i, kg.f] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x026f -> B:101:0x0245). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0298 -> B:61:0x0156). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01ba -> B:136:0x01bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(ug.c0 c0Var, kg.f fVar, kg.c cVar, u0 u0Var, ag.c cVar2) {
        super(2, cVar2);
        this.f33670e = c0Var;
        this.f33671f = (cg.i) fVar;
        this.C = (kotlin.jvm.internal.n) cVar;
        this.D = u0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ug.c0 c0Var, k0 k0Var, ag.c cVar) {
        super(2, cVar);
        this.D = c0Var;
        this.C = k0Var;
    }
}
