package f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f21571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f21572c;

    public x(int i4, s sVar, r rVar) {
        this.f21570a = i4;
        this.f21571b = sVar;
        this.f21572c = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f21570a == xVar.f21570a && kotlin.jvm.internal.m.a(this.f21571b, xVar.f21571b) && this.f21572c.equals(xVar.f21572c);
    }

    public final int hashCode() {
        return this.f21572c.f21560a.hashCode() + com.google.android.recaptcha.internal.a.u(0, com.google.android.recaptcha.internal.a.u(0, ((this.f21570a * 31) + this.f21571b.f21566a) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.f21570a + ", weight=" + this.f21571b + ", style=" + ((Object) "Normal") + ", loadingStrategy=Blocking)";
    }
}
