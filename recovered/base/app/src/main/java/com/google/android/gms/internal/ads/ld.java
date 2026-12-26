package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f10106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public rc f10107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f10108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public fd f10109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10110g = 1;

    public static ld a(Object obj) {
        ld ldVar = new ld();
        int[] iArr = {572660336, 1963204074, 810270723, 1168973800, 12304897, -1027511958, 1433925857, 2084420925, 1937477084};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        ldVar.r();
        ldVar.f10110g = (i16 % 1937477084) ^ iQ;
        ldVar.f10104a = obj;
        return ldVar;
    }

    public static ld b(long j) {
        ld ldVar = new ld();
        int[] iArr = {269455306, 1628467785, 508432336, 1769894153, 149815616, -1737813993, 468055906, 524872353, 327254586};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        ldVar.r();
        ldVar.f10110g = (i16 % 327254586) ^ iQ;
        ldVar.f10105b = j;
        return ldVar;
    }

    public static ld c(double d10) {
        ld ldVar = new ld();
        int[] iArr = {76065818, 1629326670, 912768099, 1092092300, 784816880, -1349977414, 434065736, 1884661237, 1605908235};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        ldVar.r();
        ldVar.f10110g = (i16 % 1605908235) ^ iQ;
        ldVar.f10106c = d10;
        return ldVar;
    }

    public static ld d(rc rcVar) {
        ld ldVar = new ld();
        int[] iArr = {1143408282, 544368152, 1884037077, 79323401, 1472762119, -801477845, 201305624, 1470503465, 1402586708};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        ldVar.r();
        ldVar.f10110g = (i16 % 1402586708) ^ iQ;
        ldVar.f10107d = rcVar;
        return ldVar;
    }

    public static ld e(ArrayList arrayList) {
        ld ldVar = new ld();
        int[] iArr = {231602422, 370241669, 619070592, 319896591, 694865338, 1425770340, 39950860, 555996658, 324763920};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        ldVar.r();
        ldVar.f10110g = (i16 % 324763920) ^ iQ;
        ldVar.f10108e = arrayList;
        return ldVar;
    }

    public static ld f(fd fdVar) {
        ld ldVar = new ld();
        int[] iArr = {1315209188, 67133601, 1612794668, 612376713, 2023183116, -774012042, 5007439, 661761152, 474613996};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        ldVar.r();
        ldVar.f10110g = (i16 % 474613996) ^ iQ;
        ldVar.f10109f = fdVar;
        return ldVar;
    }

    public static ld g(Object obj) {
        if (obj instanceof Long) {
            return b(((Long) obj).longValue());
        }
        if (obj instanceof Boolean) {
            return b(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Integer) {
            return b(((Integer) obj).intValue());
        }
        if (obj instanceof Double) {
            return c(((Double) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return c(((Float) obj).floatValue());
        }
        if (obj instanceof Short) {
            return b(((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return b(((Byte) obj).byteValue());
        }
        if (obj instanceof rc) {
            return d((rc) obj);
        }
        if (obj instanceof String) {
            return d(rc.e(((String) obj).getBytes(Charset.forName(qc.a("Hn2H4l0=")))));
        }
        if (!(obj instanceof ArrayList)) {
            return a(obj);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) obj;
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(g(arrayList2.get(i4)));
        }
        return e(arrayList);
    }

    public static ld j(ld ldVar) {
        int[] iArr = {1154349542, 1365661854, 772762753, -35647458, -1399059520, 905919471, 65677639, 1759726503, 552812661};
        int i4 = 0;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int iQ = hc.q((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = i17 % 552812661;
        try {
            int i19 = ldVar.f10110g;
            int i20 = (i18 ^ iQ) + i19;
            if (i19 == 0) {
                throw null;
            }
            switch (i20) {
                case 0:
                    return new ld();
                case 1:
                    return a(ldVar.l());
                case 2:
                    return b(ldVar.m());
                case 3:
                    return d(ldVar.n());
                case 4:
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = (ArrayList) ldVar.o();
                    int size = arrayList2.size();
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        arrayList.add(j((ld) obj));
                    }
                    return e(arrayList);
                case 5:
                    return f(ldVar.p());
                case 6:
                    return c(ldVar.q());
                default:
                    throw new AssertionError(qc.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
            }
        } catch (jd e10) {
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e10);
        }
    }

    public final Object h() throws jd {
        int[] iArr = {172154289, 1050326876, 843682288, -858640882, -228026365, 881347074, 13857144, 514820752, 473891334};
        int i4 = 0;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int iQ = hc.q((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = this.f10110g;
        int i19 = ((i17 % 473891334) ^ iQ) + i18;
        if (i18 == 0) {
            throw null;
        }
        switch (i19) {
            case 0:
            case 5:
                throw new jd();
            case 1:
                return l();
            case 2:
                return Long.valueOf(m());
            case 3:
                return n().a();
            case 4:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) o();
                int size = arrayList2.size();
                while (i4 < size) {
                    Object obj = arrayList2.get(i4);
                    i4++;
                    arrayList.add(((ld) obj).h());
                }
                return arrayList;
            case 6:
                return Double.valueOf(q());
            default:
                throw new AssertionError(qc.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x01f4, code lost:
    
        if (r18.equals(java.lang.Object.class) != false) goto L150;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.Class r18) throws com.google.android.gms.internal.ads.jd {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ld.i(java.lang.Class):java.lang.Object");
    }

    public final void k(ByteArrayOutputStream byteArrayOutputStream) throws IOException, jd {
        long[] jArr = {1269833163, 1628598594, 308676977, 1629286434, 15633520, 3337700125L, 1402923307, 613197917, 297598514};
        int i4 = 0;
        long j = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        int i10 = 5;
        long j14 = jArr[5];
        long j15 = jArr[6];
        long j16 = jArr[7];
        long j17 = (((((~j) & j10) | j11) + ((j & j12) | j13)) - j14) + j15;
        long j18 = j16 % 297598514;
        int i11 = this.f10110g;
        int i12 = i11 - 1;
        if (i11 == 0) {
            throw null;
        }
        switch (i12) {
            case 0:
            case 1:
            case 5:
                throw new jd();
            case 2:
                bc1.q(m(), new ry0(byteArrayOutputStream, i10), true);
                return;
            case 3:
                byte[] bArr = n().f12374a;
                bc1.q(((long) bArr.length) * (j17 ^ j18), new ry0(byteArrayOutputStream, i10), true);
                byteArrayOutputStream.write(bArr);
                return;
            case 4:
                ArrayList arrayList = (ArrayList) o();
                bc1.q(arrayList.size(), new ry0(byteArrayOutputStream, i10), true);
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((ld) obj).k(byteArrayOutputStream);
                }
                return;
            case 6:
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(q());
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.putLong(jDoubleToRawLongBits);
                byte[] bArrArray = byteBufferAllocate.array();
                int length = bArrArray.length;
                while (i4 < length) {
                    byteArrayOutputStream.write(bArrArray[i4]);
                    i4++;
                }
                int length2 = byteBufferAllocate.array().length;
                return;
            default:
                return;
        }
    }

    public final Object l() throws jd {
        int[] iArr = {427355115, 404248040, 1318670750, 874677346, 1819730563, -970011213, 126401947, 1858504292, 235745791};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        s((iArr[7] % 235745791) ^ hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15));
        return this.f10104a;
    }

    public final long m() throws jd {
        int[] iArr = {1646478179, 763209928, 1529626135, 609321208, 1403807536, -1382063087, 25624641, 1388803074, 733327814};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        s((iArr[7] % 733327814) ^ hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15));
        return this.f10105b;
    }

    public final rc n() throws jd {
        int[] iArr = {2059344234, 1917530355, 739411611, 1399403104, 95815174, 2094390031, 51245830, 1312994984, 1140384172};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        s((iArr[7] % 1140384172) ^ hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15));
        return this.f10107d;
    }

    public final List o() throws jd {
        int[] iArr = {1435218189, 1093276829, 949583962, 1092752517, 575966040, -2054938211, 262178224, 1891252715, 1250801052};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        s((iArr[7] % 1250801052) ^ hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15));
        return this.f10108e;
    }

    public final fd p() throws jd {
        int[] iArr = {672139932, 1821026951, 1629321417, 214090246, 828986457, -1439766056, 580508860, 1579068977, 395191309};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        s((iArr[7] % 395191309) ^ hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15));
        return this.f10109f;
    }

    public final double q() throws jd {
        int[] iArr = {1714636915, 1758565445, 174653454, 1653642817, 38095532, -1976041400, 596516649, 1804289383, 846930886};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        s((iArr[7] % 846930886) ^ hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15));
        return this.f10106c;
    }

    public final void r() {
        this.f10110g = 1;
        this.f10105b = 0L;
        this.f10104a = null;
        this.f10107d = null;
        this.f10108e = null;
        this.f10109f = null;
    }

    public final void s(int i4) throws jd {
        if (i4 != this.f10110g) {
            throw new jd();
        }
    }
}
