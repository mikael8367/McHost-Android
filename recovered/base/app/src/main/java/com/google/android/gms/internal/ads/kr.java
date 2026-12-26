package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qr f9903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pr f9904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fr f9905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f9907f;

    public /* synthetic */ kr(qr qrVar, pr prVar, fr frVar, ArrayList arrayList, long j, int i4) {
        this.f9902a = i4;
        this.f9904c = prVar;
        this.f9905d = frVar;
        this.f9906e = arrayList;
        this.f9907f = j;
        this.f9903b = qrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        switch (this.f9902a) {
            case 0:
                z7.z.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
                qr qrVar = this.f9903b;
                synchronized (qrVar.f12154a) {
                    try {
                        z7.z.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                        pr prVar = this.f9904c;
                        if (((AtomicInteger) prVar.f12058c).get() != -1 && ((AtomicInteger) prVar.f12058c).get() != 1) {
                            ul ulVar = yl.S8;
                            v7.r rVar = v7.r.f34166e;
                            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                                prVar.r("SdkJavascriptFactory.loadJavascriptEngine.Runnable", new TimeoutException("Unable to fully load JS engine."));
                            } else {
                                prVar.q();
                            }
                            ky.f9968f.execute(new jr(this.f9905d, 0));
                            String strValueOf = String.valueOf(rVar.f34169c.a(yl.f14960e));
                            int i4 = ((AtomicInteger) prVar.f12058c).get();
                            int i10 = qrVar.f12160g;
                            ArrayList arrayList = this.f9906e;
                            if (arrayList.isEmpty()) {
                                string = ". Still waiting for the engine to be loaded";
                            } else {
                                String strValueOf2 = String.valueOf(arrayList.get(0));
                                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 88);
                                sb2.append(". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ");
                                sb2.append(strValueOf2);
                                string = sb2.toString();
                            }
                            u7.k.C.f33316k.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.f9907f;
                            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 107 + String.valueOf(i4).length() + 36 + String.valueOf(i10).length() + string.length() + 39 + String.valueOf(jCurrentTimeMillis).length() + 26);
                            sb3.append("Could not finish the full JS engine loading in ");
                            sb3.append(strValueOf);
                            sb3.append(" ms. JS engine session reference status(fullLoadTimeout) is ");
                            sb3.append(i4);
                            sb3.append(". Update status(fullLoadTimeout) is ");
                            sb3.append(i10);
                            sb3.append(string);
                            sb3.append(" ms. Total latency(fullLoadTimeout) is ");
                            sb3.append(jCurrentTimeMillis);
                            sb3.append(" ms at timeout. Rejecting.");
                            z7.z.k(sb3.toString());
                            z7.z.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                            return;
                        }
                        z7.z.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                qr qrVar2 = this.f9903b;
                pr prVar2 = this.f9904c;
                fr frVar = this.f9905d;
                ArrayList arrayList2 = this.f9906e;
                long j = this.f9907f;
                z7.z.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
                synchronized (qrVar2.f12154a) {
                    try {
                        z7.z.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                        if (((AtomicInteger) prVar2.f12058c).get() != -1 && ((AtomicInteger) prVar2.f12058c).get() != 1) {
                            ul ulVar2 = yl.S8;
                            v7.r rVar2 = v7.r.f34166e;
                            if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                                prVar2.r("SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener", new TimeoutException("Unable to receive /jsLoaded GMSG."));
                            } else {
                                prVar2.q();
                            }
                            ky.f9968f.execute(new jr(frVar, 1));
                            String strValueOf3 = String.valueOf(rVar2.f34169c.a(yl.f14942d));
                            int i11 = ((AtomicInteger) prVar2.f12058c).get();
                            int i12 = qrVar2.f12160g;
                            String strValueOf4 = String.valueOf(arrayList2.get(0));
                            u7.k.C.f33316k.getClass();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 94 + String.valueOf(i11).length() + 39 + String.valueOf(i12).length() + 57 + strValueOf4.length() + 42 + String.valueOf(jCurrentTimeMillis2).length() + 15);
                            sb4.append("Could not receive /jsLoaded in ");
                            sb4.append(strValueOf3);
                            sb4.append(" ms. JS engine session reference status(onEngLoadedTimeout) is ");
                            sb4.append(i11);
                            sb4.append(". Update status(onEngLoadedTimeout) is ");
                            sb4.append(i12);
                            sb4.append(". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is ");
                            sb4.append(strValueOf4);
                            sb4.append(" ms. Total latency(onEngLoadedTimeout) is ");
                            sb4.append(jCurrentTimeMillis2);
                            sb4.append(" ms. Rejecting.");
                            z7.z.k(sb4.toString());
                            z7.z.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                            return;
                        }
                        z7.z.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
        }
    }
}
