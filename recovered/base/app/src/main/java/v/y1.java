package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends cg.h implements kg.e {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ af.g1 F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f33879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f33882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(af.g1 g1Var, ag.c cVar) {
        super(2, cVar);
        this.F = g1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        y1 y1Var = new y1(this.F, cVar);
        y1Var.E = obj;
        return y1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y1) create((n1.z) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0099  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a7 A[LOOP:0: B:18:0x0097->B:22:0x00a7, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0087 -> B:17:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.y1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
