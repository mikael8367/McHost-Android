package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33719a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f33720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f33721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f33724f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(kotlin.jvm.internal.c0 c0Var, k0 k0Var, ag.c cVar) {
        super(2, cVar);
        this.f33721c = c0Var;
        this.f33724f = k0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33719a) {
            case 0:
                g gVar = new g(this.f33721c, this.f33724f, cVar);
                gVar.f33723e = obj;
                return gVar;
            default:
                g gVar2 = new g(this.f33724f, cVar);
                gVar2.f33723e = obj;
                return gVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f33719a) {
            case 0:
                return ((g) create((j0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((g) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[Catch: CancellationException -> 0x00d0, TryCatch #0 {CancellationException -> 0x00d0, blocks: (B:39:0x00ba, B:41:0x00c0, B:45:0x00d2, B:47:0x00d6), top: B:89:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2 A[Catch: CancellationException -> 0x00d0, TryCatch #0 {CancellationException -> 0x00d0, blocks: (B:39:0x00ba, B:41:0x00c0, B:45:0x00d2, B:47:0x00d6), top: B:89:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6 A[Catch: CancellationException -> 0x00d0, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00d0, blocks: (B:39:0x00ba, B:41:0x00c0, B:45:0x00d2, B:47:0x00d6), top: B:89:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x017a  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00cd -> B:21:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d4 -> B:21:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e1 -> B:21:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00ef -> B:13:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f2 -> B:21:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x017a -> B:85:0x017b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k0 k0Var, ag.c cVar) {
        super(2, cVar);
        this.f33724f = k0Var;
    }
}
