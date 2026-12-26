package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f16038c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m6 f16039a = new m6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16040b;

    static {
        new n5(0);
    }

    public n5() {
    }

    public static void b(k5 k5Var, y6 y6Var, int i4, Object obj) throws IOException {
        if (y6Var == y6.f16151e) {
            k5Var.x(i4, 3);
            ((f5) obj).a(k5Var);
            k5Var.x(i4, 4);
            return;
        }
        k5Var.x(i4, y6Var.f16154b);
        z6 z6Var = z6.f16170a;
        switch (y6Var.ordinal()) {
            case 0:
                k5Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                k5Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                k5Var.B(((Long) obj).longValue());
                break;
            case 3:
                k5Var.B(((Long) obj).longValue());
                break;
            case 4:
                k5Var.v(((Integer) obj).intValue());
                break;
            case 5:
                k5Var.t(((Long) obj).longValue());
                break;
            case 6:
                k5Var.r(((Integer) obj).intValue());
                break;
            case 7:
                byte bBooleanValue = ((Boolean) obj).booleanValue();
                if (k5Var.f15998e == k5Var.f15997d) {
                    k5Var.j();
                }
                byte[] bArr = k5Var.f15996c;
                int i10 = k5Var.f15998e;
                bArr[i10] = bBooleanValue;
                k5Var.f15998e = i10 + 1;
                break;
            case 8:
                if (!(obj instanceof j5)) {
                    k5Var.w((String) obj);
                } else {
                    k5Var.p((j5) obj);
                }
                break;
            case 9:
                ((f5) obj).a(k5Var);
                break;
            case 10:
                f5 f5Var = (f5) obj;
                k5Var.z(f5Var.c());
                f5Var.a(k5Var);
                break;
            case 11:
                if (!(obj instanceof j5)) {
                    byte[] bArr2 = (byte[]) obj;
                    int length = bArr2.length;
                    k5Var.z(length);
                    k5Var.C(length, bArr2);
                } else {
                    k5Var.p((j5) obj);
                }
                break;
            case 12:
                k5Var.z(((Integer) obj).intValue());
                break;
            case 13:
                k5Var.v(((Integer) obj).intValue());
                break;
            case 14:
                k5Var.r(((Integer) obj).intValue());
                break;
            case 15:
                k5Var.t(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                k5Var.z((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                k5Var.B((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.f16040b) {
            return;
        }
        m6 m6Var = this.f16039a;
        int i4 = m6Var.f16028b;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj = m6Var.d(i10).f16042b;
            if (obj instanceof q5) {
                ((q5) obj).j();
            }
        }
        Iterator it = m6Var.a().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof q5) {
                ((q5) value).j();
            }
        }
        if (!m6Var.f16030d) {
            if (m6Var.f16028b > 0) {
                m6Var.d(0).f16041a.getClass();
                throw new ClassCastException();
            }
            Iterator it2 = m6Var.a().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!m6Var.f16030d) {
            m6Var.f16029c = m6Var.f16029c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(m6Var.f16029c);
            m6Var.f16032f = m6Var.f16032f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(m6Var.f16032f);
            m6Var.f16030d = true;
        }
        this.f16040b = true;
    }

    public final Object clone() {
        n5 n5Var = new n5();
        m6 m6Var = this.f16039a;
        if (m6Var.f16028b > 0) {
            m6Var.d(0).f16041a.getClass();
            throw new ClassCastException();
        }
        Iterator it = m6Var.a().iterator();
        if (!it.hasNext()) {
            return n5Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n5) {
            return this.f16039a.equals(((n5) obj).f16039a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16039a.hashCode();
    }

    public n5(int i4) {
        a();
        a();
    }
}
