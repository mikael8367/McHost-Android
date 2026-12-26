package w3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ x D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f34676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f34677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34679f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, cg.c cVar) {
        super(cVar);
        this.D = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return x.f(this.D, false, this);
    }
}
