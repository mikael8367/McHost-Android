package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class se0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xe0 f12808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f12809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f12810c;

    public se0(xe0 xe0Var, jy jyVar) {
        this.f12808a = xe0Var;
        xe0Var.getClass();
        this.f12810c = new HashMap(xe0Var.f14548a);
        this.f12809b = jyVar;
    }

    public final bc0 a() {
        bc0 bc0Var = new bc0(this);
        ((ConcurrentHashMap) bc0Var.f6535b).putAll(this.f12810c);
        return bc0Var;
    }

    public final void b() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15270wd)).booleanValue()) {
            bc0 bc0VarA = a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "pecr");
            bc0VarA.w();
        }
    }
}
