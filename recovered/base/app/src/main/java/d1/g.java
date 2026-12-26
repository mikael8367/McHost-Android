package d1;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import bf.x0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f19309f;

    public g(x0 x0Var) {
        this.f19304a = 2;
        ArrayList arrayList = (ArrayList) x0Var.f2796c;
        int size = arrayList.size();
        this.f19306c = (String[]) ((ArrayList) x0Var.f2795b).toArray(new String[size]);
        int size2 = arrayList.size();
        double[] dArr = new double[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            dArr[i4] = ((Double) arrayList.get(i4)).doubleValue();
        }
        this.f19307d = dArr;
        ArrayList arrayList2 = (ArrayList) x0Var.f2797d;
        int size3 = arrayList2.size();
        double[] dArr2 = new double[size3];
        for (int i10 = 0; i10 < size3; i10++) {
            dArr2[i10] = ((Double) arrayList2.get(i10)).doubleValue();
        }
        this.f19308e = dArr2;
        this.f19309f = new int[size];
        this.f19305b = 0;
    }

    public static /* synthetic */ void k(g gVar, String str, int i4, int i10) {
        if ((i10 & 2) != 0) {
            i4 = gVar.f19305b;
        }
        gVar.j(str, i4, (i10 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public void A(int i4) {
        ((Paint) this.f19306c).setStyle(i4 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public int B() {
        char cCharAt;
        int i4 = this.f19305b;
        if (i4 == -1) {
            return i4;
        }
        String str = (String) this.f19309f;
        while (i4 < str.length() && ((cCharAt = str.charAt(i4)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i4++;
        }
        this.f19305b = i4;
        return i4;
    }

    public boolean C() {
        int iB = B();
        String str = (String) this.f19309f;
        if (iB >= str.length() || iB == -1 || str.charAt(iB) != ',') {
            return false;
        }
        this.f19305b++;
        return true;
    }

    public void D(char c10) {
        int i4 = this.f19305b;
        if (i4 > 0 && c10 == '\"') {
            try {
                this.f19305b = i4 - 1;
                String strH = h();
                this.f19305b = i4;
                if (kotlin.jvm.internal.m.a(strH, "null")) {
                    j("Expected string literal but 'null' literal was found", this.f19305b - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th2) {
                this.f19305b = i4;
                throw th2;
            }
        }
        l(lh.f.b(c10), true);
        throw null;
    }

    public int a(CharSequence charSequence, int i4) {
        int i10 = i4 + 4;
        if (i10 < charSequence.length()) {
            ((StringBuilder) this.f19308e).append((char) (m(charSequence, i4 + 3) + (m(charSequence, i4) << 12) + (m(charSequence, i4 + 1) << 8) + (m(charSequence, i4 + 2) << 4)));
            return i10;
        }
        this.f19305b = i4;
        if (i10 < charSequence.length()) {
            return a(charSequence, this.f19305b);
        }
        k(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public boolean b() {
        int i4 = this.f19305b;
        if (i4 == -1) {
            return false;
        }
        String str = (String) this.f19309f;
        while (i4 < str.length()) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f19305b = i4;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i4++;
        }
        this.f19305b = i4;
        return false;
    }

    public void c(int i4, String str) {
        String str2 = (String) this.f19309f;
        if (str2.length() - i4 < str.length()) {
            k(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != (str2.charAt(i4 + i10) | ' ')) {
                k(this, "Expected valid boolean literal prefix, but had '" + h() + '\'', 0, 6);
                throw null;
            }
        }
        this.f19305b = str.length() + i4;
    }

    public String d() {
        StringBuilder sb2 = (StringBuilder) this.f19308e;
        String str = (String) this.f19309f;
        e('\"');
        int i4 = this.f19305b;
        int iP0 = sg.k.p0(str, '\"', i4, 4);
        if (iP0 == -1) {
            h();
            l((byte) 1, false);
            throw null;
        }
        int i10 = i4;
        while (i10 < iP0) {
            if (str.charAt(i10) == '\\') {
                int iP = this.f19305b;
                char cCharAt = str.charAt(i10);
                boolean z2 = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb2.append((CharSequence) str, iP, i10);
                        int iP2 = p(i10 + 1);
                        if (iP2 == -1) {
                            k(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int iA = iP2 + 1;
                        char cCharAt2 = str.charAt(iP2);
                        if (cCharAt2 == 'u') {
                            iA = a(str, iA);
                        } else {
                            char c10 = cCharAt2 < 'u' ? lh.c.f27835a[cCharAt2] : (char) 0;
                            if (c10 == 0) {
                                k(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb2.append(c10);
                        }
                        iP = p(iA);
                        if (iP == -1) {
                            k(this, "Unexpected EOF", iP, 4);
                            throw null;
                        }
                    } else {
                        i10++;
                        if (i10 >= str.length()) {
                            sb2.append((CharSequence) str, iP, i10);
                            iP = p(i10);
                            if (iP == -1) {
                                k(this, "Unexpected EOF", iP, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i10);
                    }
                    i10 = iP;
                    z2 = true;
                    cCharAt = str.charAt(i10);
                }
                String string = !z2 ? str.subSequence(iP, i10).toString() : i(iP, i10);
                this.f19305b = i10 + 1;
                return string;
            }
            i10++;
        }
        this.f19305b = iP0 + 1;
        String strSubstring = str.substring(i4, iP0);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public void e(char c10) {
        int i4 = this.f19305b;
        if (i4 == -1) {
            D(c10);
            throw null;
        }
        String str = (String) this.f19309f;
        while (i4 < str.length()) {
            int i10 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f19305b = i10;
                if (cCharAt == c10) {
                    return;
                }
                D(c10);
                throw null;
            }
            i4 = i10;
        }
        this.f19305b = -1;
        D(c10);
        throw null;
    }

    public long f() {
        boolean z2;
        long j;
        double dPow;
        int iP = p(B());
        String str = (String) this.f19309f;
        int i4 = 6;
        int i10 = 0;
        if (iP >= str.length() || iP == -1) {
            k(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(iP) == '\"') {
            iP++;
            if (iP == str.length()) {
                k(this, "EOF", 0, 6);
                throw null;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        int i11 = iP;
        int i12 = 0;
        boolean z8 = false;
        boolean z10 = false;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        while (true) {
            j11 = j11;
            if (i11 == str.length()) {
                break;
            }
            char cCharAt = str.charAt(i11);
            if ((cCharAt == 'e' || cCharAt == 'E') && !z8) {
                if (i11 == iP) {
                    k(this, "Unexpected symbol " + cCharAt + " in numeric literal", i10, i4);
                    throw null;
                }
                i11++;
                j11 = j11;
                i12 = 1;
                z8 = true;
            } else if (cCharAt == '-' && z8) {
                if (i11 == iP) {
                    k(this, "Unexpected symbol '-' in numeric literal", i10, 6);
                    throw null;
                }
                i11++;
                i12 = i10;
                i4 = 6;
            } else if (cCharAt != '+' || !z8) {
                if (cCharAt != '-') {
                    if (lh.f.b(cCharAt) != 0) {
                        break;
                    }
                    i11++;
                    int i13 = cCharAt - '0';
                    if (i13 < 0 || i13 >= 10) {
                        k(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i10, 6);
                        throw null;
                    }
                    if (z8) {
                        j10 = (j10 * ((long) 10)) + ((long) i13);
                    } else {
                        j12 = (j12 * ((long) 10)) - ((long) i13);
                        if (j12 > j11) {
                            k(this, "Numeric value overflow", 0, 6);
                            throw null;
                        }
                    }
                    i4 = 6;
                    i10 = 0;
                } else {
                    if (i11 != iP) {
                        k(this, "Unexpected symbol '-' in numeric literal", i10, 6);
                        throw null;
                    }
                    i11++;
                    j11 = j11;
                    i4 = 6;
                    z10 = true;
                }
            } else {
                if (i11 == iP) {
                    k(this, "Unexpected symbol '+' in numeric literal", i10, 6);
                    throw null;
                }
                i11++;
                j11 = j11;
                i4 = 6;
                i12 = 1;
            }
        }
        boolean z11 = i11 != iP;
        if (iP == i11 || (z10 && iP == i11 - 1)) {
            k(this, "Expected numeric literal", 0, 6);
            throw null;
        }
        if (z2) {
            if (!z11) {
                k(this, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(i11) != '\"') {
                k(this, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            i11++;
        }
        this.f19305b = i11;
        long j13 = j12;
        if (z8) {
            double d10 = j13;
            if (i12 == 0) {
                dPow = Math.pow(10.0d, -j10);
            } else {
                if (i12 != 1) {
                    throw new bb.m(false);
                }
                dPow = Math.pow(10.0d, j10);
            }
            double d11 = d10 * dPow;
            if (d11 > 9.223372036854776E18d || d11 < -9.223372036854776E18d) {
                k(this, "Numeric value overflow", 0, 6);
                throw null;
            }
            if (Math.floor(d11) != d11) {
                k(this, "Can't convert " + d11 + " to Long", 0, 6);
                throw null;
            }
            j = (long) d11;
        } else {
            j = j13;
        }
        if (z10) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        k(this, "Numeric value overflow", 0, 6);
        throw null;
    }

    public String g() {
        String str = (String) this.f19307d;
        if (str == null) {
            return d();
        }
        kotlin.jvm.internal.m.c(str);
        this.f19307d = null;
        return str;
    }

    public String h() {
        String str = (String) this.f19309f;
        String str2 = (String) this.f19307d;
        if (str2 != null) {
            kotlin.jvm.internal.m.c(str2);
            this.f19307d = null;
            return str2;
        }
        int iB = B();
        if (iB >= str.length() || iB == -1) {
            k(this, "EOF", iB, 4);
            throw null;
        }
        byte b10 = lh.f.b(str.charAt(iB));
        if (b10 == 1) {
            return g();
        }
        if (b10 != 0) {
            k(this, "Expected beginning of the string, but got " + str.charAt(iB), 0, 6);
            throw null;
        }
        boolean z2 = false;
        while (lh.f.b(str.charAt(iB)) == 0) {
            iB++;
            if (iB >= str.length()) {
                ((StringBuilder) this.f19308e).append((CharSequence) str, this.f19305b, iB);
                int iP = p(iB);
                if (iP == -1) {
                    this.f19305b = iB;
                    return i(0, 0);
                }
                iB = iP;
                z2 = true;
            }
        }
        String string = !z2 ? str.subSequence(this.f19305b, iB).toString() : i(this.f19305b, iB);
        this.f19305b = iB;
        return string;
    }

    public String i(int i4, int i10) {
        StringBuilder sb2 = (StringBuilder) this.f19308e;
        sb2.append((CharSequence) this.f19309f, i4, i10);
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        sb2.setLength(0);
        return string;
    }

    public void j(String message, int i4, String hint) {
        kotlin.jvm.internal.m.f(message, "message");
        kotlin.jvm.internal.m.f(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbR = s.f0.r(message, " at path: ");
        sbR.append(((com.google.android.gms.common.api.internal.j0) this.f19306c).m());
        sbR.append(strConcat);
        String message2 = sbR.toString();
        String input = (String) this.f19309f;
        kotlin.jvm.internal.m.f(message2, "message");
        kotlin.jvm.internal.m.f(input, "input");
        String message3 = message2 + "\nJSON input: " + ((Object) lh.f.d(input, i4));
        kotlin.jvm.internal.m.f(message3, "message");
        if (i4 >= 0) {
            message3 = "Unexpected JSON token at offset " + i4 + ": " + message3;
        }
        kotlin.jvm.internal.m.f(message3, "message");
        throw new lh.d(message3);
    }

    public void l(byte b10, boolean z2) {
        String str;
        String str2 = (String) this.f19309f;
        if (b10 == 1) {
            str = "quotation mark '\"'";
        } else if (b10 == 2) {
            str = "string escape sequence '\\'";
        } else if (b10 == 4) {
            str = "comma ','";
        } else if (b10 == 5) {
            str = "colon ':'";
        } else if (b10 == 6) {
            str = "start of the object '{'";
        } else if (b10 == 7) {
            str = "end of the object '}'";
        } else if (b10 == 8) {
            str = "start of the array '['";
        } else if (b10 == 9) {
            str = "end of the array ']'";
        } else if (b10 == 10) {
            str = "end of the input";
        } else {
            str = b10 == 127 ? "invalid token" : "valid token";
        }
        int i4 = z2 ? this.f19305b - 1 : this.f19305b;
        k(this, l.c.j("Expected ", str, ", but had '", (this.f19305b == str2.length() || i4 < 0) ? "EOF" : String.valueOf(str2.charAt(i4)), "' instead"), i4, 4);
        throw null;
    }

    public int m(CharSequence charSequence, int i4) {
        char cCharAt = charSequence.charAt(i4);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        k(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public int n() {
        Paint.Cap strokeCap = ((Paint) this.f19306c).getStrokeCap();
        int i4 = strokeCap == null ? -1 : h.f19310a[strokeCap.ordinal()];
        if (i4 == 1) {
            return 0;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 2;
        }
        return 1;
    }

    public int o() {
        Paint.Join strokeJoin = ((Paint) this.f19306c).getStrokeJoin();
        int i4 = strokeJoin == null ? -1 : h.f19311b[strokeJoin.ordinal()];
        if (i4 == 1) {
            return 0;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 1;
        }
        return 2;
    }

    public int p(int i4) {
        if (i4 < ((String) this.f19309f).length()) {
            return i4;
        }
        return -1;
    }

    public void q(float f10) {
        ((Paint) this.f19306c).setAlpha((int) Math.rint(f10 * 255.0f));
    }

    public void r(int i4) {
        if (this.f19305b == i4) {
            return;
        }
        this.f19305b = i4;
        Paint paint = (Paint) this.f19306c;
        if (Build.VERSION.SDK_INT >= 29) {
            q0.f19341a.a(paint, i4);
        } else {
            paint.setXfermode(new PorterDuffXfermode(h0.w(i4)));
        }
    }

    public void s(long j) {
        ((Paint) this.f19306c).setColor(h0.u(j));
    }

    public void t(m mVar) {
        this.f19308e = mVar;
        ((Paint) this.f19306c).setColorFilter(mVar != null ? mVar.f19333a : null);
    }

    public String toString() {
        switch (this.f19304a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("JsonReader(source='");
                sb2.append(this.f19309f);
                sb2.append("', currentPosition=");
                return com.google.android.recaptcha.internal.a.n(sb2, this.f19305b, ')');
            default:
                return super.toString();
        }
    }

    public void u(int i4) {
        ((Paint) this.f19306c).setFilterBitmap(!(i4 == 0));
    }

    public void v(j jVar) {
        ((Paint) this.f19306c).setPathEffect(jVar != null ? jVar.f19319a : null);
        this.f19309f = jVar;
    }

    public void w(Shader shader) {
        this.f19307d = shader;
        ((Paint) this.f19306c).setShader(shader);
    }

    public void x(int i4) {
        Paint.Cap cap;
        Paint paint = (Paint) this.f19306c;
        if (i4 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i4 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i4 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public void y(int i4) {
        Paint.Join join;
        Paint paint = (Paint) this.f19306c;
        if (i4 == 0) {
            join = Paint.Join.MITER;
        } else if (i4 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i4 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public void z(float f10) {
        ((Paint) this.f19306c).setStrokeWidth(f10);
    }

    public g(Paint paint) {
        this.f19304a = 0;
        this.f19306c = paint;
        this.f19305b = 3;
    }

    public g(String source) {
        this.f19304a = 1;
        kotlin.jvm.internal.m.f(source, "source");
        com.google.android.gms.common.api.internal.j0 j0Var = new com.google.android.gms.common.api.internal.j0((char) 0, 6);
        j0Var.f6014c = new Object[8];
        int[] iArr = new int[8];
        for (int i4 = 0; i4 < 8; i4++) {
            iArr[i4] = -1;
        }
        j0Var.f6015d = iArr;
        j0Var.f6013b = -1;
        this.f19306c = j0Var;
        this.f19308e = new StringBuilder();
        this.f19309f = source;
    }
}
