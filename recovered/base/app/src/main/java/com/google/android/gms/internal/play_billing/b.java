package com.google.android.gms.internal.play_billing;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProxyBillingActivity;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.android.billingclient.api.zzcy;
import java.util.concurrent.CancellationException;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17889b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, int i4) {
        super(str, 0);
        this.f17889b = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean Z(int i4, Parcel parcel, Parcel parcel2) {
        switch (this.f17889b) {
            case 0:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) i.a(parcel);
                h.m0(parcel);
                com.android.billingclient.api.f fVar = (com.android.billingclient.api.f) this;
                ResultReceiver resultReceiver = fVar.f5779d;
                if (bundle != null) {
                    if (bundle.containsKey("RESPONSE_CODE")) {
                        int iA = x.a(bundle, "BillingClient");
                        if (iA != 0) {
                            x.h("BillingClient", "Unable to launch intent for alternative billing only dialog" + iA);
                            resultReceiver.send(iA, bundle);
                        } else {
                            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
                            if (pendingIntent == null) {
                                x.g("BillingClient", "User has acknowledged the alternative billing only dialog before.");
                                resultReceiver.send(0, bundle);
                            } else {
                                try {
                                    Activity activity = (Activity) fVar.f5778c.get();
                                    Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
                                    intent.putExtra("alternative_billing_only_dialog_result_receiver", resultReceiver);
                                    intent.putExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT", pendingIntent);
                                    activity.startActivity(intent);
                                } catch (RuntimeException e10) {
                                    x.i("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e10);
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt("RESPONSE_CODE", 6);
                                    bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
                                    bundle2.putInt("INTERNAL_LOG_ERROR_REASON", 75);
                                    String name = e10.getClass().getName();
                                    String message = e10.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    bundle2.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", name + ": " + message);
                                    resultReceiver.send(6, bundle2);
                                }
                            }
                        }
                    } else {
                        x.h("BillingClient", "Response bundle doesn't contain a response code");
                        resultReceiver.send(6, bundle);
                    }
                    break;
                } else {
                    resultReceiver.send(6, null);
                }
                return true;
            case 1:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle3 = (Bundle) i.a(parcel);
                h.m0(parcel);
                com.android.billingclient.api.g gVar = (com.android.billingclient.api.g) this;
                int i10 = gVar.f5782e;
                f4 f4Var = f4.BROADCAST_ACTION_UNSPECIFIED;
                u6.g gVar2 = gVar.f5781d;
                BillingConfigResponseListener billingConfigResponseListener = gVar.f5780c;
                if (bundle3 != null) {
                    int iA2 = x.a(bundle3, "BillingClient");
                    String strF = x.f(bundle3, "BillingClient");
                    BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
                    builderNewBuilder.setResponseCode(iA2);
                    builderNewBuilder.setDebugMessage(strF);
                    if (iA2 != 0) {
                        x.h("BillingClient", "getBillingConfig() failed. Response code: " + iA2);
                        BillingResult billingResultBuild = builderNewBuilder.build();
                        ((s1.v) gVar2).n(zzcy.zzb(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, 13, billingResultBuild, null, f4Var), i10);
                        billingConfigResponseListener.onBillingConfigResponse(billingResultBuild, null);
                    } else if (bundle3.containsKey("BILLING_CONFIG")) {
                        try {
                            billingConfigResponseListener.onBillingConfigResponse(builderNewBuilder.build(), new BillingConfig(bundle3.getString("BILLING_CONFIG")));
                        } catch (JSONException e11) {
                            x.i("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e11);
                            BillingResult billingResult = com.android.billingclient.api.m.f5798h;
                            ((s1.v) gVar2).n(zzcy.zzb(c4.ERROR_DECODING_BILLING_CONFIG_DATA, 13, billingResult, null, f4Var), i10);
                            billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
                        }
                    } else {
                        x.h("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                        builderNewBuilder.setResponseCode(6);
                        BillingResult billingResultBuild2 = builderNewBuilder.build();
                        ((s1.v) gVar2).n(zzcy.zzb(c4.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE, 13, billingResultBuild2, null, f4Var), i10);
                        billingConfigResponseListener.onBillingConfigResponse(billingResultBuild2, null);
                    }
                    break;
                } else {
                    BillingResult billingResult2 = com.android.billingclient.api.m.f5798h;
                    ((s1.v) gVar2).n(zzcy.zzb(c4.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL, 13, billingResult2, null, f4Var), i10);
                    billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle4 = (Bundle) i.a(parcel);
                h.m0(parcel);
                com.android.billingclient.api.j jVar = (com.android.billingclient.api.j) this;
                ResultReceiver resultReceiver2 = jVar.f5789d;
                if (resultReceiver2 != null) {
                    if (bundle4 == null) {
                        resultReceiver2.send(0, null);
                    } else {
                        Activity activity2 = (Activity) jVar.f5788c.get();
                        PendingIntent pendingIntent2 = (PendingIntent) bundle4.getParcelable("KEY_LAUNCH_INTENT");
                        if (activity2 == null || pendingIntent2 == null) {
                            resultReceiver2.send(0, null);
                            x.h("BillingClient", "Unable to launch intent for in-app messaging");
                        } else {
                            try {
                                Intent intent2 = new Intent(activity2, (Class<?>) ProxyBillingActivity.class);
                                intent2.putExtra("in_app_message_result_receiver", resultReceiver2);
                                intent2.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent2);
                                activity2.startActivity(intent2);
                            } catch (CancellationException e12) {
                                resultReceiver2.send(0, null);
                                x.i("BillingClient", "Exception caught while launching intent for in-app messaging.", e12);
                            }
                        }
                    }
                    break;
                } else {
                    x.h("BillingClient", "Unable to send result for in-app messaging");
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
