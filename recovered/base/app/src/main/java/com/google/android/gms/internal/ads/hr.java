package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hr implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f8781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pr f8782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fr f8783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qr f8784d;

    public hr(qr qrVar, long j, pr prVar, fr frVar) {
        this.f8781a = j;
        this.f8782b = prVar;
        this.f8783c = frVar;
        this.f8784d = qrVar;
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        u7.k.C.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f8781a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 42);
        sb2.append("onGmsg /jsLoaded. JsLoaded latency is ");
        sb2.append(jCurrentTimeMillis);
        sb2.append(" ms.");
        z7.z.k(sb2.toString());
        z7.z.k("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        qr qrVar = this.f8784d;
        synchronized (qrVar.f12154a) {
            z7.z.k("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            pr prVar = this.f8782b;
            if (((AtomicInteger) prVar.f12058c).get() != -1 && ((AtomicInteger) prVar.f12058c).get() != 1) {
                qrVar.f12160g = 0;
                fr frVar = this.f8783c;
                frVar.g("/log", sp.f12874c);
                frVar.g("/result", sp.j);
                ((my) prVar.f12057b).b(frVar);
                qrVar.f12159f = prVar;
                z7.z.k("Successfully loaded JS Engine.");
                z7.z.k("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            z7.z.k("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
