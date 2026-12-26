package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f1431b;

    public c(int i4, Method method) {
        this.f1430a = i4;
        this.f1431b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1430a == cVar.f1430a && this.f1431b.getName().equals(cVar.f1431b.getName());
    }

    public final int hashCode() {
        return this.f1431b.getName().hashCode() + (this.f1430a * 31);
    }
}
