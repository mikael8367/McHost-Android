package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q.q f26273b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2(q.q qVar, int i4) {
        super(1);
        this.f26272a = i4;
        this.f26273b = qVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f26272a) {
            case 0:
                if (obj instanceof v0.a0) {
                    ((v0.a0) obj).g(4);
                }
                this.f26273b.a(obj);
                return vf.r.f34459a;
            default:
                return obj == this.f26273b ? "(this)" : String.valueOf(obj);
        }
    }
}
