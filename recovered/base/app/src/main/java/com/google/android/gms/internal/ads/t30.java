package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t30 implements k30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z7.b0 f13086b = u7.k.C.f33314h.g();

    public t30(Context context) {
        this.f13085a = context;
    }

    @Override // com.google.android.gms.internal.ads.k30
    public final void a(HashMap map) {
        String str;
        if (map.isEmpty() || (str = (String) map.get("gad_idless")) == null) {
            return;
        }
        boolean z2 = Boolean.parseBoolean(str);
        this.f13086b.s(z2);
        if (z2) {
            f9.f.t(this.f13085a);
        }
    }
}
