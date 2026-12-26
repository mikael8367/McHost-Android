package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c51 implements Serializable, b51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6793a;

    public final boolean equals(Object obj) {
        if (obj instanceof c51) {
            return this.f6793a.equals(((c51) obj).f6793a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6793a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        boolean z2 = true;
        for (Object obj : this.f6793a) {
            if (!z2) {
                sb2.append(',');
            }
            sb2.append(obj);
            z2 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.b51
    public final boolean zza(Object obj) {
        int i4 = 0;
        while (true) {
            List list = this.f6793a;
            if (i4 >= list.size()) {
                return true;
            }
            if (!((b51) list.get(i4)).zza(obj)) {
                return false;
            }
            i4++;
        }
    }
}
