package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w7.c f13143a;

    public final synchronized w7.c a(Context context) {
        w7.c cVar = this.f13143a;
        if (cVar != null) {
            return cVar;
        }
        w7.c cVarAsInterface = w7.b.asInterface((IBinder) context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.ads.internal.client.hsdp.HsdpDeepLinkServiceWrapper").getConstructor(null).newInstance(null));
        this.f13143a = cVarAsInterface;
        return cVarAsInterface;
    }
}
