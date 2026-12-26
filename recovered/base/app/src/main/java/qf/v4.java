package qf;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v4 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f31064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w4 f31066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(w4 w4Var, cg.c cVar) {
        super(cVar);
        this.f31066c = w4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31065b = obj;
        this.f31067d |= Integer.MIN_VALUE;
        return this.f31066c.c(null, null, 0L, this);
    }
}
