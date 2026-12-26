package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s7 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f4822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t7 f4825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(t7 t7Var, ag.c cVar) {
        super(cVar);
        this.f4825e = t7Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4824d = obj;
        this.f4826f |= Integer.MIN_VALUE;
        return this.f4825e.a(null, null, this);
    }
}
