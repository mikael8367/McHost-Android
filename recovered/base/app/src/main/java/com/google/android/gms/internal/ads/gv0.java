package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gv0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f8430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wr0 f8431b;

    public gv0(wr0 wr0Var, float f10) {
        this.f8430a = f10;
        this.f8431b = wr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rv0 rv0Var = ((hv0) this.f8431b.f14290b).f8807g;
        float f10 = this.f8430a;
        rv0Var.f12539a = f10;
        if (rv0Var.f12541c == null) {
            rv0Var.f12541c = kv0.f9925c;
        }
        Iterator it = Collections.unmodifiableCollection(rv0Var.f12541c.f9927b).iterator();
        while (it.hasNext()) {
            uv0 uv0Var = ((uu0) it.next()).f13689d;
            bc1.f6539d.u(uv0Var.c(), "setDeviceVolume", Float.valueOf(f10), uv0Var.f13698a);
        }
    }
}
