package qf;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f30650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f30652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30653d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, cg.c cVar) {
        super(cVar);
        this.f30652c = i0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30651b = obj;
        this.f30653d |= Integer.MIN_VALUE;
        return this.f30652c.d(null, this);
    }
}
