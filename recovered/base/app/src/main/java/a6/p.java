package a6;

import r5.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e0 f203b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.m.a(this.f202a, pVar.f202a) && this.f203b == pVar.f203b;
    }

    public final int hashCode() {
        return this.f203b.hashCode() + (this.f202a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f202a + ", state=" + this.f203b + ')';
    }
}
