package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class de0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final se0 f7256a;

    public de0(se0 se0Var) {
        this.f7256a = se0Var;
    }

    public final boolean a(wx0 wx0Var) {
        boolean zK = wx0Var.K();
        a8.o oVar = a8.o.f311a;
        se0 se0Var = this.f7256a;
        if (zK) {
            bc0 bc0VarA = se0Var.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "aq_ad_closed");
            bc0VarA.v("gqi", wx0Var.C());
            bc0VarA.v("aq_ad_duration", String.valueOf(wx0Var.D()));
            bc0VarA.v("aq_ad_bounce_cnt", String.valueOf(wx0Var.E()));
            bc0VarA.v("aq_time_away", String.valueOf(wx0Var.H()));
            return bc0VarA.x().equals(oVar);
        }
        bc0 bc0VarA2 = se0Var.a();
        bc0VarA2.v(HandleInvocationsFromAdViewer.KEY_ACTION, "aq_ad_kill");
        bc0VarA2.v("gqi", wx0Var.C());
        bc0VarA2.v("aq_ad_duration", String.valueOf(wx0Var.D()));
        bc0VarA2.v("aq_ad_bounce_cnt", String.valueOf(wx0Var.E()));
        bc0VarA2.v("aq_time_away", String.valueOf(wx0Var.H()));
        bc0VarA2.v("aq_is_os_kill", String.valueOf(wx0Var.G()));
        return bc0VarA2.x().equals(oVar);
    }
}
