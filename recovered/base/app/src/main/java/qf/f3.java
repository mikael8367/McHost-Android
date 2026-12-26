package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f3 implements j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30636a;

    public f3(String str) {
        this.f30636a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f3) && kotlin.jvm.internal.m.a(this.f30636a, ((f3) obj).f30636a);
    }

    @Override // qf.j3
    public final String getMessage() {
        return this.f30636a;
    }

    public final int hashCode() {
        return this.f30636a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("Cancelled(message="), this.f30636a, ')');
    }
}
