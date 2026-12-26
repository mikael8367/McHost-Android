package b4;

import com.google.android.gms.internal.measurement.ig;
import com.google.android.gms.internal.measurement.oh;
import com.google.android.gms.internal.measurement.ph;
import com.google.android.gms.internal.measurement.rh;
import com.google.android.gms.internal.measurement.za;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1990g;

    public t(com.google.android.gms.internal.measurement.g gVar, Object[] objArr, StringBuilder sb2) {
        this.f1984a = 2;
        this.f1985b = 0;
        this.f1986c = -1;
        za.b(gVar, "context");
        this.f1988e = gVar;
        this.f1987d = 0;
        this.f1989f = objArr;
        this.f1990g = sb2;
    }

    public static void h(StringBuilder sb2, Object obj, String str) {
        sb2.append("[INVALID: format=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(obj.getClass().getCanonicalName());
        sb2.append(", value=");
        sb2.append(rh.a(obj));
        sb2.append("]");
    }

    public void a() {
        this.f1985b = 1;
        this.f1989f = (w) this.f1988e;
        this.f1987d = 0;
    }

    public boolean b() {
        c4.a aVarB = ((w) this.f1989f).f2004b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.f2966d).get(iA + aVarB.f2963a) == 0) || this.f1986c == 65039;
    }

    public void c() {
        if (this.f1986c == 0) {
            return;
        }
        HashMap map = ((ig) this.f1990g).f17341d;
        int[] iArr = (int[]) this.f1988e;
        ig igVar = (ig) map.get(Integer.valueOf(iArr[this.f1985b]));
        while (true) {
            int i4 = (igVar.f17339b - igVar.f17338a) + 1;
            int i10 = this.f1986c;
            if (i4 > i10) {
                return;
            }
            int i11 = this.f1985b + i4;
            this.f1985b = i11;
            this.f1990g = igVar;
            int i12 = i10 - i4;
            this.f1986c = i12;
            if (i12 > 0) {
                igVar = (ig) igVar.f17341d.get(Integer.valueOf(iArr[i11]));
            }
        }
    }

    public void d() {
        ig igVar = ((ig) this.f1990g).f17340c;
        if (igVar != null) {
            this.f1990g = igVar;
        } else {
            this.f1990g = (ig) this.f1989f;
            int i4 = this.f1986c;
            if (i4 > 0) {
                this.f1986c = i4 - 1;
            }
            if (this.f1987d > 0) {
                this.f1985b++;
            }
        }
        c();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0132  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:64:0x0092  */
    public void e(Object obj, oh ohVar, ph phVar) {
        String simpleName;
        ph phVar2;
        boolean zIsValidCodePoint;
        StringBuilder sb2 = (StringBuilder) this.f1990g;
        int i4 = ohVar.f17530b;
        String string = ohVar.f17532d;
        int iD = t.f.d(i4);
        if (iD != 0) {
            if (iD == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iD != 2) {
                if (iD != 3) {
                    if (iD != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                h(sb2, obj, string);
                return;
            }
        }
        int iOrdinal = ohVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (phVar.a()) {
                    sb2.append(obj);
                    return;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 5) {
                        if (phVar.a()) {
                            phVar2 = phVar;
                        } else {
                            int i10 = phVar.f17558a;
                            int i11 = i10 & 128;
                            if (i11 == 0) {
                                phVar2 = ph.f17557e;
                            } else if (i11 == i10 && phVar.f17559b == -1 && phVar.f17560c == -1) {
                                phVar2 = phVar;
                            } else {
                                phVar2 = new ph(i11, -1, -1);
                            }
                        }
                        if (phVar2.equals(phVar)) {
                            Number number = (Number) obj;
                            Locale locale = rh.f17620a;
                            boolean zC = phVar.c();
                            long jLongValue = number.longValue();
                            if (number instanceof Long) {
                                rh.b(sb2, jLongValue, zC);
                                return;
                            }
                            if (number instanceof Integer) {
                                rh.b(sb2, jLongValue & 4294967295L, zC);
                                return;
                            }
                            if (number instanceof Byte) {
                                rh.b(sb2, jLongValue & 255, zC);
                                return;
                            }
                            if (number instanceof Short) {
                                rh.b(sb2, jLongValue & 65535, zC);
                                return;
                            } else {
                                if (!(number instanceof BigInteger)) {
                                    throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(number.getClass())));
                                }
                                String string2 = ((BigInteger) number).toString(16);
                                if (zC) {
                                    string2 = string2.toUpperCase(rh.f17620a);
                                }
                                sb2.append(string2);
                                return;
                            }
                        }
                    }
                } else if (phVar.a()) {
                    sb2.append(obj);
                    return;
                }
            } else if (phVar.a()) {
                if (obj instanceof Character) {
                    sb2.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb2.append((char) iIntValue);
                    return;
                } else {
                    sb2.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else {
            if (obj instanceof Formattable) {
                Formattable formattable = (Formattable) obj;
                Locale locale2 = rh.f17620a;
                int i12 = phVar.f17558a;
                int i13 = i12 & 162;
                if (i13 != 0) {
                    i13 = ((i12 & 32) == 0 ? 0 : 1) | ((i12 & 128) != 0 ? 2 : 0) | ((i12 & 2) == 0 ? 0 : 4);
                }
                int length = sb2.length();
                Formatter formatter = new Formatter(sb2, rh.f17620a);
                try {
                    formattable.formatTo(formatter, i13, phVar.f17559b, phVar.f17560c);
                    return;
                } catch (RuntimeException e10) {
                    sb2.setLength(length);
                    try {
                        Appendable appendableOut = formatter.out();
                        try {
                            simpleName = e10.toString();
                        } catch (RuntimeException e11) {
                            simpleName = e11.getClass().getSimpleName();
                        }
                        appendableOut.append(rh.c(formattable, simpleName));
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
            if (phVar.a()) {
                sb2.append(rh.a(obj));
                return;
            }
        }
        if (!phVar.a()) {
            int i14 = ohVar.f17529a;
            if (phVar.c()) {
                i14 &= 65503;
            }
            StringBuilder sb3 = new StringBuilder("%");
            phVar.d(sb3);
            sb3.append((char) i14);
            string = sb3.toString();
        }
        sb2.append(String.format(rh.f17620a, string, obj));
    }

    public void f(ig igVar, StringBuilder sb2) {
        for (ig igVar2 : igVar.f17341d.values()) {
            sb2.append("  ");
            sb2.append(igVar);
            sb2.append(" -> ");
            sb2.append(igVar2);
            sb2.append(" [label=\"");
            int[] iArr = (int[]) this.f1988e;
            sb2.append(Arrays.toString(Arrays.copyOfRange(iArr, igVar2.f17338a, Math.min(iArr.length, igVar2.f17339b + 1))));
            sb2.append("\"]\n");
            f(igVar2, sb2);
        }
    }

    public boolean g(int i4, int i10, int i11, int i12) {
        if (i4 >= 0 && i11 >= 0) {
            int[] iArr = (int[]) this.f1988e;
            int length = iArr.length;
            int iMin = Math.min(length, i10);
            if (iMin - i4 == Math.min(length, i12) - i11) {
                for (int i13 = i4; i13 <= iMin; i13++) {
                    if (iArr[i13] != iArr[(i11 + i13) - i4]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f1984a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("digraph {\n");
                f((ig) this.f1989f, sb2);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public t(int[] iArr) {
        this.f1984a = 1;
        this.f1988e = iArr;
        ig igVar = new ig(-1, -1);
        this.f1989f = igVar;
        this.f1990g = igVar;
    }

    public t(w wVar) {
        this.f1984a = 0;
        this.f1985b = 1;
        this.f1988e = wVar;
        this.f1989f = wVar;
    }
}
