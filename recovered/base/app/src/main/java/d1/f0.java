package d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1.e f19302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f19303f;

    public f0(c1.e eVar) {
        i iVar;
        this.f19302e = eVar;
        long j = eVar.f2953h;
        long j10 = eVar.f2950e;
        long j11 = eVar.f2951f;
        float fB = c1.a.b(j);
        long j12 = eVar.f2952g;
        boolean z2 = false;
        boolean z8 = fB == c1.a.b(j12) && c1.a.b(j12) == c1.a.b(j11) && c1.a.b(j11) == c1.a.b(j10);
        if (c1.a.c(j) == c1.a.c(j12) && c1.a.c(j12) == c1.a.c(j11) && c1.a.c(j11) == c1.a.c(j10)) {
            z2 = true;
        }
        if (z8 && z2) {
            iVar = null;
        } else {
            i iVarH = h0.h();
            iVarH.b(eVar);
            iVar = iVarH;
        }
        this.f19303f = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f0) {
            return kotlin.jvm.internal.m.a(this.f19302e, ((f0) obj).f19302e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19302e.hashCode();
    }
}
