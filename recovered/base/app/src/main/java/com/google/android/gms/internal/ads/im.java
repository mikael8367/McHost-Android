package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class im {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p.m f9080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p.k f9081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ut1 f9082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public we.m f9083d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i4 = 0; i4 < listQueryIntentActivities.size(); i4++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i4).activityInfo.name)) {
                        return resolveInfoResolveActivity.activityInfo.packageName.equals(on1.a(context));
                    }
                }
            }
        }
        return false;
    }
}
