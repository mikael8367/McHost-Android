package y1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf.a f36388b;

    public a(String str, vf.a aVar) {
        this.f36387a = str;
        this.f36388b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.m.a(this.f36387a, aVar.f36387a) && kotlin.jvm.internal.m.a(this.f36388b, aVar.f36388b);
    }

    public final int hashCode() {
        String str = this.f36387a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        vf.a aVar = this.f36388b;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f36387a + ", action=" + this.f36388b + ')';
    }
}
