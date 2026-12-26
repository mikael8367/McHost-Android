package vh;

import cf.ii;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rh.c f34470a;

    public c(rh.c cVar) {
        this.f34470a = cVar;
    }

    @Override // vh.b
    public Object a(ii iiVar) {
        return iiVar.i();
    }

    @Override // vh.b
    public final String getText() {
        return this.f34470a.a();
    }

    public final String toString() {
        rh.c cVar = this.f34470a;
        return cVar.f31637a == -1 ? "<EOF>" : cVar.a();
    }
}
