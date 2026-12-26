package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ma0 implements k70, l90 {
    public final hq0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ix f10526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kx f10528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f10529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qj f10531f;

    public ma0(ix ixVar, Context context, kx kxVar, WebView webView, qj qjVar, hq0 hq0Var) {
        this.f10526a = ixVar;
        this.f10527b = context;
        this.f10528c = kxVar;
        this.f10529d = webView;
        this.f10531f = qjVar;
        this.C = hq0Var;
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
        if (this.C.I0) {
            View view = this.f10529d;
            if (view != null && this.f10530e != null) {
                Context context = view.getContext();
                String str = this.f10530e;
                kx kxVar = this.f10528c;
                AtomicReference atomicReference = kxVar.f9952h;
                if (kxVar.a(context) && (context instanceof Activity) && kxVar.m(context, Constants.FID_CLASS, atomicReference, false)) {
                    ConcurrentHashMap concurrentHashMap = kxVar.f9953i;
                    Method declaredMethod = (Method) concurrentHashMap.get("setCurrentScreen");
                    if (declaredMethod == null) {
                        try {
                            declaredMethod = context.getClassLoader().loadClass(Constants.FID_CLASS).getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                            concurrentHashMap.put("setCurrentScreen", declaredMethod);
                        } catch (Exception unused) {
                            kxVar.l("setCurrentScreen", false);
                            declaredMethod = null;
                        }
                    }
                    try {
                        declaredMethod.invoke(atomicReference.get(), (Activity) context, str, context.getPackageName());
                    } catch (Exception unused2) {
                        kxVar.l("setCurrentScreen", false);
                    }
                }
            }
            this.f10526a.b(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
        if (this.C.I0) {
            this.f10526a.b(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
        kx kxVar = this.f10528c;
        Context context = this.f10527b;
        if (kxVar.a(context) && this.C.I0) {
            try {
                kxVar.e(vvVar.f13993b, context, kxVar.d(context), this.f10526a.f9197c, vvVar.f13992a);
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.g("Remote Exception to get reward item.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.l90
    public final void zzh() {
        qj qjVar = qj.APP_OPEN;
        qj qjVar2 = this.f10531f;
        if (qjVar2 != qjVar && this.C.I0) {
            kx kxVar = this.f10528c;
            Context context = this.f10527b;
            String str = "";
            if (kxVar.a(context)) {
                AtomicReference atomicReference = kxVar.f9951g;
                if (kxVar.m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                    try {
                        String str2 = (String) kxVar.i(context, "getCurrentScreenName").invoke(atomicReference.get(), null);
                        if (str2 == null) {
                            str2 = (String) kxVar.i(context, "getCurrentScreenClass").invoke(atomicReference.get(), null);
                        }
                        if (str2 != null) {
                            str = str2;
                        }
                    } catch (Exception unused) {
                        kxVar.l("getCurrentScreenName", false);
                    }
                }
            }
            this.f10530e = str;
            this.f10530e = String.valueOf(str).concat(qjVar2 == qj.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.l90
    public final void zzg() {
    }
}
