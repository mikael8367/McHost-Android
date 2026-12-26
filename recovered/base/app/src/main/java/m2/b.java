package m2;

import af.x2;
import cf.f0;
import cf.g1;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    default long H(float f10) {
        return n(O(f10));
    }

    default float N(int i4) {
        return i4 / b();
    }

    default float O(float f10) {
        return f10 / b();
    }

    default float W(float f10) {
        return b() * f10;
    }

    float b();

    default int d0(float f10) {
        float fW = W(f10);
        if (Float.isInfinite(fW)) {
            return Integer.MAX_VALUE;
        }
        return x2.q(fW);
    }

    float getFontScale();

    default long i0(long j) {
        return j != g.f28106c ? a2.a(W(g.b(j)), W(g.a(j))) : c1.f.f2955c;
    }

    default float k0(long j) {
        if (o.a(n.b(j), 4294967296L)) {
            return W(w(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    default long n(float f10) {
        float[] fArr = n2.b.f28361a;
        if (getFontScale() < 1.03f || ((Boolean) h.f28109a.getValue()).booleanValue()) {
            return g1.m(f10 / getFontScale(), 4294967296L);
        }
        n2.a aVarA = n2.b.a(getFontScale());
        return g1.m(aVarA != null ? aVarA.a(f10) : f10 / getFontScale(), 4294967296L);
    }

    default long o(long j) {
        int i4 = c1.f.f2956d;
        if (j != c1.f.f2955c) {
            return f0.b(O(c1.f.d(j)), O(c1.f.b(j)));
        }
        int i10 = g.f28107d;
        return g.f28106c;
    }

    default float w(long j) {
        float fC;
        float fontScale;
        if (!o.a(n.b(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = n2.b.f28361a;
        if (getFontScale() < 1.03f || ((Boolean) h.f28109a.getValue()).booleanValue()) {
            fC = n.c(j);
            fontScale = getFontScale();
        } else {
            n2.a aVarA = n2.b.a(getFontScale());
            fC = n.c(j);
            if (aVarA != null) {
                return aVarA.b(fC);
            }
            fontScale = getFontScale();
        }
        return fontScale * fC;
    }
}
