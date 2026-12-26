package s6;

import f6.m;
import p6.j;
import p6.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32056b;

    public a(int i4) {
        this.f32056b = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // s6.e
    public final f a(m mVar, j jVar) {
        if (jVar instanceof o) {
            return ((o) jVar).f29721c == g6.f.f22070a ? new d(mVar, jVar) : new b(mVar, jVar, this.f32056b);
        }
        return new d(mVar, jVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f32056b == ((a) obj).f32056b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f32056b * 31);
    }
}
