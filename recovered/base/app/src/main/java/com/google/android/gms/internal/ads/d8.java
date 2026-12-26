package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m7[] f7181a;

    public d8(m7... m7VarArr) {
        this.f7181a = m7VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    public final r71 a(Class cls, b51 b51Var) {
        m7 m7Var;
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        for (m7 m7Var2 : this.f7181a) {
            if (cls.isAssignableFrom(m7Var2.getClass())) {
                m7Var = (m7) cls.cast(m7Var2);
                if (!b51Var.zza(m7Var)) {
                    m7Var = null;
                }
            } else {
                m7Var = null;
            }
            if (m7Var != null) {
                int length = objArrCopyOf.length;
                int i10 = i4 + 1;
                int iD = p61.d(length, i10);
                if (iD > length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i4] = m7Var;
                i4 = i10;
            }
        }
        return v61.p(objArrCopyOf, i4);
    }

    public final d8 b(d8 d8Var) {
        return d8Var == null ? this : c(d8Var.f7181a);
    }

    public final d8 c(m7... m7VarArr) {
        int length = m7VarArr.length;
        if (length == 0) {
            return this;
        }
        String str = zr0.f15760a;
        m7[] m7VarArr2 = this.f7181a;
        int length2 = m7VarArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(m7VarArr2, length2 + length);
        System.arraycopy(m7VarArr, 0, objArrCopyOf, length2, length);
        return new d8((m7[]) objArrCopyOf);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d8.class == obj.getClass() && Arrays.equals(this.f7181a, ((d8) obj).f7181a);
    }

    public final int hashCode() {
        return Long.hashCode(-9223372036854775807L) + (Arrays.hashCode(this.f7181a) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.f7181a);
        return a4.a.j(new StringBuilder(String.valueOf(string).length() + 8), "entries=", string, "");
    }

    public d8(List list) {
        this.f7181a = (m7[]) list.toArray(new m7[0]);
    }
}
