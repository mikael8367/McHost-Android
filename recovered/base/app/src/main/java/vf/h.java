package vf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f34447a;

    public h(Throwable exception) {
        kotlin.jvm.internal.m.f(exception, "exception");
        this.f34447a = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return kotlin.jvm.internal.m.a(this.f34447a, ((h) obj).f34447a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34447a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f34447a + ')';
    }
}
