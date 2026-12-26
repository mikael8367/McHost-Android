package jf;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import com.google.android.gms.common.api.internal.t;
import l0.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f25042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f25043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f25044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PowerManager.OnThermalStatusChangedListener f25045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PowerManager f25046e;

    public n(Context context, t tVar, m mVar, l lVar, PowerManager powerManager) {
        this.f25042a = context;
        this.f25043b = tVar;
        this.f25044c = mVar;
        this.f25045d = lVar;
        this.f25046e = powerManager;
    }

    @Override // l0.c0
    public final void a() {
        PowerManager.OnThermalStatusChangedListener onThermalStatusChangedListener;
        t tVar = this.f25043b;
        Context context = this.f25042a;
        context.unregisterReceiver(tVar);
        context.getContentResolver().unregisterContentObserver(this.f25044c);
        if (Build.VERSION.SDK_INT < 29 || (onThermalStatusChangedListener = this.f25045d) == null) {
            return;
        }
        this.f25046e.removeThermalStatusListener(onThermalStatusChangedListener);
    }
}
