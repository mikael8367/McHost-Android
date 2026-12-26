package ef;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f21209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z1 f21210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(z1 z1Var, cg.c cVar) {
        super(cVar);
        this.f21210c = z1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f21209b = obj;
        this.f21211d |= Integer.MIN_VALUE;
        Set set = z1.f21220k;
        return this.f21210c.h(this);
    }
}
