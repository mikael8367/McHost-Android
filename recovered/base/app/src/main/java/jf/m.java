package jf;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.unity3d.services.UnityAdsConstants;
import l0.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f25040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f25041b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, t0 t0Var, Handler handler) {
        super(handler);
        this.f25040a = context;
        this.f25041b = t0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        this.f25041b.setValue(Boolean.valueOf(Settings.Global.getFloat(this.f25040a.getContentResolver(), "animator_duration_scale", 1.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
    }
}
