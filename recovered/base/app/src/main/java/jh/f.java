package jh;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f25087a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f25088b = new n("kotlin.Int", hh.b.f23466h);

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return Integer.valueOf(decoder.d());
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        g1Var.c(((Number) obj).intValue());
    }

    @Override // fh.a
    public final hh.d i() {
        return f25088b;
    }
}
