package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5331a;

    public y5(int i4) {
        this.f5331a = i4;
    }

    public final int a() {
        return this.f5331a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y5) && this.f5331a == ((y5) obj).f5331a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f5331a, 1067080263, 31);
    }

    public final String toString() {
        return l.c.f(this.f5331a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-mixed-tick-1201, bridgeSha256=e2585697c0b7aef0bdbaca04c2ce31ae04677c8d2617bd999bdcd14f2b4d4376, originalJarCount="));
    }
}
