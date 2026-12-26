package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExternalOfferInformationDialogListener f5769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f5770b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, Handler handler, ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        super(handler);
        this.f5769a = externalOfferInformationDialogListener;
        this.f5770b = aVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i4, Bundle bundle) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i4);
        ExternalOfferInformationDialogListener externalOfferInformationDialogListener = this.f5769a;
        if (i4 != 0) {
            a aVar = this.f5770b;
            if (bundle == null) {
                aVar.n(externalOfferInformationDialogListener, m.f5798h, c4.NULL_BUNDLE_IN_EXTERNAL_PAYMENT_INFORMATION_DIALOG_RECEIVER, null);
                return;
            }
            builderNewBuilder.setDebugMessage(x.f(bundle, "BillingClient"));
            int i10 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            c4 c4VarA = i10 != 0 ? c4.a(i10) : c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            BillingResult billingResultBuild = builderNewBuilder.build();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i11 = zzcy.zza;
            aVar.z(zzcy.zzb(c4VarA, 25, billingResultBuild, string, f4.BROADCAST_ACTION_UNSPECIFIED));
        }
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(builderNewBuilder.build());
    }
}
