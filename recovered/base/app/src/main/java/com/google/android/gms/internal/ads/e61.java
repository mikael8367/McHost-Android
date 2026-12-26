package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e61 extends q71 implements Serializable {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        e61 e61Var = b60.f6483a;
        Integer numValueOf = Integer.valueOf(((f50) obj).f7898p);
        e61 e61Var2 = b60.f6483a;
        return numValueOf.compareTo(Integer.valueOf(((f50) obj2).f7898p));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e61)) {
            return false;
        }
        Object obj2 = k6.f9699e;
        if (!obj2.equals(obj2)) {
            return false;
        }
        Object obj3 = p71.f11547b;
        return obj3.equals(obj3);
    }

    public final int hashCode() {
        return Objects.hash(k6.f9699e, p71.f11547b);
    }

    public final String toString() {
        String string = k6.f9699e.toString();
        return a4.a.j(new StringBuilder(string.length() + 31), "Ordering.natural().onResultOf(", string, ")");
    }
}
