package w3;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ic.v f34656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f34657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic.v f34659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34660e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(ic.v vVar, cg.c cVar) {
        super(cVar);
        this.f34659d = vVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34658c = obj;
        this.f34660e |= Integer.MIN_VALUE;
        return this.f34659d.g(this);
    }
}
