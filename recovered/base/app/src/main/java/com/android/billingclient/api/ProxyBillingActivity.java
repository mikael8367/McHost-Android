package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.x;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ResultReceiver f5692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5697f;

    public static c4 a(Intent intent, int i4) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return c4.NULL_BUNDLE_IN_ACTIVITY_RESULT;
            }
            return i4 == 5 ? c4.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : c4.REASON_UNSPECIFIED;
        }
        if (i4 == -1) {
            return c4.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i4 == 0) {
            return c4.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i4 != 3) {
            return i4 != 4 ? c4.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : c4.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
        }
        return c4.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
    }

    public final Intent b(c4 c4Var, long j) {
        Intent intentC = c();
        intentC.putExtra("RESPONSE_CODE", 6);
        intentC.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        BillingResult billingResultI = f0.i(6, "An internal error occurred.");
        int i4 = zzcy.zza;
        intentC.putExtra("FAILURE_LOGGING_PAYLOAD", zzcy.zzb(c4Var, 2, billingResultI, null, f4.BROADCAST_ACTION_UNSPECIFIED).b());
        intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentC.putExtra("billingClientTransactionId", j);
        intentC.putExtra("wasServiceAutoReconnected", this.f5697f);
        return intentC;
    }

    public final Intent c() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r10
      0x0070: PHI (r10v1 int) = (r10v0 int), (r10v16 int) binds: [B:27:0x006b, B:29:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0070, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x008c, please report this as an issue */
    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i10, Intent intent) {
        boolean z2;
        int responseCode;
        int i11;
        String string;
        Intent intentC;
        int i12;
        ResultReceiver resultReceiver;
        Bundle extras;
        super.onActivityResult(i4, i10, intent);
        if (i4 == 100) {
            if (intent == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            responseCode = x.e(intent, "ProxyBillingActivity").getResponseCode();
            i11 = -1;
            if (i10 != -1) {
                x.h("ProxyBillingActivity", "Activity finished with resultCode " + i10 + " and billing's responseCode: " + responseCode);
                i11 = i10;
            } else if (responseCode != 0) {
                i10 = -1;
                x.h("ProxyBillingActivity", "Activity finished with resultCode " + i10 + " and billing's responseCode: " + responseCode);
                i11 = i10;
            }
            if (true != z2) {
                x.h("ProxyBillingActivity", "Got null data with resultCode " + i11 + "!");
            } else if (intent.getExtras() == null) {
                x.h("ProxyBillingActivity", "Got null bundle!");
            }
            if (a(intent, i11).equals(c4.REASON_UNSPECIFIED)) {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent2 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent2.setPackage(getApplicationContext().getPackageName());
                    intent2.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent2.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentC = intent2;
                } else {
                    intentC = c();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.f5696e);
                intentC.putExtra("wasServiceAutoReconnected", this.f5697f);
            } else {
                intentC = b(a(intent, i11), this.f5696e);
            }
            if (i4 == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i4 == 110) {
            if (intent == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            responseCode = x.e(intent, "ProxyBillingActivity").getResponseCode();
            i11 = -1;
            if (i10 != -1) {
                x.h("ProxyBillingActivity", "Activity finished with resultCode " + i10 + " and billing's responseCode: " + responseCode);
                i11 = i10;
            } else if (responseCode != 0) {
                i10 = -1;
                x.h("ProxyBillingActivity", "Activity finished with resultCode " + i10 + " and billing's responseCode: " + responseCode);
                i11 = i10;
            }
            if (true != z2) {
                x.h("ProxyBillingActivity", "Got null data with resultCode " + i11 + "!");
            } else if (intent.getExtras() == null) {
                x.h("ProxyBillingActivity", "Got null bundle!");
            }
            if (a(intent, i11).equals(c4.REASON_UNSPECIFIED)) {
                intentC = b(a(intent, i11), this.f5696e);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent3 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent3.setPackage(getApplicationContext().getPackageName());
                    intent3.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent3.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentC = intent3;
                } else {
                    intentC = c();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.f5696e);
                intentC.putExtra("wasServiceAutoReconnected", this.f5697f);
            }
            if (i4 == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i4 == 101) {
            if (intent == null) {
                x.h("ProxyBillingActivity", "Got null intent!");
            } else {
                int i13 = x.f18143a;
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    x.h("ProxyBillingActivity", "Unexpected null bundle received!");
                } else {
                    i12 = extras2.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                }
                resultReceiver = this.f5692a;
                if (resultReceiver != null) {
                    if (intent == null) {
                        extras = null;
                    } else {
                        extras = intent.getExtras();
                    }
                    resultReceiver.send(i12, extras);
                }
            }
            i12 = 0;
            resultReceiver = this.f5692a;
            if (resultReceiver != null) {
                if (intent == null) {
                    extras = null;
                } else {
                    extras = intent.getExtras();
                }
                resultReceiver.send(i12, extras);
            }
        } else {
            x.h("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i4 + "; skipping...");
        }
        this.f5693b = false;
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            x.g("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f5693b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f5692a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f5694c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f5695d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f5696e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f5697f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        x.g("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f5695d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f5694c = true;
                this.f5695d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f5692a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f5695d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f5696e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f5697f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f5693b = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f5695d, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e10) {
            x.i("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e10);
            ResultReceiver resultReceiver = this.f5692a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentB = b(c4.INTENT_SENDER_EXCEPTION, this.f5696e);
                if (this.f5694c) {
                    intentB.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentB);
            }
            this.f5693b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f5693b) {
            Intent intentC = c();
            intentC.putExtra("RESPONSE_CODE", 1);
            intentC.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f5694c) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i4 = this.f5695d;
            if (i4 == 110 || i4 == 100) {
                intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentC.putExtra("billingClientTransactionId", this.f5696e);
            }
            sendBroadcast(intentC);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f5692a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f5693b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f5694c);
        bundle.putInt("activity_code", this.f5695d);
        bundle.putLong("billingClientTransactionId", this.f5696e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f5697f);
    }
}
