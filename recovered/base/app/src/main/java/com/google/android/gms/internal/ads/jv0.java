package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jv0 extends mv0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jv0 f9498e = new jv0(0);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.mv0
    public final boolean n() {
        Iterator it = Collections.unmodifiableCollection(kv0.f9925c.f9927b).iterator();
        while (it.hasNext()) {
            View view = (View) ((uu0) it.next()).f13688c.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.mv0
    public final void o(boolean z2) {
        Iterator it = Collections.unmodifiableCollection(kv0.f9925c.f9926a).iterator();
        while (it.hasNext()) {
            uv0 uv0Var = ((uu0) it.next()).f13689d;
            if (uv0Var.f13699b.get() != 0) {
                bc1.f6539d.u(uv0Var.c(), "setState", true != z2 ? "backgrounded" : "foregrounded", uv0Var.f13698a);
            }
        }
    }
}
