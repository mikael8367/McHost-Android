package ka;

import cf.jg;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends jg {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char f25512e;

    public b(char c10) {
        this.f25512e = c10;
    }

    @Override // cf.jg
    public final boolean t(char c10) {
        return c10 == this.f25512e;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c10 = this.f25512e;
        for (int i4 = 0; i4 < 4; i4++) {
            cArr[5 - i4] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        String strCopyValueOf = String.copyValueOf(cArr);
        return a4.a.h("CharMatcher.is('", strCopyValueOf, f0.h(18, strCopyValueOf), "')");
    }
}
