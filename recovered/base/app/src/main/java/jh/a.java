package jh;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25078a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f25079b = new n("kotlin.Boolean", hh.b.f23464f);

    @Override // fh.a
    public final Object a(ba0 decoder) {
        boolean z2;
        boolean z8;
        kotlin.jvm.internal.m.f(decoder, "decoder");
        d1.g gVar = (d1.g) decoder.f6523d;
        int iB = gVar.B();
        String str = (String) gVar.f19309f;
        if (iB == str.length()) {
            d1.g.k(gVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(iB) == '\"') {
            iB++;
            z2 = true;
        } else {
            z2 = false;
        }
        int iP = gVar.p(iB);
        if (iP >= str.length() || iP == -1) {
            d1.g.k(gVar, "EOF", 0, 6);
            throw null;
        }
        int i4 = iP + 1;
        int iCharAt = str.charAt(iP) | ' ';
        if (iCharAt == 102) {
            gVar.c(i4, "alse");
            z8 = false;
        } else {
            if (iCharAt != 116) {
                d1.g.k(gVar, "Expected valid boolean literal prefix, but had '" + gVar.h() + '\'', 0, 6);
                throw null;
            }
            gVar.c(i4, "rue");
            z8 = true;
        }
        if (z2) {
            if (gVar.f19305b == str.length()) {
                d1.g.k(gVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(gVar.f19305b) != '\"') {
                d1.g.k(gVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            gVar.f19305b++;
        }
        return Boolean.valueOf(z8);
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (g1Var.f19064a) {
            g1Var.j(String.valueOf(zBooleanValue));
        } else {
            ((a8.g) ((ab.g) g1Var.f19065b).f348c).j(String.valueOf(zBooleanValue));
        }
    }

    @Override // fh.a
    public final hh.d i() {
        return f25079b;
    }
}
