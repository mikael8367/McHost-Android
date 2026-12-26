package b4;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f2009d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ic.v f2011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f2012c = 0;

    public z(ic.v vVar, int i4) {
        this.f2011b = vVar;
        this.f2010a = i4;
    }

    public final int a(int i4) {
        c4.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.f2966d;
        int i10 = iA + aVarB.f2963a;
        return byteBuffer.getInt((i4 * 4) + byteBuffer.getInt(i10) + i10 + 4);
    }

    public final c4.a b() {
        ThreadLocal threadLocal = f2009d;
        c4.a aVar = (c4.a) threadLocal.get();
        if (aVar == null) {
            aVar = new c4.a();
            threadLocal.set(aVar);
        }
        c4.b bVar = (c4.b) this.f2011b.f23813b;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f2963a;
            int i10 = (this.f2010a * 4) + ((ByteBuffer) bVar.f2966d).getInt(i4) + i4 + 4;
            int i11 = ((ByteBuffer) bVar.f2966d).getInt(i10) + i10;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f2966d;
            aVar.f2966d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f2963a = i11;
                int i12 = i11 - byteBuffer.getInt(i11);
                aVar.f2964b = i12;
                aVar.f2965c = ((ByteBuffer) aVar.f2966d).getShort(i12);
                return aVar;
            }
            aVar.f2963a = 0;
            aVar.f2964b = 0;
            aVar.f2965c = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i4;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        c4.a aVarB = b();
        int iA = aVarB.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.f2966d).getInt(iA + aVarB.f2963a) : 0));
        sb2.append(", codepoints:");
        c4.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i10 = iA2 + aVarB2.f2963a;
            i4 = ((ByteBuffer) aVarB2.f2966d).getInt(((ByteBuffer) aVarB2.f2966d).getInt(i10) + i10);
        } else {
            i4 = 0;
        }
        for (int i11 = 0; i11 < i4; i11++) {
            sb2.append(Integer.toHexString(a(i11)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
