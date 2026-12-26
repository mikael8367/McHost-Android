package jh;

import cf.f0;
import java.util.List;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements hh.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hh.c f25111b;

    public n(String str, hh.c kind) {
        kotlin.jvm.internal.m.f(kind, "kind");
        this.f25110a = str;
        this.f25111b = kind;
    }

    @Override // hh.d
    public final String a() {
        return this.f25110a;
    }

    @Override // hh.d
    public final boolean c() {
        return false;
    }

    @Override // hh.d
    public final int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hh.d
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.m.a(this.f25110a, nVar.f25110a) && kotlin.jvm.internal.m.a(this.f25111b, nVar.f25111b);
    }

    @Override // hh.d
    public final String f(int i4) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hh.d
    public final List g(int i4) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hh.d
    public final List getAnnotations() {
        return t.f35060a;
    }

    @Override // hh.d
    public final f0 getKind() {
        return this.f25111b;
    }

    @Override // hh.d
    public final hh.d h(int i4) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.f25111b.hashCode() * 31) + this.f25110a.hashCode();
    }

    @Override // hh.d
    public final boolean i(int i4) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hh.d
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return l.c.m(new StringBuilder("PrimitiveDescriptor("), this.f25110a, ')');
    }
}
