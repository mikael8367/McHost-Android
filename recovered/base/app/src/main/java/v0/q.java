package v0;

import java.util.Collection;
import java.util.List;
import q1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33961a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33963c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(int i4, Collection collection) {
        super(1);
        this.f33962b = i4;
        this.f33963c = collection;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f33961a) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f33962b, (Collection) this.f33963c));
            default:
                ((q0[]) this.f33963c)[this.f33962b + 1] = (q0) obj;
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(q0[] q0VarArr, int i4) {
        super(1);
        this.f33963c = q0VarArr;
        this.f33962b = i4;
    }
}
