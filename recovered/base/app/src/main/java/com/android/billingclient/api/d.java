package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.x;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchExternalLinkResponseListener f5771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f5772b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, Handler handler, LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        super(handler);
        this.f5771a = launchExternalLinkResponseListener;
        Objects.requireNonNull(aVar);
        this.f5772b = aVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i4, Bundle bundle) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i4);
        LaunchExternalLinkResponseListener launchExternalLinkResponseListener = this.f5771a;
        if (i4 != 0) {
            a aVar = this.f5772b;
            if (bundle == null) {
                aVar.p(launchExternalLinkResponseListener, m.f5798h, c4.NULL_BUNDLE_IN_LAUNCH_EXTERNAL_LINK_RESULT_RECEIVER, null);
                return;
            }
            builderNewBuilder.setDebugMessage(x.f(bundle, "BillingClient"));
            int i10 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            c4 c4VarA = i10 != 0 ? c4.a(i10) : c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            BillingResult billingResultBuild = builderNewBuilder.build();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i11 = zzcy.zza;
            aVar.z(zzcy.zzb(c4VarA, 37, billingResultBuild, string, f4.BROADCAST_ACTION_UNSPECIFIED));
        }
        launchExternalLinkResponseListener.onLaunchExternalLinkResponse(builderNewBuilder.build());
    }
}
