package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s2 implements u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j3 f30998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31000c;

    public s2(j3 j3Var, int i4, String str) {
        this.f30998a = j3Var;
        this.f30999b = i4;
        this.f31000c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return kotlin.jvm.internal.m.a(this.f30998a, s2Var.f30998a) && this.f30999b == s2Var.f30999b && kotlin.jvm.internal.m.a(this.f31000c, s2Var.f31000c);
    }

    public final int hashCode() {
        return this.f31000c.hashCode() + com.google.android.recaptcha.internal.a.u(this.f30999b, this.f30998a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Finished(outcome=");
        sb2.append(this.f30998a);
        sb2.append(", code=");
        sb2.append(this.f30999b);
        sb2.append(", debugMessage=");
        return l.c.m(sb2, this.f31000c, ')');
    }
}
