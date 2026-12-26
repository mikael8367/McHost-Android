package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ye0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xe0 f14854f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f14850b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14851c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14852d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z7.b0 f14849a = u7.k.C.f33314h.g();

    public ye0(xe0 xe0Var, String str) {
        this.f14853e = str;
        this.f14854f = xe0Var;
    }

    public final synchronized void a(String str) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue()) {
            HashMap mapE = e();
            mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "adapter_init_started");
            mapE.put("ancn", str);
            this.f14850b.add(mapE);
        }
    }

    public final synchronized void b(String str) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue()) {
            HashMap mapE = e();
            mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "adapter_init_finished");
            mapE.put("ancn", str);
            this.f14850b.add(mapE);
        }
    }

    public final synchronized void c(String str, String str2) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue()) {
            HashMap mapE = e();
            mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "adapter_init_finished");
            mapE.put("ancn", str);
            mapE.put("rqe", str2);
            this.f14850b.add(mapE);
        }
    }

    public final synchronized void d() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue() && !this.f14851c) {
            HashMap mapE = e();
            mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "init_started");
            this.f14850b.add(mapE);
            this.f14851c = true;
        }
    }

    public final HashMap e() {
        xe0 xe0Var = this.f14854f;
        xe0Var.getClass();
        HashMap map = new HashMap(xe0Var.f14548a);
        u7.k.C.f33316k.getClass();
        map.put("tms", Long.toString(SystemClock.elapsedRealtime(), 10));
        map.put("tid", this.f14849a.t() ? "" : this.f14853e);
        return map;
    }
}
