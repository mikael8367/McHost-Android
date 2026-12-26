package df;

import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a4 extends cg.c {
    public final /* synthetic */ l4 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.l f19749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Request.Builder f19750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Request.Builder f19751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StringBuilder f19753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f19754f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(l4 l4Var, cg.c cVar) {
        super(cVar);
        this.C = l4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19754f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.E(null, null, false, null, this);
    }
}
