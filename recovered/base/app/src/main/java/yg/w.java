package yg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements ag.c, cg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.c f36654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ag.h f36655b;

    public w(ag.c cVar, ag.h hVar) {
        this.f36654a = cVar;
        this.f36655b = hVar;
    }

    @Override // cg.d
    public final cg.d getCallerFrame() {
        ag.c cVar = this.f36654a;
        if (cVar instanceof cg.d) {
            return (cg.d) cVar;
        }
        return null;
    }

    @Override // ag.c
    public final ag.h getContext() {
        return this.f36655b;
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        this.f36654a.resumeWith(obj);
    }
}
