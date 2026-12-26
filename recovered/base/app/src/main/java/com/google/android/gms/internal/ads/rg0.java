package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f12423b;

    public rg0(Context context) {
        this.f12422a = context;
    }

    public final void a(wy0 wy0Var) {
        ServiceInfo serviceInfo;
        u uVar = this.f12423b;
        Context context = (Context) uVar.f13383b;
        if (uVar.a()) {
            yv0.h("Service connection is valid. No need to re-initialize.");
            wy0Var.h(0);
            return;
        }
        int i4 = uVar.f13382a;
        if (i4 == 1) {
            yv0.x("Client is already in the process of connecting to the service.");
            wy0Var.h(3);
            return;
        }
        if (i4 == 3) {
            yv0.x("Client was already closed and can't be reused. Please create another instance.");
            wy0Var.h(3);
            return;
        }
        yv0.h("Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            uVar.f13382a = 0;
            yv0.h("Install Referrer service unavailable on device.");
            wy0Var.h(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    oa oaVar = new oa(uVar, wy0Var);
                    uVar.f13386e = oaVar;
                    try {
                        if (context.bindService(intent2, oaVar, 1)) {
                            yv0.h("Service was bonded successfully.");
                            return;
                        }
                        yv0.x("Connection to service is blocked.");
                        uVar.f13382a = 0;
                        wy0Var.h(1);
                        return;
                    } catch (SecurityException unused) {
                        yv0.x("No permission to connect to service.");
                        uVar.f13382a = 0;
                        wy0Var.h(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        yv0.x("Play Store missing or incompatible. Version 8.3.73 or later required.");
        uVar.f13382a = 0;
        wy0Var.h(2);
    }
}
