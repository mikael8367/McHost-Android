package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t50 implements kk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13115a;

    public t50(List list) {
        this.f13115a = list;
    }

    @Override // com.google.android.gms.internal.ads.kk0
    public final void zzm() {
        Iterator it = this.f13115a.iterator();
        while (it.hasNext()) {
            r41.b0((ListenableFuture) it.next(), new mr(24), da1.f7227a);
        }
    }

    public t50(q50 q50Var) {
        this.f13115a = Collections.singletonList(r41.f(q50Var));
    }
}
