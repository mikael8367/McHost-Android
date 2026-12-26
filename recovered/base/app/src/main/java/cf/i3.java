package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3962a;

    public i3(int i4) {
        this.f3962a = i4;
    }

    public final int a() {
        return this.f3962a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i3) && this.f3962a == ((i3) obj).f3962a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + com.google.android.recaptcha.internal.a.u(this.f3962a, 92326536, 31);
    }

    public final String toString() {
        return l.c.f(this.f3962a, ", originalJarsUnchanged=true)", new StringBuilder("Evidence(recipe=reviewed-dh-210-forge-server-listeners, bridgeSha256=eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a, originalJarCount="));
    }
}
