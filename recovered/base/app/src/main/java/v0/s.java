package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f33965a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f33966b = new Object();

    public static final int a(long j) {
        int i4;
        if ((4294967295L & j) == 0) {
            i4 = 32;
            j >>= 32;
        } else {
            i4 = 0;
        }
        if ((65535 & j) == 0) {
            i4 += 16;
            j >>= 16;
        }
        if ((255 & j) == 0) {
            i4 += 8;
            j >>= 8;
        }
        if ((15 & j) == 0) {
            i4 += 4;
            j >>= 4;
        }
        if ((1 & j) != 0) {
            return i4;
        }
        if ((2 & j) != 0) {
            return i4 + 1;
        }
        if ((4 & j) != 0) {
            return i4 + 2;
        }
        if ((j & 8) != 0) {
            return i4 + 3;
        }
        return -1;
    }

    public static final void b(int i4, int i10) {
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException("index (" + i4 + ") is out of bound of [0, " + i10 + ')');
        }
    }

    public static final int c(int[] iArr, int i4) {
        int length = iArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            int i12 = iArr[i11];
            if (i4 > i12) {
                i10 = i11 + 1;
            } else {
                if (i4 >= i12) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static Object d(kg.a aVar, kg.c cVar) {
        g e0Var;
        if (cVar == null) {
            return aVar.invoke();
        }
        g gVar = (g) m.f33946a.l();
        if (gVar == null || (gVar instanceof c)) {
            e0Var = new e0(gVar instanceof c ? (c) gVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.invoke();
            }
            e0Var = gVar.t(cVar);
        }
        try {
            g gVarJ = e0Var.j();
            try {
                Object objInvoke = aVar.invoke();
                g.p(gVarJ);
                e0Var.c();
                return objInvoke;
            } catch (Throwable th2) {
                g.p(gVarJ);
                throw th2;
            }
        } catch (Throwable th3) {
            e0Var.c();
            throw th3;
        }
    }

    public static final void e() {
        throw new UnsupportedOperationException();
    }
}
