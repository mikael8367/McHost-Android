package e0;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.g f20419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a2.g f20420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20421c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f20422d = null;

    public k(a2.g gVar, a2.g gVar2) {
        this.f20419a = gVar;
        this.f20420b = gVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.m.a(this.f20419a, kVar.f20419a) && kotlin.jvm.internal.m.a(this.f20420b, kVar.f20420b) && this.f20421c == kVar.f20421c && kotlin.jvm.internal.m.a(this.f20422d, kVar.f20422d);
    }

    public final int hashCode() {
        int iF = f0.f((this.f20420b.hashCode() + (this.f20419a.hashCode() * 31)) * 31, 31, this.f20421c);
        d dVar = this.f20422d;
        return iF + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f20419a) + ", substitution=" + ((Object) this.f20420b) + ", isShowingSubstitution=" + this.f20421c + ", layoutCache=" + this.f20422d + ')';
    }
}
