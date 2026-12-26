package zg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements ag.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f37557a;

    public v(ThreadLocal threadLocal) {
        this.f37557a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && kotlin.jvm.internal.m.a(this.f37557a, ((v) obj).f37557a);
    }

    public final int hashCode() {
        return this.f37557a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f37557a + ')';
    }
}
