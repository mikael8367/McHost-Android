package ea;

import android.app.Activity;
import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f20780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f20783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, n6.a aVar, Activity activity, String str, String str2, HashMap map) {
        super(aVar);
        this.f20780b = activity;
        this.f20781c = str;
        this.f20782d = str2;
        this.f20783e = map;
    }

    @Override // ea.l, ea.a
    public final void r(Bundle bundle) {
        Activity activity = this.f20780b;
        activity.runOnUiThread(new b8.c(activity, this.f20781c, this.f20782d, this.f20783e, 1));
        super.r(bundle);
    }
}
