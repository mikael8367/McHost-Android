package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import d.o;
import g4.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends o {
    public ResultReceiver C;
    public ResultReceiver D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g.c f5698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g.c f5699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g.c f5700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g.c f5701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ResultReceiver f5702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ResultReceiver f5703f;

    @Override // d.o, t2.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5698a = registerForActivityResult(new x(6), new g.b() { // from class: com.android.billingclient.api.zzdu
            @Override // g.b
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.zza;
                g.a aVar = (g.a) obj;
                proxyBillingActivityV2.getClass();
                Intent intent = aVar.f21788b;
                int responseCode = com.google.android.gms.internal.play_billing.x.e(intent, "ProxyBillingActivityV2").getResponseCode();
                ResultReceiver resultReceiver = proxyBillingActivityV2.f5702e;
                if (resultReceiver != null) {
                    resultReceiver.send(responseCode, intent == null ? null : intent.getExtras());
                }
                int i4 = aVar.f21787a;
                if (i4 != -1 || responseCode != 0) {
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i4 + " and billing's responseCode: " + responseCode);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.f5699b = registerForActivityResult(new x(6), new g.b() { // from class: com.android.billingclient.api.zzdv
            @Override // g.b
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.zza;
                g.a aVar = (g.a) obj;
                proxyBillingActivityV2.getClass();
                Intent intent = aVar.f21788b;
                int responseCode = com.google.android.gms.internal.play_billing.x.e(intent, "ProxyBillingActivityV2").getResponseCode();
                ResultReceiver resultReceiver = proxyBillingActivityV2.f5703f;
                if (resultReceiver != null) {
                    resultReceiver.send(responseCode, intent == null ? null : intent.getExtras());
                }
                int i4 = aVar.f21787a;
                if (i4 != -1 || responseCode != 0) {
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + responseCode);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.f5700c = registerForActivityResult(new x(6), new g.b() { // from class: com.android.billingclient.api.zzdw
            @Override // g.b
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.zza;
                g.a aVar = (g.a) obj;
                proxyBillingActivityV2.getClass();
                Intent intent = aVar.f21788b;
                int i4 = aVar.f21787a;
                Bundle extras = intent == null ? null : intent.getExtras();
                if (i4 != -1) {
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i4);
                    extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                    extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i4);
                }
                int responseCode = com.google.android.gms.internal.play_billing.x.e(intent, "ProxyBillingActivityV2").getResponseCode();
                ResultReceiver resultReceiver = proxyBillingActivityV2.C;
                if (resultReceiver != null) {
                    resultReceiver.send(responseCode, extras);
                } else {
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                }
                if (responseCode != 0) {
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + responseCode);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.f5701d = registerForActivityResult(new x(6), new g.b() { // from class: com.android.billingclient.api.zzdx
            @Override // g.b
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.zza;
                g.a aVar = (g.a) obj;
                proxyBillingActivityV2.getClass();
                Intent intent = aVar.f21788b;
                int i4 = aVar.f21787a;
                Bundle extras = intent == null ? null : intent.getExtras();
                if (i4 != -1) {
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i4);
                    extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                    extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i4);
                }
                int responseCode = com.google.android.gms.internal.play_billing.x.e(intent, "ProxyBillingActivityV2").getResponseCode();
                ResultReceiver resultReceiver = proxyBillingActivityV2.D;
                if (resultReceiver != null) {
                    resultReceiver.send(responseCode, extras);
                } else {
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                }
                if (responseCode != 0) {
                    com.google.android.gms.internal.play_billing.x.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + responseCode);
                }
                proxyBillingActivityV2.finish();
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f5702e = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f5703f = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.C = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.D = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.x.g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f5702e = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            g.c cVar = this.f5698a;
            kotlin.jvm.internal.m.f(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            kotlin.jvm.internal.m.e(intentSender, "pendingIntent.intentSender");
            cVar.a(new g.k(intentSender, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f5703f = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            g.c cVar2 = this.f5699b;
            kotlin.jvm.internal.m.f(pendingIntent2, "pendingIntent");
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            kotlin.jvm.internal.m.e(intentSender2, "pendingIntent.intentSender");
            cVar2.a(new g.k(intentSender2, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.C = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            g.c cVar3 = this.f5700c;
            kotlin.jvm.internal.m.f(pendingIntent3, "pendingIntent");
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            kotlin.jvm.internal.m.e(intentSender3, "pendingIntent.intentSender");
            cVar3.a(new g.k(intentSender3, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.D = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            g.c cVar4 = this.f5701d;
            kotlin.jvm.internal.m.f(pendingIntent4, "pendingIntent");
            IntentSender intentSender4 = pendingIntent4.getIntentSender();
            kotlin.jvm.internal.m.e(intentSender4, "pendingIntent.intentSender");
            cVar4.a(new g.k(intentSender4, null, 0, 0));
        }
    }

    @Override // d.o, t2.e, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f5702e;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f5703f;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.C;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.D;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
    }
}
