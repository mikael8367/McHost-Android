package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1.f f26674d;

    public a4(String str, String value, long j, h1.f fVar) {
        kotlin.jvm.internal.m.f(value, "value");
        this.f26671a = str;
        this.f26672b = value;
        this.f26673c = j;
        this.f26674d = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) obj;
        return kotlin.jvm.internal.m.a(this.f26671a, a4Var.f26671a) && kotlin.jvm.internal.m.a(this.f26672b, a4Var.f26672b) && d1.u.d(this.f26673c, a4Var.f26673c) && kotlin.jvm.internal.m.a(this.f26674d, a4Var.f26674d);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(this.f26671a.hashCode() * 31, 31, this.f26672b);
        int i4 = d1.u.f19350h;
        int iG = s.f0.g(iD, this.f26673c, 31);
        h1.f fVar = this.f26674d;
        return iG + (fVar == null ? 0 : fVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RunningMetric(label=");
        sb2.append(this.f26671a);
        sb2.append(", value=");
        sb2.append(this.f26672b);
        sb2.append(", color=");
        s.f0.w(this.f26673c, ", icon=", sb2);
        sb2.append(this.f26674d);
        sb2.append(')');
        return sb2.toString();
    }
}
