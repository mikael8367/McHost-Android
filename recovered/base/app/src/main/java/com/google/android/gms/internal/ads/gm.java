package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gm extends p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hm f8318a;

    public gm(hm hmVar) {
        this.f8318a = hmVar;
    }

    @Override // p.a
    public final void e(int i4, Bundle bundle) {
        hm hmVar = this.f8318a;
        hmVar.getClass();
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.O5)).booleanValue() || hmVar.f8687d == null) {
            return;
        }
        ky.f9963a.execute(new b3.a(hmVar, i4, 4));
    }
}
