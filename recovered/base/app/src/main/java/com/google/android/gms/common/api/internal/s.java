package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends com.google.android.gms.common.api.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.i f6038b;

    public s(com.google.android.gms.common.api.i iVar) {
        this.f6038b = iVar;
    }

    public final r8.g a(r8.g gVar) {
        boolean z2 = true;
        if (!gVar.f5968n && !((Boolean) BasePendingResult.f5960o.get()).booleanValue()) {
            z2 = false;
        }
        gVar.f5968n = z2;
        com.google.android.gms.common.api.i iVar = this.f6038b;
        e eVar = iVar.G;
        eVar.getClass();
        x xVar = new x(new b0(gVar), eVar.E.get(), iVar);
        tx0 tx0Var = eVar.I;
        tx0Var.sendMessage(tx0Var.obtainMessage(4, xVar));
        return gVar;
    }
}
