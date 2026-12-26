package dd;

import android.content.Context;
import cf.oj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f19665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.c f19666c;

    public /* synthetic */ r(k0 k0Var, fd.c cVar, int i4) {
        this.f19664a = i4;
        this.f19665b = k0Var;
        this.f19666c = cVar;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f19664a) {
            case 0:
                Context appContext = (Context) this.f19665b.f19644b;
                ag.h blockingDispatcher = (ag.h) this.f19666c.get();
                kotlin.jvm.internal.m.f(appContext, "appContext");
                kotlin.jvm.internal.m.f(blockingDispatcher, "blockingDispatcher");
                return p.b(gd.h.f22253a, new n6.d(new oj(8)), ug.e0.b(blockingDispatcher), new com.unity3d.services.core.di.l(appContext, 2));
            case 1:
                return new e0((Context) this.f19665b.f19644b, (l1) this.f19666c.get());
            default:
                return new gd.d((b) this.f19666c.get(), (ag.h) this.f19665b.f19644b);
        }
    }

    public r(fd.c cVar, k0 k0Var) {
        this.f19664a = 2;
        this.f19666c = cVar;
        this.f19665b = k0Var;
    }
}
