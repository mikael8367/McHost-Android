package yh;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f36702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k0[] f36703b;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f36702a = concurrentHashMap;
        concurrentHashMap.put(b.C, new ci.e(5));
        concurrentHashMap.put(a0.D, new ci.e(14));
        concurrentHashMap.put(b0.f36671d, new ci.e(15));
        concurrentHashMap.put(j.f36712a, new ci.e(16));
        concurrentHashMap.put(q.f36746d, new ci.e(17));
        concurrentHashMap.put(p.f36739d, new ci.e(18));
        concurrentHashMap.put(c0.f36678f, new ci.e(6));
        concurrentHashMap.put(x.f36778d, new ci.e(7));
        concurrentHashMap.put(y.f36786e, new ci.e(8));
        concurrentHashMap.put(y.f36787f, new ci.e(9));
        concurrentHashMap.put(y.C, new ci.e(10));
        concurrentHashMap.put(z.f36789e, new ci.e(11));
        concurrentHashMap.put(y.D, new ci.e(12));
        concurrentHashMap.put(o.f36733d, new ci.e(13));
        f36703b = new k0[0];
    }

    public static void a(k0 k0Var, byte[] bArr, int i4, int i10, boolean z2) throws ZipException {
        try {
            if (z2) {
                k0Var.d(bArr, i4, i10);
            } else {
                k0Var.h(bArr, i4, i10);
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ((ZipException) new ZipException("Failed to parse corrupt ZIP extra field of type " + Integer.toHexString(k0Var.b().f36774a)).initCause(e10));
        }
    }

    public static k0[] b(byte[] bArr, boolean z2, f fVar) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i4 = 0;
        while (i4 <= length - 4) {
            v0 v0Var = new v0(bArr, i4);
            int i10 = i4 + 4;
            int i11 = new v0(bArr, i4 + 2).f36774a;
            if (i10 + i11 > length) {
                k0 k0VarB = fVar.b(i4, length - i4, i11, z2, bArr);
                if (k0VarB == null) {
                    break;
                }
                arrayList.add(k0VarB);
                break;
            }
            byte[] bArr2 = bArr;
            boolean z8 = z2;
            f fVar2 = fVar;
            try {
                k0 k0VarC = fVar2.c(v0Var);
                Objects.requireNonNull(k0VarC, "createExtraField must not return null");
                k0 k0VarA = fVar2.a(k0VarC, bArr2, i10, i11, z8);
                Objects.requireNonNull(k0VarA, "fill must not return null");
                arrayList.add(k0VarA);
                i4 += i11 + 4;
                fVar = fVar2;
                z2 = z8;
                bArr = bArr2;
            } catch (IllegalAccessException | InstantiationException e10) {
                throw ((ZipException) new ZipException(e10.getMessage()).initCause(e10));
            }
        }
        return (k0[]) arrayList.toArray(f36703b);
    }
}
