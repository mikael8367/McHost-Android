package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ni0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10905d;

    public /* synthetic */ ni0(oi0 oi0Var, Activity activity, y7.d dVar, int i4) {
        this.f10902a = i4;
        this.f10903b = oi0Var;
        this.f10904c = activity;
        this.f10905d = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        switch (this.f10902a) {
            case 0:
                oi0 oi0Var = (oi0) this.f10903b;
                Activity activity = (Activity) this.f10904c;
                y7.d dVar = (y7.d) this.f10905d;
                HashMap map = new HashMap();
                map.put("dialog_action", "confirm");
                oi0Var.o4(oi0Var.f11337f, "rtsdc", map);
                u7.k.C.f33312f.getClass();
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                activity.startActivity(intent);
                oi0Var.m4();
                if (dVar != null) {
                    dVar.c();
                }
                break;
            case 1:
                oi0 oi0Var2 = (oi0) this.f10903b;
                Activity activity2 = (Activity) this.f10904c;
                y7.d dVar2 = (y7.d) this.f10905d;
                oi0Var2.getClass();
                HashMap map2 = new HashMap();
                map2.put("dialog_action", "confirm");
                oi0Var2.o4(oi0Var2.f11337f, "dialog_click", map2);
                oi0Var2.l4(activity2, dVar2);
                break;
            default:
                eu euVar = (eu) this.f10905d;
                DownloadManager downloadManager = (DownloadManager) euVar.f7719e.getSystemService("download");
                try {
                    String str = (String) this.f10903b;
                    String str2 = (String) this.f10904c;
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, str2);
                    z7.d0 d0Var = u7.k.C.f33309c;
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    downloadManager.enqueue(request);
                } catch (IllegalStateException unused) {
                    euVar.x("Could not store picture.");
                }
                break;
        }
    }

    public ni0(eu euVar, String str, String str2) {
        this.f10902a = 2;
        this.f10903b = str;
        this.f10904c = str2;
        this.f10905d = euVar;
    }
}
