package com.google.android.play.core.integrity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class be extends ia.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f18248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f18249b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bn bnVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f18249b = bnVar;
        this.f18248a = context;
    }

    @Override // ia.z
    public final void b() {
        int i4;
        Context context = this.f18248a;
        TaskCompletionSource taskCompletionSource = this.f18249b.f18275d;
        ia.y yVar = ia.e.f23706a;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            i4 = (applicationInfo != null && applicationInfo.enabled && ia.e.a(packageInfo.signatures)) ? packageInfo.versionCode : 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        taskCompletionSource.trySetResult(Integer.valueOf(i4));
    }
}
