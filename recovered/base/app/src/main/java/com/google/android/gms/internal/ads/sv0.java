package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sv0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sv0 f12945d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f12946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12948c;

    static {
        sv0 sv0Var = new sv0();
        sv0Var.f12947b = false;
        sv0Var.f12948c = false;
        f12945d = sv0Var;
    }

    public final void a(boolean z2, boolean z8) {
        if ((z8 || z2) == (this.f12948c || this.f12947b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(kv0.f9925c.f9926a).iterator();
        while (it.hasNext()) {
            uv0 uv0Var = ((uu0) it.next()).f13689d;
            boolean z10 = z8 || z2;
            if (uv0Var.f13699b.get() != 0) {
                bc1.f6539d.u(uv0Var.c(), "setDeviceLockState", true != z10 ? "unlocked" : "locked");
            }
        }
    }
}
