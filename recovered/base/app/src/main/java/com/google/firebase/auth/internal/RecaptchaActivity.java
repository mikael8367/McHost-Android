package com.google.firebase.auth.internal;

import ab.s;
import ab.t;
import ab.w;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import bc.b;
import cf.ii;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.f0;
import com.google.android.gms.internal.p000firebaseauthapi.g3;
import com.google.android.gms.internal.p000firebaseauthapi.u;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.services.core.network.model.HttpRequest;
import g4.p;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import ra.e;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class RecaptchaActivity extends p implements u {
    public static long C;
    public static final s D = s.f371c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18344f = false;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final Uri.Builder a(Intent intent, String str, String str2) {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).appendPath("__").appendPath("auth").appendPath("handler");
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String string = UUID.randomUUID().toString();
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        e eVarE = e.e(stringExtra3);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(eVarE);
        w wVar = w.f380a;
        Context applicationContext = getApplicationContext();
        synchronized (wVar) {
            z.e(str);
            z.e(string);
            SharedPreferences sharedPreferencesA = w.a(applicationContext, str);
            w.b(sharedPreferencesA);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string + ".OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string + ".FIREBASE_APP_NAME", stringExtra3);
            editorEdit.apply();
        }
        String strS = zu.q(getApplicationContext(), eVarE.f()).s();
        String strU = null;
        if (TextUtils.isEmpty(strS)) {
            Log.e("RecaptchaActivity", "Could not generate an encryption key for reCAPTCHA - cancelling flow.");
            j(ii.g0("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
            return null;
        }
        synchronized (firebaseAuth.f18330g) {
        }
        if (TextUtils.isEmpty(null)) {
            strU = g3.u();
        }
        builderAppendPath.appendQueryParameter("apiKey", stringExtra).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", str).appendQueryParameter("hl", strU).appendQueryParameter("eventId", string).appendQueryParameter("v", "X" + stringExtra2).appendQueryParameter("eid", "p").appendQueryParameter("appName", stringExtra3).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", strS);
        return builderAppendPath;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final void b(Status status) {
        if (status == null) {
            k();
        } else {
            j(status);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final HttpURLConnection c(URL url) {
        try {
            synchronized (g3.class) {
            }
            return (HttpURLConnection) url.openConnection();
        } catch (IOException unused) {
            u.f16851o.i("Error generating connection", new Object[0]);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final void d(Uri uri, String str, b bVar) {
        if (bVar.get() != null) {
            throw new ClassCastException();
        }
        Task taskForResult = Tasks.forResult(uri);
        oa0 oa0Var = new oa0(4, false);
        oa0Var.f11258b = this;
        oa0Var.f11259c = str;
        taskForResult.addOnCompleteListener(oa0Var);
    }

    public final void j(Status status) {
        C = 0L;
        this.f18344f = false;
        Intent intent = new Intent();
        HashMap map = t.f374a;
        Parcel parcelObtain = Parcel.obtain();
        status.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", bArrMarshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        q4.b.a(this).b(intent);
        D.a(this);
        finish();
    }

    public final void k() {
        C = 0L;
        this.f18344f = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        q4.b.a(this).b(intent);
        D.a(this);
        finish();
    }

    @Override // g4.p, d.o, t2.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("RecaptchaActivity", "Could not do operation - unknown action: " + action);
            k();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - C < DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
            Log.e("RecaptchaActivity", "Could not start operation - already in progress");
            return;
        }
        C = jCurrentTimeMillis;
        if (bundle != null) {
            this.f18344f = bundle.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
        }
    }

    @Override // d.o, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // g4.p, android.app.Activity
    public final void onResume() {
        RecaptchaActivity recaptchaActivity;
        super.onResume();
        String str = null;
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                j(t.a(intent.getStringExtra("firebaseError")));
                return;
            }
            if (!intent.hasExtra("link") || !intent.hasExtra("eventId")) {
                k();
                return;
            }
            String stringExtra = intent.getStringExtra("link");
            w wVar = w.f380a;
            Context applicationContext = getApplicationContext();
            String packageName = getPackageName();
            String stringExtra2 = intent.getStringExtra("eventId");
            synchronized (wVar) {
                z.e(packageName);
                z.e(stringExtra2);
                SharedPreferences sharedPreferencesA = w.a(applicationContext, packageName);
                String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
                String string = sharedPreferencesA.getString(str2, null);
                String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
                String string2 = sharedPreferencesA.getString(str3, null);
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                editorEdit.remove(str2);
                editorEdit.remove(str3);
                editorEdit.apply();
                if (!TextUtils.isEmpty(string)) {
                    str = string2;
                }
            }
            if (TextUtils.isEmpty(str)) {
                Log.e("RecaptchaActivity", "Failed to find registration for this event - failing to prevent session injection.");
                j(ii.g0("Failed to find registration for this reCAPTCHA event"));
            }
            if (intent.getBooleanExtra("encryptionEnabled", true)) {
                stringExtra = zu.q(getApplicationContext(), e.e(str).f()).t(stringExtra);
            }
            String queryParameter = Uri.parse(stringExtra).getQueryParameter("recaptchaToken");
            C = 0L;
            this.f18344f = false;
            Intent intent2 = new Intent();
            intent2.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", queryParameter);
            intent2.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
            if (q4.b.a(this).b(intent2)) {
                D.a(this);
            } else {
                SharedPreferences.Editor editorEdit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
                editorEdit2.putString("recaptchaToken", queryParameter);
                editorEdit2.putString("operation", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                editorEdit2.putLong("timestamp", System.currentTimeMillis());
                editorEdit2.commit();
            }
            finish();
            return;
        }
        if (this.f18344f) {
            k();
            return;
        }
        Intent intent3 = getIntent();
        String packageName2 = getPackageName();
        try {
            String lowerCase = b9.b.c(b9.b.h(this, packageName2)).toLowerCase(Locale.US);
            e eVarE = e.e(intent3.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(eVarE);
            q.e eVar = f0.f16408a;
            eVarE.a();
            if (eVar.containsKey(eVarE.f31528c.f31540a)) {
                eVarE.a();
                f0.a(eVarE.f31528c.f31540a);
                throw null;
            }
            recaptchaActivity = this;
            new com.google.android.gms.internal.p000firebaseauthapi.s(packageName2, lowerCase, intent3, eVarE, recaptchaActivity).executeOnExecutor(firebaseAuth.f18340r, new Void[0]);
            recaptchaActivity.f18344f = true;
        } catch (PackageManager.NameNotFoundException e10) {
            recaptchaActivity = this;
            Log.e("RecaptchaActivity", "Could not get package signature: " + packageName2 + " " + String.valueOf(e10));
            k();
        }
    }

    @Override // d.o, t2.e, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f18344f);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final String zza(String str) {
        String strX = b8.X("firebear.identityToolkit");
        if (TextUtils.isEmpty(strX)) {
            f0.b(str);
            return "https://www.googleapis.com/identitytoolkit/v3/relyingparty";
        }
        Log.e("RecaptchaActivity", "Found hermetic configuration for identityToolkit URL: " + strX);
        return strX;
    }
}
