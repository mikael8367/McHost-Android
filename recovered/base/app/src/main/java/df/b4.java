package df;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b4 extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ l4 D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f19771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f19772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.l f19773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19776f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(l4 l4Var, cg.c cVar) {
        super(cVar);
        this.D = l4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return l4.b(this.D, null, null, false, null, this);
    }
}
