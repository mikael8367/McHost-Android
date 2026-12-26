package com.google.android.gms.internal.ads;

import android.view.ViewParent;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e50 implements t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u00 f7559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final se0 f7560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hq0 f7561c;

    public e50(u00 u00Var, se0 se0Var, hq0 hq0Var) {
        this.f7559a = u00Var;
        this.f7560b = se0Var;
        this.f7561c = hq0Var;
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        u00 u00Var;
        String str;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.We)).booleanValue() || (u00Var = this.f7559a) == null) {
            return;
        }
        for (ViewParent parent = u00Var.B().getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                bc0 bc0VarA = this.f7560b.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "hcp");
                bc0VarA.v("hcp", str);
                bc0VarA.s(this.f7561c);
                bc0VarA.w();
            }
        }
        str = "0";
        bc0 bc0VarA2 = this.f7560b.a();
        bc0VarA2.v(HandleInvocationsFromAdViewer.KEY_ACTION, "hcp");
        bc0VarA2.v("hcp", str);
        bc0VarA2.s(this.f7561c);
        bc0VarA2.w();
    }
}
