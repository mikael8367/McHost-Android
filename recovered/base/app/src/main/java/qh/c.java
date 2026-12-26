package qh;

import cf.th;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.jvm.internal.m;
import ph.h;
import ph.k;
import ph.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f31185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f31186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f31187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f31188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f31189e;

    static {
        k kVar = k.f30008d;
        f31185a = kj.d.i("/");
        f31186b = kj.d.i("\\");
        f31187c = kj.d.i("/\\");
        f31188d = kj.d.i(".");
        f31189e = kj.d.i("..");
    }

    public static final int a(y yVar) {
        k kVar = yVar.f30043a;
        if (kVar.d() != 0) {
            if (kVar.i(0) != 47) {
                if (kVar.i(0) == 92) {
                    if (kVar.d() > 2 && kVar.i(1) == 92) {
                        k other = f31186b;
                        m.f(other, "other");
                        int iF = kVar.f(2, other.h());
                        return iF == -1 ? kVar.d() : iF;
                    }
                } else if (kVar.d() > 2 && kVar.i(1) == 58 && kVar.i(2) == 92) {
                    char cI = (char) kVar.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final y b(y yVar, y child, boolean z2) {
        m.f(child, "child");
        if (a(child) != -1 || child.f() != null) {
            return child;
        }
        k kVarC = c(yVar);
        if (kVarC == null && (kVarC = c(child)) == null) {
            kVarC = f(y.f30042b);
        }
        h hVar = new h();
        hVar.y0(yVar.f30043a);
        if (hVar.f30003b > 0) {
            hVar.y0(kVarC);
        }
        hVar.y0(child.f30043a);
        return d(hVar, z2);
    }

    public static final k c(y yVar) {
        k kVar = yVar.f30043a;
        k kVar2 = f31185a;
        if (k.g(kVar, kVar2) != -1) {
            return kVar2;
        }
        k kVar3 = yVar.f30043a;
        k kVar4 = f31186b;
        if (k.g(kVar3, kVar4) != -1) {
            return kVar4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011b A[EDGE_INSN: B:101:0x011b->B:84:0x011b BREAK  A[LOOP:1: B:53:0x00ab->B:116:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0124  */
    /* JADX WARN: Code duplicated, block: B:91:0x0139  */
    public static final y d(h hVar, boolean z2) throws EOFException {
        k kVar;
        long j;
        char cN0;
        boolean z8;
        ArrayList arrayList;
        boolean zM0;
        k kVar2;
        int size;
        int i4;
        long jP0;
        k kVarL;
        k kVar3;
        h hVar2 = new h();
        k kVarE = null;
        int i10 = 0;
        while (true) {
            if (!hVar.q0(0L, f31185a)) {
                kVar = f31186b;
                if (!hVar.q0(0L, kVar)) {
                    break;
                }
            }
            byte b10 = hVar.readByte();
            if (kVarE == null) {
                kVarE = e(b10);
            }
            i10++;
        }
        boolean z10 = i10 >= 2 && m.a(kVarE, kVar);
        k kVar4 = f31187c;
        if (z10) {
            m.c(kVarE);
            hVar2.y0(kVarE);
            hVar2.y0(kVarE);
        } else {
            if (i10 <= 0) {
                long jP1 = hVar.p0(kVar4);
                if (kVarE == null) {
                    kVarE = jP1 == -1 ? f(y.f30042b) : e(hVar.n0(jP1));
                }
                if (m.a(kVarE, kVar) && hVar.f30003b >= 2) {
                    j = -1;
                    if (hVar.n0(1L) == 58 && (('a' <= (cN0 = (char) hVar.n0(0L)) && cN0 < '{') || ('A' <= cN0 && cN0 < '['))) {
                        if (jP1 == 2) {
                            hVar2.Y(3L, hVar);
                        } else {
                            hVar2.Y(2L, hVar);
                        }
                    }
                }
                if (hVar2.f30003b > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zM0 = hVar.m0();
                    kVar2 = f31188d;
                    if (!zM0) {
                        break;
                    }
                    jP0 = hVar.p0(kVar4);
                    if (jP0 == j) {
                        kVarL = hVar.l(hVar.f30003b);
                    } else {
                        kVarL = hVar.l(jP0);
                        hVar.readByte();
                    }
                    kVar3 = f31189e;
                    if (m.a(kVarL, kVar3)) {
                        if (z8 || !arrayList.isEmpty()) {
                            if (z2 || (!z8 && (arrayList.isEmpty() || m.a(wf.m.t0(arrayList), kVar3)))) {
                                arrayList.add(kVarL);
                            } else if (!z10 || arrayList.size() != 1) {
                                if (!arrayList.isEmpty()) {
                                    arrayList.remove(th.B(arrayList));
                                }
                            }
                        }
                    } else if (m.a(kVarL, kVar2) && !m.a(kVarL, k.f30008d)) {
                        arrayList.add(kVarL);
                    }
                }
                size = arrayList.size();
                for (i4 = 0; i4 < size; i4++) {
                    if (i4 > 0) {
                        hVar2.y0(kVarE);
                    }
                    hVar2.y0((k) arrayList.get(i4));
                }
                if (hVar2.f30003b == 0) {
                    hVar2.y0(kVar2);
                }
                return new y(hVar2.l(hVar2.f30003b));
            }
            m.c(kVarE);
            hVar2.y0(kVarE);
        }
        j = -1;
        if (hVar2.f30003b > 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zM0 = hVar.m0();
            kVar2 = f31188d;
            if (!zM0) {
                break;
                break;
            }
            jP0 = hVar.p0(kVar4);
            if (jP0 == j) {
                kVarL = hVar.l(hVar.f30003b);
            } else {
                kVarL = hVar.l(jP0);
                hVar.readByte();
            }
            kVar3 = f31189e;
            if (m.a(kVarL, kVar3)) {
                if (z8) {
                }
                if (z2) {
                }
                arrayList.add(kVarL);
            } else if (m.a(kVarL, kVar2)) {
            }
        }
        size = arrayList.size();
        while (i4 < size) {
            if (i4 > 0) {
                hVar2.y0(kVarE);
            }
            hVar2.y0((k) arrayList.get(i4));
        }
        if (hVar2.f30003b == 0) {
            hVar2.y0(kVar2);
        }
        return new y(hVar2.l(hVar2.f30003b));
    }

    public static final k e(byte b10) {
        if (b10 == 47) {
            return f31185a;
        }
        if (b10 == 92) {
            return f31186b;
        }
        throw new IllegalArgumentException(l.c.e(b10, "not a directory separator: "));
    }

    public static final k f(String str) {
        if (m.a(str, "/")) {
            return f31185a;
        }
        if (m.a(str, "\\")) {
            return f31186b;
        }
        throw new IllegalArgumentException(l.c.h("not a directory separator: ", str));
    }
}
