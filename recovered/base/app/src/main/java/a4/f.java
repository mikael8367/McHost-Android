package a4;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f176a;

    public f(String name) {
        m.f(name, "name");
        this.f176a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return m.a(this.f176a, ((f) obj).f176a);
    }

    public final int hashCode() {
        return this.f176a.hashCode();
    }

    public final String toString() {
        return this.f176a;
    }
}
