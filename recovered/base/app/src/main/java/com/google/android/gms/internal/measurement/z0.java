package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f17840c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m2 f17841a = new m2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17842b;

    static {
        new z0(0);
    }

    public z0() {
    }

    public static void b(w0 w0Var, y2 y2Var, int i4, Object obj) {
        if (y2Var == y2.f17813d) {
            w0Var.r(i4, 3);
            ((f1) ((l0) obj)).f(w0Var);
            w0Var.r(i4, 4);
            return;
        }
        w0Var.r(i4, y2Var.f17817b);
        z2 z2Var = z2.f17844a;
        switch (y2Var.ordinal()) {
            case 0:
                w0Var.I(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                w0Var.G(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                w0Var.H(((Long) obj).longValue());
                break;
            case 3:
                w0Var.H(((Long) obj).longValue());
                break;
            case 4:
                w0Var.E(((Integer) obj).intValue());
                break;
            case 5:
                w0Var.I(((Long) obj).longValue());
                break;
            case 6:
                w0Var.G(((Integer) obj).intValue());
                break;
            case 7:
                w0Var.D(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof r0)) {
                    w0Var.J((String) obj);
                } else {
                    w0Var.A((r0) obj);
                }
                break;
            case 9:
                ((f1) ((l0) obj)).f(w0Var);
                break;
            case 10:
                w0Var.C((l0) obj);
                break;
            case 11:
                if (!(obj instanceof r0)) {
                    byte[] bArr = (byte[]) obj;
                    w0Var.B(bArr.length, bArr);
                } else {
                    w0Var.A((r0) obj);
                }
                break;
            case 12:
                w0Var.F(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof h1)) {
                    w0Var.E(((Integer) obj).intValue());
                } else {
                    w0Var.E(((h1) obj).zza());
                }
                break;
            case 14:
                w0Var.G(((Integer) obj).intValue());
                break;
            case 15:
                w0Var.I(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                w0Var.F((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                w0Var.H((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.f17842b) {
            return;
        }
        m2 m2Var = this.f17841a;
        int i4 = m2Var.f17446b;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj = m2Var.a(i10).f17473b;
            if (obj instanceof f1) {
                f1 f1Var = (f1) obj;
                h2.f17271c.a(f1Var.getClass()).a(f1Var);
                f1Var.h();
            }
        }
        Iterator it = m2Var.c().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof f1) {
                f1 f1Var2 = (f1) value;
                h2.f17271c.a(f1Var2.getClass()).a(f1Var2);
                f1Var2.h();
            }
        }
        if (!m2Var.f17448d) {
            if (m2Var.f17446b > 0) {
                m2Var.a(0).f17472a.getClass();
                throw new ClassCastException();
            }
            Iterator it2 = m2Var.c().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!m2Var.f17448d) {
            m2Var.f17447c = m2Var.f17447c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(m2Var.f17447c);
            m2Var.f17450f = m2Var.f17450f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(m2Var.f17450f);
            m2Var.f17448d = true;
        }
        this.f17842b = true;
    }

    public final Object clone() {
        z0 z0Var = new z0();
        m2 m2Var = this.f17841a;
        if (m2Var.f17446b > 0) {
            m2Var.a(0).f17472a.getClass();
            throw new ClassCastException();
        }
        Iterator it = m2Var.c().iterator();
        if (!it.hasNext()) {
            return z0Var;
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
        if (obj instanceof z0) {
            return this.f17841a.equals(((z0) obj).f17841a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17841a.hashCode();
    }

    public z0(int i4) {
        a();
        a();
    }
}
