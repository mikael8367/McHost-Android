package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f18149c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3 f18150a = new e3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18151b;

    static {
        new y1(0);
    }

    public y1() {
    }

    public static void b(u1 u1Var, u3 u3Var, int i4, Object obj) throws androidx.datastore.preferences.protobuf.l {
        if (u3Var == u3.f18113d) {
            u1Var.A(i4, 3);
            ((o1) obj).a(u1Var);
            u1Var.A(i4, 4);
            return;
        }
        u1Var.A(i4, u3Var.f18117b);
        v3 v3Var = v3.f18123a;
        switch (u3Var.ordinal()) {
            case 0:
                u1Var.w(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                u1Var.u(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                u1Var.E(((Long) obj).longValue());
                break;
            case 3:
                u1Var.E(((Long) obj).longValue());
                break;
            case 4:
                u1Var.y(((Integer) obj).intValue());
                break;
            case 5:
                u1Var.w(((Long) obj).longValue());
                break;
            case 6:
                u1Var.u(((Integer) obj).intValue());
                break;
            case 7:
                u1Var.r(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof s1)) {
                    u1Var.z((String) obj);
                } else {
                    s1 s1Var = (s1) obj;
                    u1Var.C(s1Var.e());
                    s1Var.g(u1Var);
                }
                break;
            case 9:
                ((o1) obj).a(u1Var);
                break;
            case 10:
                o1 o1Var = (o1) obj;
                u1Var.C(o1Var.d());
                o1Var.a(u1Var);
                break;
            case 11:
                if (!(obj instanceof s1)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    u1Var.C(length);
                    u1Var.s(bArr, 0, length);
                } else {
                    s1 s1Var2 = (s1) obj;
                    u1Var.C(s1Var2.e());
                    s1Var2.g(u1Var);
                }
                break;
            case 12:
                u1Var.C(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof e2)) {
                    u1Var.y(((Integer) obj).intValue());
                } else {
                    u1Var.y(((e2) obj).zza());
                }
                break;
            case 14:
                u1Var.u(((Integer) obj).intValue());
                break;
            case 15:
                u1Var.w(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                u1Var.C((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                u1Var.E((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.f18151b) {
            return;
        }
        e3 e3Var = this.f18150a;
        int i4 = e3Var.f17982b;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj = e3Var.d(i10).f17990b;
            if (obj instanceof c2) {
                ((c2) obj).p();
            }
        }
        Iterator it = e3Var.a().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof c2) {
                ((c2) value).p();
            }
        }
        if (!e3Var.f17984d) {
            if (e3Var.f17982b > 0) {
                e3Var.d(0).f17989a.getClass();
                throw new ClassCastException();
            }
            Iterator it2 = e3Var.a().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!e3Var.f17984d) {
            e3Var.f17983c = e3Var.f17983c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(e3Var.f17983c);
            e3Var.f17986f = e3Var.f17986f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(e3Var.f17986f);
            e3Var.f17984d = true;
        }
        this.f18151b = true;
    }

    public final Object clone() {
        y1 y1Var = new y1();
        e3 e3Var = this.f18150a;
        if (e3Var.f17982b > 0) {
            e3Var.d(0).f17989a.getClass();
            throw new ClassCastException();
        }
        Iterator it = e3Var.a().iterator();
        if (!it.hasNext()) {
            return y1Var;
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
        if (obj instanceof y1) {
            return this.f18150a.equals(((y1) obj).f18150a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18150a.hashCode();
    }

    public y1(int i4) {
        a();
        a();
    }
}
