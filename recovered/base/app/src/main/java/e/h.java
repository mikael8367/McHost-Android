package e;

import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f20358a;

    public h(a aVar) {
        this.f20358a = aVar;
    }

    @Override // g.c
    public final void a(Object obj) throws Exception {
        r rVar;
        g.h hVar = this.f20358a.f20345a;
        if (hVar != null) {
            hVar.a(obj);
            rVar = r.f34459a;
        } else {
            rVar = null;
        }
        if (rVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
