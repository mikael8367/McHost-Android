package jh;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fh.a f25095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f25096b;

    public j(fh.a serializer) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        this.f25095a = serializer;
        this.f25096b = new o(serializer.i());
    }

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        if (decoder.h()) {
            return decoder.k(this.f25095a);
        }
        return null;
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        if (obj != null) {
            g1Var.i(this.f25095a, obj);
        } else {
            g1Var.f();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && j.class == obj.getClass() && kotlin.jvm.internal.m.a(this.f25095a, ((j) obj).f25095a);
    }

    public final int hashCode() {
        return this.f25095a.hashCode();
    }

    @Override // fh.a
    public final hh.d i() {
        return this.f25096b;
    }
}
