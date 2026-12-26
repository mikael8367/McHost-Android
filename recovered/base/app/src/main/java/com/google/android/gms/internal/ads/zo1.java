package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zo1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mq1 f15731a = new mq1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15732b;

    static {
        new zo1(0);
    }

    public zo1() {
    }

    public static void b(xo1 xo1Var, xq1 xq1Var, int i4, Object obj) {
        if (xq1Var == xq1.f14623d) {
            xo1Var.F(i4, 3);
            ((fp1) ((ho1) obj)).u(xo1Var);
            xo1Var.F(i4, 4);
            return;
        }
        xo1Var.F(i4, xq1Var.f14627b);
        yq1 yq1Var = yq1.f15358a;
        switch (xq1Var.ordinal()) {
            case 0:
                xo1Var.x1(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                xo1Var.u1(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                xo1Var.w1(((Long) obj).longValue());
                break;
            case 3:
                xo1Var.w1(((Long) obj).longValue());
                break;
            case 4:
                xo1Var.q1(((Integer) obj).intValue());
                break;
            case 5:
                xo1Var.x1(((Long) obj).longValue());
                break;
            case 6:
                xo1Var.u1(((Integer) obj).intValue());
                break;
            case 7:
                xo1Var.o1(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof qo1)) {
                    xo1Var.y1((String) obj);
                } else {
                    xo1Var.j1((qo1) obj);
                }
                break;
            case 9:
                ((fp1) ((ho1) obj)).u(xo1Var);
                break;
            case 10:
                xo1Var.n1((ho1) obj);
                break;
            case 11:
                if (!(obj instanceof qo1)) {
                    byte[] bArr = (byte[]) obj;
                    xo1Var.l1(bArr.length, bArr);
                } else {
                    xo1Var.j1((qo1) obj);
                }
                break;
            case 12:
                xo1Var.s1(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof hp1)) {
                    xo1Var.q1(((Integer) obj).intValue());
                } else {
                    xo1Var.q1(((hp1) obj).zza());
                }
                break;
            case 14:
                xo1Var.u1(((Integer) obj).intValue());
                break;
            case 15:
                xo1Var.x1(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                xo1Var.s1((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                xo1Var.w1((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static int c(xq1 xq1Var, int i4, Object obj) {
        int iNumberOfLeadingZeros;
        int iD;
        int iB;
        int iA;
        int iA2 = a4.a.a(i4 << 3, 9, 352) >>> 6;
        if (xq1Var == xq1.f14623d) {
            iA2 += iA2;
        }
        yq1 yq1Var = yq1.f15358a;
        Object obj2 = null;
        int iD2 = 4;
        switch (xq1Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iD2 = 8;
                return iD2 + iA2;
            case 1:
                ((Float) obj).getClass();
                return iD2 + iA2;
            case 2:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iD2 = (640 - (iNumberOfLeadingZeros * 9)) >>> 6;
                return iD2 + iA2;
            case 3:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iD2 = (640 - (iNumberOfLeadingZeros * 9)) >>> 6;
                return iD2 + iA2;
            case 4:
                iD = a4.a.d(9, ((Integer) obj).intValue(), 640);
                iD2 = iD >>> 6;
                return iD2 + iA2;
            case 5:
                ((Long) obj).getClass();
                iD2 = 8;
                return iD2 + iA2;
            case 6:
                ((Integer) obj).getClass();
                return iD2 + iA2;
            case 7:
                ((Boolean) obj).getClass();
                iD2 = 1;
                return iD2 + iA2;
            case 8:
                if (obj instanceof qo1) {
                    iB = ((qo1) obj).f();
                    iA = a4.a.a(iB, 9, 352);
                } else {
                    iB = wq1.b((String) obj);
                    iA = a4.a.a(iB, 9, 352);
                }
                iD2 = (iA >>> 6) + iB;
                return iD2 + iA2;
            case 9:
                iD2 = ((fp1) ((ho1) obj)).d(null);
                return iD2 + iA2;
            case 10:
                if (obj instanceof op1) {
                    obj2.getClass();
                    throw null;
                }
                iB = ((fp1) ((ho1) obj)).d(null);
                iA = a4.a.a(iB, 9, 352);
                iD2 = (iA >>> 6) + iB;
                return iD2 + iA2;
            case 11:
                if (obj instanceof qo1) {
                    iB = ((qo1) obj).f();
                    iA = a4.a.a(iB, 9, 352);
                } else {
                    iB = ((byte[]) obj).length;
                    iA = a4.a.a(iB, 9, 352);
                }
                iD2 = (iA >>> 6) + iB;
                return iD2 + iA2;
            case 12:
                iD2 = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return iD2 + iA2;
            case 13:
                iD = obj instanceof hp1 ? a4.a.d(9, ((hp1) obj).zza(), 640) : a4.a.d(9, ((Integer) obj).intValue(), 640);
                iD2 = iD >>> 6;
                return iD2 + iA2;
            case 14:
                ((Integer) obj).getClass();
                return iD2 + iA2;
            case 15:
                ((Long) obj).getClass();
                iD2 = 8;
                return iD2 + iA2;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iD = a4.a.a((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352);
                iD2 = iD >>> 6;
                return iD2 + iA2;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iD = a4.a.d(9, (jLongValue >> 63) ^ (jLongValue + jLongValue), 640);
                iD2 = iD >>> 6;
                return iD2 + iA2;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public final void a() {
        if (this.f15732b) {
            return;
        }
        mq1 mq1Var = this.f15731a;
        mq1Var.d();
        if (mq1Var.f10675b > 0) {
            mq1Var.a();
            throw null;
        }
        if (!mq1Var.f10676c) {
            mq1Var.d();
            Object[] objArr = mq1Var.f10674a;
            if (objArr != null && mq1Var.f10675b > 0) {
                throw s.f0.k(objArr[0]);
            }
            mq1Var.f10676c = true;
        }
        this.f15732b = true;
    }

    public final Object clone() {
        zo1 zo1Var = new zo1();
        mq1 mq1Var = this.f15731a;
        mq1Var.d();
        if (mq1Var.f10675b <= 0) {
            return zo1Var;
        }
        mq1Var.a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo1)) {
            return false;
        }
        mq1 mq1Var = ((zo1) obj).f15731a;
        mq1 mq1Var2 = this.f15731a;
        mq1Var2.d();
        int i4 = mq1Var2.f10675b;
        mq1Var.d();
        if (i4 != mq1Var.f10675b || !mq1Var2.keySet().equals(mq1Var.keySet())) {
            return false;
        }
        for (Map.Entry entry : (androidx.datastore.preferences.protobuf.c1) mq1Var2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            mq1Var.get(key);
            if (value != null) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f15731a.hashCode();
    }

    public zo1(int i4) {
        a();
        a();
    }
}
