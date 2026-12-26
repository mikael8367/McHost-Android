package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l61 extends n61 {
    public static final n61 f(int i4) {
        if (i4 < 0) {
            return n61.f10795b;
        }
        return i4 > 0 ? n61.f10796c : n61.f10794a;
    }

    @Override // com.google.android.gms.internal.ads.n61
    public final n61 a(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.n61
    public final n61 b(int i4, int i10) {
        return f(Integer.compare(i4, i10));
    }

    @Override // com.google.android.gms.internal.ads.n61
    public final n61 c(boolean z2, boolean z8) {
        return f(Boolean.compare(z8, z2));
    }

    @Override // com.google.android.gms.internal.ads.n61
    public final n61 d(boolean z2, boolean z8) {
        return f(Boolean.compare(z2, z8));
    }

    @Override // com.google.android.gms.internal.ads.n61
    public final int e() {
        return 0;
    }
}
