package hb;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f23279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f23280b;

    public i(v vVar, nb.c cVar) {
        this.f23279a = vVar;
        this.f23280b = new h(cVar);
    }

    public final void a(String str) {
        h hVar = this.f23280b;
        synchronized (hVar) {
            if (!Objects.equals(hVar.f23277b, str)) {
                h.a(hVar.f23276a, str, hVar.f23278c);
                hVar.f23277b = str;
            }
        }
    }
}
