package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.e f24133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0.e f24134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24135c;

    public g(x0.e eVar, x0.e eVar2, int i4) {
        this.f24133a = eVar;
        this.f24134b = eVar2;
        this.f24135c = i4;
    }

    @Override // j0.e3
    public final int a(m2.j jVar, long j, int i4, m2.l lVar) {
        int i10 = jVar.f28115c;
        int i11 = jVar.f28113a;
        int iA = this.f24134b.a(0, i10 - i11, lVar);
        int i12 = -this.f24133a.a(0, i4, lVar);
        m2.l lVar2 = m2.l.f28118a;
        int i13 = this.f24135c;
        if (lVar != lVar2) {
            i13 = -i13;
        }
        return l.c.b(i11, iA, i12, i13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f24133a.equals(gVar.f24133a) && this.f24134b.equals(gVar.f24134b) && this.f24135c == gVar.f24135c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24135c) + s.f0.d(this.f24134b.f35291a, Float.hashCode(this.f24133a.f35291a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
        sb2.append(this.f24133a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f24134b);
        sb2.append(", offset=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f24135c, ')');
    }
}
