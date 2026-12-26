package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.f f24165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0.f f24166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24167c;

    public h(x0.f fVar, x0.f fVar2, int i4) {
        this.f24165a = fVar;
        this.f24166b = fVar2;
        this.f24167c = i4;
    }

    @Override // j0.f3
    public final int a(m2.j jVar, long j, int i4) {
        int i10 = jVar.f28116d;
        int i11 = jVar.f28114b;
        return i11 + this.f24166b.a(0, i10 - i11) + (-this.f24165a.a(0, i4)) + this.f24167c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f24165a.equals(hVar.f24165a) && this.f24166b.equals(hVar.f24166b) && this.f24167c == hVar.f24167c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24167c) + s.f0.d(this.f24166b.f35292a, Float.hashCode(this.f24165a.f35292a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
        sb2.append(this.f24165a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f24166b);
        sb2.append(", offset=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f24167c, ')');
    }
}
