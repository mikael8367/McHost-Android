package gf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f22680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22682c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22681b = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22680a = obj;
        this.f22682c |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.f22681b.p(null, false, false, false, false, false, this);
    }
}
