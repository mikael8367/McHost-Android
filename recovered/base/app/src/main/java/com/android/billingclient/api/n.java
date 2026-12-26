package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.h1;
import com.google.android.gms.internal.play_billing.x;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static BillingResult a(Bundle bundle, String str, int i4, u6.g gVar, int i10) {
        if (!bundle.containsKey("BILLING_RESULT")) {
            x.h(str, "delegateToBackendAsync does not contain a billing result in the response");
            BillingResult billingResult = m.f5798h;
            v6.a.v(c4.MISSING_BILLING_RESULT_IN_DELEGATE_TO_BACKEND_RESPONSE, billingResult, gVar, i4, i10);
            return billingResult;
        }
        try {
            byte[] byteArray = bundle.getByteArray("BILLING_RESULT");
            if (byteArray == null) {
                throw new Exception("Billing result is null");
            }
            h1 h1VarR = h1.r(byteArray);
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(h1VarR.q());
            builderNewBuilder.setDebugMessage(h1VarR.s());
            BillingResult billingResultBuild = builderNewBuilder.build();
            if (billingResultBuild.getResponseCode() != 0) {
                v6.a.v(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, billingResultBuild, gVar, i4, i10);
                return billingResultBuild;
            }
            if (bundle.containsKey("RESPONSE_DATA")) {
                return billingResultBuild;
            }
            x.h(str, "delegateToBackendAsync returned a bundle with neither an error nor response data");
            c4 c4Var = c4.MISSING_RESPONSE_DATA_IN_DELEGATE_TO_BACKEND_RESPONSE;
            BillingResult billingResult2 = m.f5798h;
            v6.a.v(c4Var, billingResult2, gVar, i4, i10);
            return billingResult2;
        } catch (Exception e10) {
            x.i(str, "Failed parsing BillingResult.", e10);
            BillingResult billingResult3 = m.f5798h;
            v vVar = (v) gVar;
            vVar.n(zzcy.zzb(c4.ERROR_DECODING_DELEGATE_TO_BACKEND_BILLING_RESULT, i4, billingResult3, zzcy.zza(e10), f4.BROADCAST_ACTION_UNSPECIFIED), i10);
            return billingResult3;
        }
    }
}
