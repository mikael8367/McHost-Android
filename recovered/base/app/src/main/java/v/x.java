package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends cg.h implements kg.e {
    public final /* synthetic */ kotlin.jvm.internal.c0 C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n1.h f33863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f33867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, ag.c cVar) {
        super(2, cVar);
        this.f33867f = c0Var;
        this.C = c0Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        x xVar = new x(this.f33867f, this.C, cVar);
        xVar.f33866e = obj;
        return xVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((n1.z) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:2: B:16:0x0057->B:20:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[EDGE_INSN: B:71:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x0057->B:20:0x0066], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
