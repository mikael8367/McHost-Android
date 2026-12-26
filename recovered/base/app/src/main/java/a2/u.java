package a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f125b;

    public u(t tVar, s sVar) {
        this.f124a = tVar;
        this.f125b = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.m.a(this.f125b, uVar.f125b) && kotlin.jvm.internal.m.a(this.f124a, uVar.f124a);
    }

    public final int hashCode() {
        t tVar = this.f124a;
        int iHashCode = (tVar != null ? tVar.hashCode() : 0) * 31;
        s sVar = this.f125b;
        return iHashCode + (sVar != null ? sVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f124a + ", paragraphSyle=" + this.f125b + ')';
    }
}
