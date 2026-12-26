package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements ja.e, c7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16054b;

    public /* synthetic */ p(Object obj, Object obj2) {
        this.f16053a = obj;
        this.f16054b = obj2;
    }

    @Override // ja.e
    public void a(m mVar) {
        mVar.a((Activity) this.f16053a, (qf.d) this.f16054b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    public d b(Activity activity, zb.d dVar) throws n1 {
        Bundle bundle;
        String string;
        List list;
        PackageInfo packageInfo;
        dVar.getClass();
        Application application = (Application) this.f16053a;
        boolean z2 = b0.d() || new ArrayList().contains(b0.a(application.getApplicationContext()));
        d dVar2 = new d();
        dVar2.f15911e = Collections.EMPTY_MAP;
        dVar2.f15915i = Collections.EMPTY_LIST;
        if (TextUtils.isEmpty(null)) {
            try {
                bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            string = bundle != null ? bundle.getString("com.google.android.gms.ads.APPLICATION_ID") : null;
            if (TextUtils.isEmpty(string)) {
                throw new n1(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
        } else {
            string = null;
        }
        dVar2.f15907a = string;
        if (z2) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(w.f16133a);
            list = arrayList;
        } else {
            list = Collections.EMPTY_LIST;
        }
        dVar2.f15915i = list;
        dVar2.f15911e = ((h) this.f16054b).a();
        dVar2.f15910d = Boolean.FALSE;
        dVar2.f15909c = Locale.getDefault().toLanguageTag();
        com.google.android.gms.common.api.internal.j0 j0Var = new com.google.android.gms.common.api.internal.j0((char) 0, 1);
        j0Var.f6013b = 1;
        int i4 = Build.VERSION.SDK_INT;
        j0Var.f6015d = Integer.valueOf(i4);
        j0Var.f6014c = Build.MODEL;
        j0Var.f6013b = 2;
        dVar2.f15908b = j0Var;
        Configuration configuration = application.getResources().getConfiguration();
        application.getResources().getConfiguration();
        af.y2 y2Var = new af.y2();
        Object arrayList2 = Collections.EMPTY_LIST;
        y2Var.f946d = arrayList2;
        y2Var.f943a = Integer.valueOf(configuration.screenWidthDp);
        y2Var.f944b = Integer.valueOf(configuration.screenHeightDp);
        y2Var.f945c = Double.valueOf(application.getResources().getDisplayMetrics().density);
        if (i4 >= 28) {
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
            if (displayCutout != null) {
                displayCutout.getSafeInsetBottom();
                arrayList2 = new ArrayList();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    if (rect != null) {
                        x xVar = new x();
                        xVar.f16140b = Integer.valueOf(rect.left);
                        xVar.f16141c = Integer.valueOf(rect.right);
                        xVar.f16139a = Integer.valueOf(rect.top);
                        xVar.f16142d = Integer.valueOf(rect.bottom);
                        arrayList2.add(xVar);
                    }
                }
            }
        }
        y2Var.f946d = arrayList2;
        dVar2.f15912f = y2Var;
        try {
            packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        bf.x0 x0Var = new bf.x0(3, false);
        x0Var.f2795b = application.getPackageName();
        CharSequence applicationLabel = application.getPackageManager().getApplicationLabel(application.getApplicationInfo());
        x0Var.f2796c = applicationLabel != null ? applicationLabel.toString() : null;
        if (packageInfo != null) {
            x0Var.f2797d = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        dVar2.f15913g = x0Var;
        dVar2.f15914h = new m4(23);
        return dVar2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public Object zzb() {
        u uVar = (u) ((b7) this.f16053a).zzb();
        Handler handler = f0.f15944a;
        h0.c(handler);
        return new t(uVar, handler, ((v7.n) this.f16054b).zzb());
    }
}
