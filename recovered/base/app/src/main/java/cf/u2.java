package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f4969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(v2 v2Var, cg.c cVar) {
        super(cVar);
        this.f4969d = v2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4968c = obj;
        this.f4970e |= Integer.MIN_VALUE;
        return this.f4969d.k(null, this);
    }
}
