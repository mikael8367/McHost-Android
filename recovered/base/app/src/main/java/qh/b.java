package qh;

import cf.l3;
import hb.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.x;
import p2.l;
import ph.b0;
import ph.e0;
import ph.h;
import ph.y;
import sg.k;
import sg.r;
import wf.m;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f31184a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c10);
    }

    public static final LinkedHashMap b(ArrayList arrayList) {
        String str = y.f30042b;
        y yVarM = kj.e.m("/");
        LinkedHashMap linkedHashMapR0 = z.r0(new vf.g(yVarM, new f(yVarM)));
        for (f fVar : m.H0(arrayList, new a2.f(9))) {
            if (((f) linkedHashMapR0.put(fVar.f31197a, fVar)) == null) {
                while (true) {
                    y yVar = fVar.f31197a;
                    y yVarB = yVar.b();
                    if (yVarB == null) {
                        break;
                    }
                    f fVar2 = (f) linkedHashMapR0.get(yVarB);
                    if (fVar2 != null) {
                        fVar2.f31204h.add(yVar);
                        break;
                    }
                    f fVar3 = new f(yVarB);
                    linkedHashMapR0.put(yVarB, fVar3);
                    fVar3.f31204h.add(yVar);
                    fVar = fVar3;
                }
            }
        }
        return linkedHashMapR0;
    }

    public static final String c(int i4) {
        l3.i(16);
        String string = Integer.toString(i4, 16);
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return "0x".concat(string);
    }

    public static final f d(b0 b0Var) throws IOException {
        Long lValueOf;
        int iQ = b0Var.Q();
        if (iQ != 33639248) {
            throw new IOException("bad zip: expected " + c(33639248) + " but was " + c(iQ));
        }
        b0Var.skip(4L);
        short sL0 = b0Var.l0();
        int i4 = sL0 & 65535;
        if ((sL0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i4));
        }
        int iL0 = b0Var.l0() & 65535;
        short sL1 = b0Var.l0();
        int i10 = sL1 & 65535;
        short sL2 = b0Var.l0();
        int i11 = sL2 & 65535;
        if (i10 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i11 >> 9) & 127) + 1980, ((i11 >> 5) & 15) - 1, sL2 & 31, (i10 >> 11) & 31, (i10 >> 5) & 63, (sL1 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l10 = lValueOf;
        b0Var.Q();
        kotlin.jvm.internal.b0 b0Var2 = new kotlin.jvm.internal.b0();
        b0Var2.f26124a = ((long) b0Var.Q()) & 4294967295L;
        kotlin.jvm.internal.b0 b0Var3 = new kotlin.jvm.internal.b0();
        b0Var3.f26124a = ((long) b0Var.Q()) & 4294967295L;
        int iL1 = b0Var.l0() & 65535;
        int iL2 = b0Var.l0() & 65535;
        int iL3 = b0Var.l0() & 65535;
        b0Var.skip(8L);
        kotlin.jvm.internal.b0 b0Var4 = new kotlin.jvm.internal.b0();
        b0Var4.f26124a = ((long) b0Var.Q()) & 4294967295L;
        String strM0 = b0Var.m0(iL1);
        if (k.f0(strM0, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j = b0Var3.f26124a == 4294967295L ? 8 : 0L;
        if (b0Var2.f26124a == 4294967295L) {
            j += (long) 8;
        }
        if (b0Var4.f26124a == 4294967295L) {
            j += (long) 8;
        }
        x xVar = new x();
        e(b0Var, iL2, new g(xVar, j, b0Var3, b0Var, b0Var2, b0Var4));
        if (j > 0 && !xVar.f26132a) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strM1 = b0Var.m0(iL3);
        String str = y.f30042b;
        return new f(kj.e.m("/").d(strM0), r.P(strM0, "/", false), strM1, b0Var2.f26124a, b0Var3.f26124a, iL0, l10, b0Var4.f26124a);
    }

    public static final void e(b0 b0Var, int i4, kg.e eVar) throws IOException {
        h hVar = b0Var.f29968b;
        long j = i4;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iL0 = b0Var.l0() & 65535;
            long jL0 = ((long) b0Var.l0()) & 65535;
            long j10 = j - ((long) 4);
            if (j10 < jL0) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            b0Var.d0(jL0);
            long j11 = hVar.f30003b;
            eVar.invoke(Integer.valueOf(iL0), Long.valueOf(jL0));
            long j12 = (hVar.f30003b + jL0) - j11;
            if (j12 < 0) {
                throw new IOException(l.c.e(iL0, "unsupported zip: too many bytes processed for "));
            }
            if (j12 > 0) {
                hVar.skip(j12);
            }
            j = j10 - jL0;
        }
    }

    public static final v f(b0 b0Var, v vVar) throws IOException {
        c0 c0Var = new c0();
        c0Var.f26126a = vVar != null ? (Long) vVar.f23351g : null;
        c0 c0Var2 = new c0();
        c0 c0Var3 = new c0();
        int iQ = b0Var.Q();
        if (iQ != 67324752) {
            throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(iQ));
        }
        b0Var.skip(2L);
        short sL0 = b0Var.l0();
        int i4 = sL0 & 65535;
        if ((sL0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i4));
        }
        b0Var.skip(18L);
        long jL0 = ((long) b0Var.l0()) & 65535;
        int iL0 = b0Var.l0() & 65535;
        b0Var.skip(jL0);
        if (vVar == null) {
            b0Var.skip(iL0);
            return null;
        }
        e(b0Var, iL0, new l(b0Var, c0Var, c0Var2, c0Var3));
        return new v(vVar.f23346b, vVar.f23347c, null, (Long) vVar.f23349e, (Long) c0Var3.f26126a, (Long) c0Var.f26126a, (Long) c0Var2.f26126a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public static final int g(e0 e0Var, int i4) {
        int i10;
        int[] iArr = e0Var.f29994f;
        int i11 = i4 + 1;
        int length = e0Var.f29993e.length;
        kotlin.jvm.internal.m.f(iArr, "<this>");
        int i12 = length - 1;
        int i13 = 0;
        while (i13 <= i12) {
            i10 = (i13 + i12) >>> 1;
            int i14 = iArr[i10];
            if (i14 < i11) {
                i13 = i10 + 1;
            } else {
                if (i14 <= i11) {
                    if (i10 >= 0) {
                        return i10;
                    }
                    return ~i10;
                }
                i12 = i10 - 1;
            }
        }
        i10 = (-i13) - 1;
        if (i10 >= 0) {
            return i10;
        }
        return ~i10;
    }
}
