package androidx.credentials.playservices.controllers.identitycredentials;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.m;
import o3.a;
import o3.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class IdentityCredentialApiHiddenActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ResultReceiver f1254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1255b;

    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i10, Intent intent) {
        super.onActivityResult(i4, i10, intent);
        ResultReceiver resultReceiver = this.f1254a;
        if (resultReceiver != null) {
            int i11 = b.f28530d;
            a.c(resultReceiver, i4, i10, intent);
        }
        this.f1255b = false;
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws IntentSender.SendIntentException {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f1254a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        String stringExtra = getIntent().getStringExtra("EXTRA_ERROR_NAME");
        if (stringExtra == null) {
            finish();
            return;
        }
        if (bundle != null) {
            this.f1255b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f1255b) {
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("EXTRA_FLOW_PENDING_INTENT");
        if (pendingIntent != null) {
            this.f1255b = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), b.f28529c, null, 0, 0, 0, null);
            return;
        }
        ResultReceiver resultReceiver2 = this.f1254a;
        if (resultReceiver2 != null) {
            int i4 = b.f28530d;
            a.b(resultReceiver2, stringExtra, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR);
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        m.f(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f1255b);
        super.onSaveInstanceState(outState);
    }
}
