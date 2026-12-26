package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import cf.j3;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import ia.b0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ia.c f18272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ia.y f18273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TaskCompletionSource f18275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final at f18276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f18277f;

    public bn(Context context, ia.y yVar, at atVar, k kVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18275d = taskCompletionSource;
        this.f18274c = context.getPackageName();
        this.f18273b = yVar;
        this.f18276e = atVar;
        this.f18277f = kVar;
        ia.c cVar = new ia.c(context, yVar, "ExpressIntegrityService", bo.f18278a, new b0() { // from class: com.google.android.play.core.integrity.bd
            @Override // ia.b0
            public final Object a(IBinder iBinder) {
                int i4 = ia.n.C;
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
                return iInterfaceQueryLocalInterface instanceof ia.o ? (ia.o) iInterfaceQueryLocalInterface : new ia.m(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService", 3);
            }
        });
        this.f18272a = cVar;
        cVar.a().post(new be(this, taskCompletionSource, context));
    }

    public static Bundle a(bn bnVar, String str, long j, long j10, int i4) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bnVar.f18274c);
        bundle.putLong("cloud.prj", j);
        bundle.putString("nonce", str);
        bundle.putLong("warm.up.sid", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ia.l(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(j3.b(arrayList)));
        return bundle;
    }

    public static Bundle b(bn bnVar, long j, int i4) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bnVar.f18274c);
        bundle.putLong("cloud.prj", j);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ia.l(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(j3.b(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean k(bn bnVar) {
        return bnVar.f18275d.getTask().isSuccessful() && ((Integer) bnVar.f18275d.getTask().getResult()).intValue() == 0;
    }

    public final Task c(Activity activity, Bundle bundle) {
        int i4 = bundle.getInt("dialog.intent.type");
        this.f18273b.b("requestAndShowDialog(%s)", Integer.valueOf(i4));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18272a.c(new bh(this, taskCompletionSource, bundle, activity, taskCompletionSource, i4), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task d(String str, long j, long j10, int i4) {
        this.f18273b.b("requestExpressIntegrityToken(%s)", Long.valueOf(j10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18272a.c(new bg(this, taskCompletionSource, 0, str, j, j10, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task e(long j, int i4) {
        this.f18273b.b("warmUpIntegrityToken(%s)", Long.valueOf(j));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18272a.c(new bf(this, taskCompletionSource, 0, j, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
