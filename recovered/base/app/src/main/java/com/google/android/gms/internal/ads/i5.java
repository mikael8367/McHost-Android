package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i5 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8919a;

    public i5(ArrayList arrayList) {
        this.f8919a = arrayList;
        boolean z2 = false;
        if (!arrayList.isEmpty()) {
            long j = ((h5) arrayList.get(0)).f8539b;
            for (int i4 = 1; i4 < arrayList.size(); i4++) {
                if (((h5) arrayList.get(i4)).f8538a < j) {
                    z2 = true;
                    break;
                }
                j = ((h5) arrayList.get(i4)).f8539b;
            }
        }
        iz.l(!z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i5.class != obj.getClass()) {
            return false;
        }
        return this.f8919a.equals(((i5) obj).f8919a);
    }

    public final int hashCode() {
        return this.f8919a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.f8919a.toString());
    }
}
