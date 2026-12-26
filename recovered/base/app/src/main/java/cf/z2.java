package cf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z2 extends cg.c {
    public final /* synthetic */ g3 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f5405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f5406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5409f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(g3 g3Var, cg.c cVar) {
        super(cVar);
        this.C = g3Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f5409f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.b(null, 0L, null, this);
    }
}
