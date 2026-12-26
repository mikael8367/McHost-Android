package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ir implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9137a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9140d;

    public ir(qr qrVar, fr frVar, n6.d dVar) {
        this.f9138b = frVar;
        this.f9139c = dVar;
        this.f9140d = qrVar;
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        switch (this.f9137a) {
            case 0:
                z7.z.k("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
                qr qrVar = (qr) this.f9140d;
                synchronized (qrVar.f12154a) {
                    try {
                        z7.z.k("loadJavascriptEngine > /requestReload handler: Lock acquired");
                        a8.m.e("JS Engine is requesting an update");
                        if (qrVar.f12160g == 0) {
                            a8.m.e("Starting reload.");
                            qrVar.f12160g = 2;
                            qrVar.a();
                        }
                        ((fr) this.f9138b).f("/requestReload", (ir) ((n6.d) this.f9139c).f28400a);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                z7.z.k("loadJavascriptEngine > /requestReload handler: Lock released");
                return;
            default:
                String str = (String) map.get("asset");
                try {
                    ((vo) this.f9138b).w3((ro) ((jt1) this.f9140d).zzb(), str);
                    return;
                } catch (RemoteException e10) {
                    String strJ = a4.a.j(new StringBuilder(String.valueOf(str).length() + 40), "Failed to call onCustomClick for asset ", str, ".");
                    int i4 = z7.z.f37050b;
                    a8.m.g(strJ, e10);
                    return;
                }
        }
    }

    public ir(mb0 mb0Var, ib0 ib0Var, kd0 kd0Var, jt1 jt1Var) {
        this.f9138b = (vo) mb0Var.f10542g.get(ib0Var.g());
        this.f9139c = kd0Var;
        this.f9140d = jt1Var;
    }
}
