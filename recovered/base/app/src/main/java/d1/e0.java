package d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1.d f19300e;

    public e0(c1.d dVar) {
        this.f19300e = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            return kotlin.jvm.internal.m.a(this.f19300e, ((e0) obj).f19300e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19300e.hashCode();
    }
}
