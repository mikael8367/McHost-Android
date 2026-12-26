package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vb extends kotlin.jvm.internal.k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sb f5096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f5097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f5098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(sb sbVar, kg.e eVar, q7 q7Var, int i4) {
        super(2, kotlin.jvm.internal.l.class, "inspectEffective", "select$inspectEffective(Lcom/mcdroid/repository/MrpackOverrideAudit$Plan;Lkotlin/jvm/functions/Function2;Lcom/mcdroid/repository/ModpackLoader;Lcom/mcdroid/repository/MrpackFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f5095a = i4;
        switch (i4) {
            case 1:
                this.f5096b = sbVar;
                this.f5097c = eVar;
                this.f5098d = q7Var;
                super(2, kotlin.jvm.internal.l.class, "inspectEffective", "select$inspectEffective(Lcom/mcdroid/repository/MrpackOverrideAudit$Plan;Lkotlin/jvm/functions/Function2;Lcom/mcdroid/repository/ModpackLoader;Lcom/mcdroid/repository/MrpackFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            case 2:
                this.f5096b = sbVar;
                this.f5097c = eVar;
                this.f5098d = q7Var;
                super(2, kotlin.jvm.internal.l.class, "inspectEffective", "select$inspectEffective(Lcom/mcdroid/repository/MrpackOverrideAudit$Plan;Lkotlin/jvm/functions/Function2;Lcom/mcdroid/repository/ModpackLoader;Lcom/mcdroid/repository/MrpackFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            default:
                this.f5096b = sbVar;
                this.f5097c = eVar;
                this.f5098d = q7Var;
                break;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5095a) {
            case 0:
                kg.e eVar = this.f5097c;
                q7 q7Var = this.f5098d;
                return d.w0(this.f5096b, eVar, q7Var, (jb) obj, (ag.c) obj2);
            case 1:
                kg.e eVar2 = this.f5097c;
                q7 q7Var2 = this.f5098d;
                return d.w0(this.f5096b, eVar2, q7Var2, (jb) obj, (ag.c) obj2);
            default:
                kg.e eVar3 = this.f5097c;
                q7 q7Var3 = this.f5098d;
                return d.w0(this.f5096b, eVar3, q7Var3, (jb) obj, (ag.c) obj2);
        }
    }
}
