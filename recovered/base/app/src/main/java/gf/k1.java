package gf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qf.j0 f22526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f22527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22528c = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22527b = obj;
        this.f22529d |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.f22528c.o(null, this);
    }
}
