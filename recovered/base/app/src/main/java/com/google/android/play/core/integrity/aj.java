package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import cf.j3;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import ia.b0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ia.c f18209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ia.y f18210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final at f18212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f18213e;

    public aj(Context context, ia.y yVar, at atVar, k kVar) {
        this.f18211c = context.getPackageName();
        this.f18210b = yVar;
        this.f18212d = atVar;
        this.f18213e = kVar;
        ia.y yVar2 = ia.e.f23706a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled && ia.e.a(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                this.f18209a = new ia.c(context, yVar, "IntegrityService", ak.f18214a, new b0() { // from class: com.google.android.play.core.integrity.ae
                    @Override // ia.b0
                    public final Object a(IBinder iBinder) {
                        int i4 = ia.s.C;
                        if (iBinder == null) {
                            return null;
                        }
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                        return iInterfaceQueryLocalInterface instanceof ia.t ? (ia.t) iInterfaceQueryLocalInterface : new ia.r(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService", 3);
                    }
                });
                return;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Object[] objArr = new Object[0];
        yVar.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", ia.y.c(yVar.f23714a, "Phonesky is not installed.", objArr));
        }
        this.f18209a = null;
    }

    public static Bundle a(aj ajVar, byte[] bArr, Long l10, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", ajVar.f18211c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ia.l(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(j3.b(arrayList)));
        return bundle;
    }

    public final Task b(Activity activity, Bundle bundle) {
        if (this.f18209a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i4 = bundle.getInt("dialog.intent.type");
        this.f18210b.b("requestAndShowDialog(%s, %s)", this.f18211c, Integer.valueOf(i4));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f18209a.c(new ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i4), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f18209a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            if (integrityTokenRequest instanceof ao) {
            }
            this.f18210b.b("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f18209a.c(new af(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e10) {
            return Tasks.forException(new IntegrityServiceException(-13, e10));
        }
    }
}
