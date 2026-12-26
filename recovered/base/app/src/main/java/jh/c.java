package jh;

import com.google.android.gms.internal.ads.ba0;
import com.google.android.gms.internal.ads.ru0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25080a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f25081b = new n("kotlin.Double", hh.b.f23465g);

    @Override // fh.a
    public final Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        d1.g gVar = (d1.g) decoder.f6523d;
        String strH = gVar.h();
        try {
            double d10 = Double.parseDouble(strH);
            ((kh.b) decoder.f6521b).f26080a.getClass();
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return Double.valueOf(d10);
            }
            d1.g.k(gVar, "Unexpected special floating-point value " + Double.valueOf(d10) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            d1.g.k(gVar, a4.a.f('\'', "Failed to parse type 'double' for input '", strH), 0, 6);
            throw null;
        }
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        ab.g gVar = (ab.g) g1Var.f19065b;
        if (g1Var.f19064a) {
            g1Var.j(String.valueOf(dDoubleValue));
        } else {
            ((a8.g) gVar.f348c).j(String.valueOf(dDoubleValue));
        }
        ((ru0) g1Var.f19069f).getClass();
        if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
            throw new lh.d("Unexpected special floating-point value " + Double.valueOf(dDoubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) lh.f.d(((a8.g) gVar.f348c).toString(), -1)));
        }
    }

    @Override // fh.a
    public final hh.d i() {
        return f25081b;
    }
}
