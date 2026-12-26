package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g3 implements j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30659a;

    public g3(String str) {
        this.f30659a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g3) && kotlin.jvm.internal.m.a(this.f30659a, ((g3) obj).f30659a);
    }

    @Override // qf.j3
    public final String getMessage() {
        return this.f30659a;
    }

    public final int hashCode() {
        return this.f30659a.hashCode();
    }

    public final String toString() {
        return l.c.m(new StringBuilder("Error(message="), this.f30659a, ')');
    }
}
