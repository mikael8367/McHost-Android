package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e80 extends xo1 implements kp {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f7590b;

    public e80(Set set) {
        super(set);
        this.f7590b = new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.kp
    public final synchronized void b(Bundle bundle, String str) {
        this.f7590b.putAll(bundle);
        v1(x70.C);
    }
}
