package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f36072b;

    public /* synthetic */ e0(kotlin.jvm.internal.c0 c0Var, int i4) {
        this.f36071a = i4;
        this.f36072b = c0Var;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        switch (this.f36071a) {
            case 0:
                this.f36072b.f26126a = obj;
                throw new yg.a(this);
            case 1:
                this.f36072b.f26126a = obj;
                throw new yg.a(this);
            default:
                kotlin.jvm.internal.c0 c0Var = this.f36072b;
                if (c0Var.f26126a != yg.c.f36620b) {
                    throw new IllegalArgumentException("Flow has more than one element");
                }
                c0Var.f26126a = obj;
                return vf.r.f34459a;
        }
    }
}
