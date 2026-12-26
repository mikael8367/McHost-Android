package jh;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f25093a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f25094b = new n("kotlin.Long", hh.b.f23467i);

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return Long.valueOf(decoder.f());
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        g1Var.d(((Number) obj).longValue());
    }

    @Override // fh.a
    public final hh.d i() {
        return f25094b;
    }
}
