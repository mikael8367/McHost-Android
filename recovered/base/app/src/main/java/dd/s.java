package dd;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19673a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.c f19674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.c f19675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.c f19676d;

    public s(fd.c cVar, fd.c cVar2, fd.c cVar3) {
        this.f19674b = cVar;
        this.f19675c = cVar2;
        this.f19676d = cVar3;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f19673a) {
            case 0:
                Context appContext = (Context) ((k0) this.f19676d).f19644b;
                ag.h blockingDispatcher = (ag.h) this.f19674b.get();
                j0 sessionDataSerializer = (j0) this.f19675c.get();
                kotlin.jvm.internal.m.f(appContext, "appContext");
                kotlin.jvm.internal.m.f(blockingDispatcher, "blockingDispatcher");
                kotlin.jvm.internal.m.f(sessionDataSerializer, "sessionDataSerializer");
                return p.b(sessionDataSerializer, new n6.d(new af.i(sessionDataSerializer, 18)), ug.e0.b(blockingDispatcher), new com.unity3d.services.core.di.l(appContext, 3));
            default:
                return new gd.m((ag.h) this.f19674b.get(), (k1) this.f19675c.get(), (w3.g) this.f19676d.get());
        }
    }

    public s(k0 k0Var, fd.c cVar, fd.c cVar2) {
        this.f19676d = k0Var;
        this.f19674b = cVar;
        this.f19675c = cVar2;
    }
}
