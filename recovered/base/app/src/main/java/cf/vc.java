package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5099a;

    public vc(int i4) {
        this.f5099a = i4;
    }

    public final int a() {
        return this.f5099a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vc) && this.f5099a == ((vc) obj).f5099a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f5099a, 757379523, 31);
    }

    public final String toString() {
        return l.c.f(this.f5099a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-pack-scheduler-1211, bridgeSha256=6a5c6f2da055763a79e2c3916c724897b16299477b522b5fb2f9228fc7f1698d, originalJarCount="));
    }
}
