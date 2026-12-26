package q;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f30078a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f30079b = new Object();

    public static final void a(v vVar) {
        int i4 = vVar.f30123d;
        int[] iArr = vVar.f30121b;
        Object[] objArr = vVar.f30122c;
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            Object obj = objArr[i11];
            if (obj != f30079b) {
                if (i11 != i10) {
                    iArr[i10] = iArr[i11];
                    objArr[i10] = obj;
                    objArr[i11] = null;
                }
                i10++;
            }
        }
        vVar.f30120a = false;
        vVar.f30123d = i10;
    }

    public static final void b(f fVar, int i4) {
        fVar.f30068a = new int[i4];
        fVar.f30069b = new Object[i4];
    }

    public static final int c(f fVar, Object obj, int i4) {
        int i10 = fVar.f30070c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int iA = r.a.a(i10, i4, fVar.f30068a);
            if (iA < 0 || kotlin.jvm.internal.m.a(obj, fVar.f30069b[iA])) {
                return iA;
            }
            int i11 = iA + 1;
            while (i11 < i10 && fVar.f30068a[i11] == i4) {
                if (kotlin.jvm.internal.m.a(obj, fVar.f30069b[i11])) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = iA - 1; i12 >= 0 && fVar.f30068a[i12] == i4; i12--) {
                if (kotlin.jvm.internal.m.a(obj, fVar.f30069b[i12])) {
                    return i12;
                }
            }
            return ~i11;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
