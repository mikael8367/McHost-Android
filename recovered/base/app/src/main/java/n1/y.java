package n1;

import ug.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b2 f28352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f28353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f28354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, cg.a aVar) {
        super(aVar);
        this.f28354c = zVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f28353b = obj;
        this.f28355d |= Integer.MIN_VALUE;
        return this.f28354c.k(0L, null, this);
    }
}
