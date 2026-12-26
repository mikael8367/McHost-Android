package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ut1 extends p.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f13677b;

    public ut1(im imVar) {
        this.f13677b = new WeakReference(imVar);
    }

    @Override // p.l
    public final void a(p.k kVar) {
        im imVar = (im) this.f13677b.get();
        if (imVar != null) {
            imVar.f9081b = kVar;
            try {
                ((b.b) kVar.f29537a).m0();
            } catch (RemoteException unused) {
            }
            we.m mVar = imVar.f9083d;
            if (mVar != null) {
                im imVar2 = (im) mVar.f35031a;
                p.k kVar2 = imVar2.f9081b;
                if (kVar2 == null) {
                    imVar2.f9080a = null;
                } else if (imVar2.f9080a == null) {
                    imVar2.f9080a = kVar2.b(null);
                }
                com.google.android.gms.common.api.internal.z zVar = new com.google.android.gms.common.api.internal.z(imVar2.f9080a);
                z7.d0.z(zVar, (Bundle) mVar.f35032b);
                com.google.android.gms.internal.p000firebaseauthapi.f fVarA = zVar.a();
                Intent intent = (Intent) fVarA.f16406b;
                Context context = (Context) mVar.f35033c;
                intent.setPackage(on1.a(context));
                intent.setData((Uri) mVar.f35034d);
                context.startActivity(intent, (Bundle) fVarA.f16407c);
                Activity activity = (Activity) context;
                ut1 ut1Var = imVar2.f9082c;
                if (ut1Var == null) {
                    return;
                }
                activity.unbindService(ut1Var);
                imVar2.f9081b = null;
                imVar2.f9080a = null;
                imVar2.f9082c = null;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        im imVar = (im) this.f13677b.get();
        if (imVar != null) {
            imVar.f9081b = null;
            imVar.f9080a = null;
        }
    }
}
