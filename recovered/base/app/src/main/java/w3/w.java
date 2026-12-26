package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.a0 f34685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f34687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, cg.c cVar) {
        super(cVar);
        this.f34687c = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34686b = obj;
        this.f34688d |= Integer.MIN_VALUE;
        return this.f34687c.j(null, false, this);
    }
}
