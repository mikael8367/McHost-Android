package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.x;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends com.google.android.gms.internal.play_billing.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f5785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f5787d;

    public /* synthetic */ i(a aVar, WeakReference weakReference, LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        Objects.requireNonNull(aVar);
        this.f5787d = aVar;
        this.f5785b = weakReference;
        this.f5786c = new d(aVar, aVar.f5746e, launchExternalLinkResponseListener);
    }

    @Override // com.google.android.gms.internal.play_billing.d
    public final void p3(Bundle bundle) {
        a aVar = this.f5787d;
        d dVar = this.f5786c;
        if (bundle == null) {
            x.h("BillingClient", "Response bundle is null.");
            aVar.L(37, m.f5798h, c4.NULL_BUNDLE_RETURNED_BY_PHONESKY);
            dVar.send(6, null);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            x.h("BillingClient", "Response bundle doesn't contain a response code.");
            aVar.L(37, m.f5798h, c4.MISSING_RESPONSE_CODE_IN_PHONESKY_BUNDLE);
            dVar.send(6, bundle);
            return;
        }
        int iA = x.a(bundle, "BillingClient");
        if (iA != 0) {
            x.h("BillingClient", "Unable to launch intent for launch external link dialog. Response code: " + iA);
            dVar.send(iA, bundle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("EXTERNAL_PAYMENT_DIALOG_INTENT");
        if (pendingIntent == null) {
            x.h("BillingClient", "Pending intent not found in response bundle.");
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 6);
            bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
            dVar.send(6, bundle);
            return;
        }
        try {
            Activity activity = (Activity) this.f5785b.get();
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
            intent.putExtra("launch_external_link_result_receiver", dVar);
            intent.putExtra("launch_external_link_flow_pending_intent", pendingIntent);
            activity.startActivity(intent);
        } catch (RuntimeException e10) {
            x.i("BillingClient", "Runtime error while launching intent for launch external link dialog.", e10);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("RESPONSE_CODE", 6);
            bundle3.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle3.putInt("INTERNAL_LOG_ERROR_REASON", 143);
            String name = e10.getClass().getName();
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            bundle3.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", name + ": " + message);
            dVar.send(6, bundle3);
        }
    }
}
