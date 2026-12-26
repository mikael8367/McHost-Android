package ea;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.internal.consent_sdk.e7;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f20786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f20789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f20790f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, n6.a aVar, Activity activity, String str, String str2, HashMap map) {
        super(aVar);
        this.f20786b = activity;
        this.f20787c = str;
        this.f20788d = str2;
        this.f20789e = map;
        this.f20790f = mVar;
    }

    @Override // ea.l, ea.a
    public final void C(Bundle bundle) {
        this.f20786b.runOnUiThread(new j(this, 1));
        super.C(bundle);
    }

    @Override // ea.l, ea.a
    public final void r(Bundle bundle) {
        Activity activity = this.f20786b;
        activity.runOnUiThread(new e7(this, activity, this.f20787c, this.f20788d, this.f20789e, 1));
        super.r(bundle);
    }

    @Override // ea.l, ea.a
    public final void t(Bundle bundle) {
        this.f20786b.runOnUiThread(new j(this, 0));
        super.t(bundle);
    }
}
