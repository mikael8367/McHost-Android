package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends cg.c {
    public zb.d C;
    public /* synthetic */ Object D;
    public final /* synthetic */ f E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f2046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ag.h f2047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f2048f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, ag.c cVar) {
        super(cVar);
        this.E = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.F(false, null, this);
    }
}
