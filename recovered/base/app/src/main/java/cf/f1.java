package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3649a;

    public f1(int i4) {
        this.f3649a = i4;
    }

    public final int a() {
        return this.f3649a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1) && this.f3649a == ((f1) obj).f3649a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3649a, 850475807, 31);
    }

    public final String toString() {
        return l.c.f(this.f3649a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-core38-watcher-121-shutdown, bridgeSha256=cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c, originalJarCount="));
    }
}
