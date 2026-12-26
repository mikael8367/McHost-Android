package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends cg.h implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f21348b = i4;
        this.f21351e = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21348b) {
            case 0:
                j0 j0Var = new j0((kotlin.jvm.internal.n) this.f21351e, cVar);
                j0Var.f21350d = obj;
                return j0Var;
            case 1:
                j0 j0Var2 = new j0((b0.d) this.f21351e, cVar, 1);
                j0Var2.f21350d = obj;
                return j0Var2;
            case 2:
                j0 j0Var3 = new j0((u.d) this.f21351e, cVar, 2);
                j0Var3.f21350d = obj;
                return j0Var3;
            default:
                j0 j0Var4 = new j0((v.q0) this.f21351e, cVar, 3);
                j0Var4.f21350d = obj;
                return j0Var4;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        n1.z zVar = (n1.z) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f21348b) {
            case 0:
                ((j0) create(zVar, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 1:
                return ((j0) create(zVar, cVar)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((j0) create(zVar, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                ((j0) create(zVar, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01ee A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x010f -> B:42:0x0113). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01ec -> B:91:0x01ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:81:0x01c0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j0(kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f21348b = 0;
        this.f21351e = (kotlin.jvm.internal.n) cVar;
    }
}
