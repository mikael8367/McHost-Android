package jh;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f25115a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f25116b = new n("kotlin.String", hh.b.j);

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return decoder.l();
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.m.f(value, "value");
        g1Var.j(value);
    }

    @Override // fh.a
    public final hh.d i() {
        return f25116b;
    }
}
