package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x4 extends cg.i implements kg.e {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ kg.c F;
    public final /* synthetic */ y4 G;
    public final /* synthetic */ String H;
    public final /* synthetic */ kg.a I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.a f31122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y4 f31123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f31124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31127f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(kg.c cVar, y4 y4Var, String str, kg.a aVar, ag.c cVar2) {
        super(2, cVar2);
        this.F = cVar;
        this.G = y4Var;
        this.H = str;
        this.I = aVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        x4 x4Var = new x4(this.F, this.G, this.H, this.I, cVar);
        x4Var.E = obj;
        return x4Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x4) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #3 {all -> 0x002d, all -> 0x011c, blocks: (B:8:0x0024, B:48:0x00f6, B:34:0x0099, B:37:0x00a1, B:39:0x00a9, B:44:0x00d6, B:49:0x00fc, B:56:0x0121, B:60:0x0127, B:55:0x011d, B:64:0x012d, B:33:0x0094, B:14:0x0038, B:22:0x0056, B:52:0x0117), top: B:74:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6 A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #3 {all -> 0x002d, all -> 0x011c, blocks: (B:8:0x0024, B:48:0x00f6, B:34:0x0099, B:37:0x00a1, B:39:0x00a9, B:44:0x00d6, B:49:0x00fc, B:56:0x0121, B:60:0x0127, B:55:0x011d, B:64:0x012d, B:33:0x0094, B:14:0x0038, B:22:0x0056, B:52:0x0117), top: B:74:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f2 -> B:48:0x00f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.x4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
