package ef;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r1 f21178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f21180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21181e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(z1 z1Var, cg.c cVar) {
        super(cVar);
        this.f21180d = z1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f21179c = obj;
        this.f21181e |= Integer.MIN_VALUE;
        Set set = z1.f21220k;
        return this.f21180d.f(null, this);
    }
}
