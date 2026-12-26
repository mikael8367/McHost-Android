package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends cg.h implements kg.e {
    public n1.q C;
    public float D;
    public long E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ d0.c1 H;
    public final /* synthetic */ d0.s I;
    public final /* synthetic */ d0.d1 J;
    public final /* synthetic */ d0.d1 K;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n1.q f33874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f33875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n1.z f33876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f33877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f33878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0.c1 c1Var, d0.s sVar, d0.d1 d1Var, d0.d1 d1Var2, ag.c cVar) {
        super(2, cVar);
        this.H = c1Var;
        this.I = sVar;
        this.J = d1Var;
        this.K = d1Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        y yVar = new y(this.H, this.I, this.J, this.K, cVar);
        yVar.G = obj;
        return yVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((n1.z) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0101  */
    /* JADX WARN: Code duplicated, block: B:34:0x011a A[LOOP:0: B:30:0x00ff->B:34:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x012a A[EDGE_INSN: B:86:0x012a->B:36:0x012a BREAK  A[LOOP:0: B:30:0x00ff->B:34:0x011a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00ad -> B:69:0x01d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0130 -> B:69:0x01d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01aa -> B:62:0x01b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01d4 -> B:69:0x01d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0237 -> B:26:0x00d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
