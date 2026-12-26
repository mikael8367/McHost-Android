package com.google.firebase.auth.internal;

import ab.o;
import ab.s;
import ab.t;
import ab.v;
import ab.w;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import bc.b;
import cf.ii;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.f0;
import com.google.android.gms.internal.p000firebaseauthapi.g3;
import com.google.android.gms.internal.p000firebaseauthapi.u;
import com.google.android.gms.internal.p000firebaseauthapi.y0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import g4.p;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import ra.e;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class GenericIdpActivity extends p implements u {
    public static long C;
    public static final s D = s.f371c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18343f = false;

    /* JADX WARN: Bottom block not found for handler: all -> 0x0225 */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.net.Uri.Builder a(android.content.Intent r19, java.lang.String r20, java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.auth.internal.GenericIdpActivity.a(android.content.Intent, java.lang.String, java.lang.String):android.net.Uri$Builder");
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
            Log.e("GenericIdpActivity", "Error generating URL connection");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final void d(Uri uri, String str, b bVar) {
        if (bVar.get() != null) {
            throw new ClassCastException();
        }
        Task taskForResult = Tasks.forResult(uri);
        zu zuVar = new zu();
        zuVar.f15778a = this;
        zuVar.f15779b = str;
        taskForResult.addOnCompleteListener(zuVar);
    }

    public final void j(Status status) {
        C = 0L;
        this.f18343f = false;
        Intent intent = new Intent();
        HashMap map = t.f374a;
        Parcel parcelObtain = Parcel.obtain();
        status.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", bArrMarshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (q4.b.a(this).b(intent)) {
            D.a(this);
        } else {
            o.a(getApplicationContext(), status);
        }
        finish();
    }

    public final void k() {
        C = 0L;
        this.f18343f = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (q4.b.a(this).b(intent)) {
            D.a(this);
        } else {
            o.a(this, ii.g0("WEB_CONTEXT_CANCELED"));
        }
        finish();
    }

    @Override // g4.p, d.o, t2.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("GenericIdpActivity", "Could not do operation - unknown action: " + action);
            k();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - C < DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
            Log.e("GenericIdpActivity", "Could not start operation - already in progress");
            return;
        }
        C = jCurrentTimeMillis;
        if (bundle != null) {
            this.f18343f = bundle.getBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN");
        }
    }

    @Override // d.o, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // g4.p, android.app.Activity
    public final void onResume() {
        v vVar;
        super.onResume();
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
            String stringExtra2 = intent.getStringExtra("eventId");
            String packageName = getPackageName();
            boolean booleanExtra = intent.getBooleanExtra("encryptionEnabled", true);
            synchronized (w.f380a) {
                z.e(packageName);
                z.e(stringExtra2);
                SharedPreferences sharedPreferencesA = w.a(this, packageName);
                String str = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".SESSION_ID";
                String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
                String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".PROVIDER_ID";
                String str4 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
                String string = sharedPreferencesA.getString(str, null);
                String string2 = sharedPreferencesA.getString(str2, null);
                String string3 = sharedPreferencesA.getString(str3, null);
                String string4 = sharedPreferencesA.getString("com.google.firebase.auth.api.gms.config.tenant.id", null);
                String string5 = sharedPreferencesA.getString(str4, null);
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                editorEdit.remove(str);
                editorEdit.remove(str2);
                editorEdit.remove(str3);
                editorEdit.remove(str4);
                editorEdit.apply();
                vVar = (string == null || string2 == null || string3 == null) ? null : new v(string, string2, string3, string4, string5, 0);
            }
            if (vVar == null) {
                k();
            }
            if (booleanExtra) {
                stringExtra = zu.q(getApplicationContext(), e.e(vVar.f379e).f()).t(stringExtra);
            }
            y0 y0Var = new y0();
            z.h(vVar);
            String str5 = vVar.f375a;
            z.e(str5);
            y0Var.H = str5;
            z.e(stringExtra);
            y0Var.I = stringExtra;
            String str6 = vVar.f377c;
            z.e(str6);
            y0Var.f16963e = str6;
            y0Var.E = true;
            y0Var.C = "providerId=".concat(str6);
            String str7 = vVar.f378d;
            String str8 = vVar.f376b;
            y0Var.J = str7;
            if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(str8) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(str8) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(str8)) {
                Log.e("GenericIdpActivity", "unsupported operation: ".concat(str8));
                k();
                return;
            }
            C = 0L;
            this.f18343f = false;
            Intent intent2 = new Intent();
            Parcel parcelObtain = Parcel.obtain();
            y0Var.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            intent2.putExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", bArrMarshall);
            intent2.putExtra("com.google.firebase.auth.internal.OPERATION", str8);
            intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
            if (q4.b.a(this).b(intent2)) {
                D.a(this);
            } else {
                SharedPreferences.Editor editorEdit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
                Parcel parcelObtain2 = Parcel.obtain();
                y0Var.writeToParcel(parcelObtain2, 0);
                byte[] bArrMarshall2 = parcelObtain2.marshall();
                parcelObtain2.recycle();
                editorEdit2.putString("verifyAssertionRequest", bArrMarshall2 != null ? Base64.encodeToString(bArrMarshall2, 10) : null);
                editorEdit2.putString("operation", str8);
                editorEdit2.putString("tenantId", str7);
                editorEdit2.putLong("timestamp", System.currentTimeMillis());
                editorEdit2.commit();
            }
            finish();
            return;
        }
        if (this.f18343f) {
            k();
            return;
        }
        String packageName2 = getPackageName();
        try {
            String lowerCase = b9.b.c(b9.b.h(this, packageName2)).toLowerCase(Locale.US);
            e eVarE = e.e(getIntent().getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME"));
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(eVarE);
            q.e eVar = f0.f16408a;
            eVarE.a();
            if (eVar.containsKey(eVarE.f31528c.f31540a)) {
                eVarE.a();
                f0.a(eVarE.f31528c.f31540a);
                throw null;
            }
            new com.google.android.gms.internal.p000firebaseauthapi.s(packageName2, lowerCase, getIntent(), eVarE, this).executeOnExecutor(firebaseAuth.f18340r, new Void[0]);
            this.f18343f = true;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("GenericIdpActivity", "Could not get package signature: " + packageName2 + " " + String.valueOf(e10));
            k();
        }
    }

    @Override // d.o, t2.e, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN", this.f18343f);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final String zza(String str) {
        String strX = b8.X("firebear.identityToolkit");
        if (TextUtils.isEmpty(strX)) {
            f0.b(str);
            return "https://www.googleapis.com/identitytoolkit/v3/relyingparty";
        }
        Log.e("GenericIdpActivity", "Found hermetic configuration for identityToolkit URL: " + strX);
        return strX;
    }
}
