package d0;

import bf.a3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0.k1 f19226b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(f0.k1 k1Var, int i4) {
        super(1);
        this.f19225a = i4;
        this.f19226b = k1Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f19225a) {
            case 0:
                return new a3(this.f19226b, 1);
            default:
                long j = ((c1.c) obj).f2940a;
                this.f19226b.m();
                return vf.r.f34459a;
        }
    }
}
