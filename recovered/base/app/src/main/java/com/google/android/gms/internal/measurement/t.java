package com.google.android.gms.internal.measurement;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17647a;

    public /* synthetic */ t(int i4) {
        this.f17647a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17647a) {
            case 0:
                int iA = com.google.android.gms.internal.ads.hc.a(obj);
                int iA2 = com.google.android.gms.internal.ads.hc.a(obj2);
                if (iA != iA2) {
                    return t.f.a(iA, iA2);
                }
                int iD = t.f.d(iA);
                if (iD == 0) {
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (iD == 1) {
                    return ((String) obj).compareTo((String) obj2);
                }
                if (iD == 2) {
                    return ((Long) obj).compareTo((Long) obj2);
                }
                if (iD == 3) {
                    return ((Double) obj).compareTo((Double) obj2);
                }
                throw null;
            default:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        }
    }
}
