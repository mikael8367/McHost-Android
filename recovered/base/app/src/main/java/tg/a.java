package tg;

import cf.ii;
import cf.l3;
import cf.th;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f33001b = new g(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f33002c = th.u(4611686018427387903L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f33003d = th.u(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33004a;

    public static final long a(long j, long j10) {
        long j11 = 1000000;
        long j12 = j10 / j11;
        long jB = th.b(j, j12);
        if (-4611686018426L > jB || jB >= 4611686018427L) {
            return th.u(jB);
        }
        return th.v((jB * j11) + (j10 - (j12 * j11)));
    }

    public static final void b(StringBuilder sb2, int i4, int i10, int i11, String str, boolean z2) {
        sb2.append(i4);
        if (i10 != 0) {
            sb2.append('.');
            String strZ0 = k.z0(i11, String.valueOf(i10));
            int i12 = -1;
            int length = strZ0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i13 = length - 1;
                    if (strZ0.charAt(length) != '0') {
                        i12 = length;
                        break;
                    } else if (i13 < 0) {
                        break;
                    } else {
                        length = i13;
                    }
                }
            }
            int i14 = i12 + 1;
            if (z2 || i14 >= 3) {
                sb2.append((CharSequence) strZ0, 0, ((i12 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strZ0, 0, i14);
            }
        }
        sb2.append(str);
    }

    public static int c(long j, long j10) {
        long j11 = j ^ j10;
        if (j11 >= 0 && (((int) j11) & 1) != 0) {
            int i4 = (((int) j) & 1) - (((int) j10) & 1);
            return j < 0 ? -i4 : i4;
        }
        if (j < j10) {
            return -1;
        }
        return j == j10 ? 0 : 1;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || e(j)) ? h(j, c.MILLISECONDS) : j >> 1;
    }

    public static final boolean e(long j) {
        return j == f33002c || j == f33003d;
    }

    public static final long f(long j, long j10) {
        int i4 = ((int) j) & 1;
        if (i4 != (((int) j10) & 1)) {
            return i4 == 1 ? a(j >> 1, j10 >> 1) : a(j10 >> 1, j >> 1);
        }
        if (i4 == 0) {
            long j11 = (j >> 1) + (j10 >> 1);
            return (-4611686018426999999L > j11 || j11 >= 4611686018427000000L) ? th.u(j11 / ((long) 1000000)) : th.v(j11);
        }
        long jB = th.b(j >> 1, j10 >> 1);
        if (jB == 9223372036854759646L) {
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (jB == 4611686018427387903L || jB == -4611686018427387903L) {
            return th.u(jB);
        }
        return (-4611686018426L > jB || jB >= 4611686018427L) ? th.u(l3.o(jB, -4611686018427387903L, 4611686018427387903L)) : th.v(jB * ((long) 1000000));
    }

    public static final double g(long j, c unit) {
        m.f(unit, "unit");
        if (j == f33002c) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == f33003d) {
            return Double.NEGATIVE_INFINITY;
        }
        double d10 = j >> 1;
        c sourceUnit = (((int) j) & 1) == 0 ? c.NANOSECONDS : c.MILLISECONDS;
        m.f(sourceUnit, "sourceUnit");
        TimeUnit timeUnit = unit.f33011a;
        TimeUnit timeUnit2 = sourceUnit.f33011a;
        long jConvert = timeUnit.convert(1L, timeUnit2);
        return jConvert > 0 ? d10 * jConvert : d10 / timeUnit2.convert(1L, timeUnit);
    }

    public static final long h(long j, c unit) {
        m.f(unit, "unit");
        if (j == f33002c) {
            return Long.MAX_VALUE;
        }
        if (j == f33003d) {
            return Long.MIN_VALUE;
        }
        return ii.g(j >> 1, (((int) j) & 1) == 0 ? c.NANOSECONDS : c.MILLISECONDS, unit);
    }

    public static String i(long j) {
        int i4;
        if (j == 0) {
            return "0s";
        }
        if (j == f33002c) {
            return "Infinity";
        }
        if (j == f33003d) {
            return "-Infinity";
        }
        int i10 = 0;
        boolean z2 = j < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z2) {
            sb2.append('-');
        }
        long j10 = j < 0 ? j(j) : j;
        long jH = h(j10, c.DAYS);
        int iH = e(j10) ? 0 : (int) (h(j10, c.HOURS) % ((long) 24));
        int iH2 = e(j10) ? 0 : (int) (h(j10, c.MINUTES) % ((long) 60));
        int iH3 = e(j10) ? 0 : (int) (h(j10, c.SECONDS) % ((long) 60));
        if (e(j10)) {
            i4 = 0;
        } else {
            i4 = (int) ((((int) j10) & 1) == 1 ? ((j10 >> 1) % ((long) 1000)) * ((long) 1000000) : (j10 >> 1) % ((long) 1000000000));
        }
        int i11 = i4;
        boolean z8 = jH != 0;
        boolean z10 = iH != 0;
        boolean z11 = iH2 != 0;
        boolean z12 = (iH3 == 0 && i11 == 0) ? false : true;
        if (z8) {
            sb2.append(jH);
            sb2.append('d');
            i10 = 1;
        }
        if (z10 || (z8 && (z11 || z12))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iH);
            sb2.append('h');
            i10 = i12;
        }
        if (z11 || (z12 && (z10 || z8))) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iH2);
            sb2.append('m');
            i10 = i13;
        }
        if (z12) {
            int i14 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iH3 != 0 || z8 || z10 || z11) {
                b(sb2, iH3, i11, 9, "s", false);
            } else if (i11 >= 1000000) {
                b(sb2, i11 / 1000000, i11 % 1000000, 6, "ms", false);
            } else if (i11 >= 1000) {
                b(sb2, i11 / 1000, i11 % 1000, 3, "us", false);
            } else {
                sb2.append(i11);
                sb2.append("ns");
            }
            i10 = i14;
        }
        if (z2 && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long j(long j) {
        long j10 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i4 = b.f33005a;
        return j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.f33004a, ((a) obj).f33004a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f33004a == ((a) obj).f33004a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33004a);
    }

    public final String toString() {
        return i(this.f33004a);
    }
}
