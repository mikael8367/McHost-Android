package x9;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f35389a;

    public /* synthetic */ b1(j1 j1Var) {
        this.f35389a = j1Var;
    }

    public boolean a() {
        j1 j1Var = this.f35389a;
        try {
            b4.n nVarA = d9.b.a(j1Var.f35593a);
            if (nVarA != null) {
                return nVarA.c(128, "com.android.vending").versionCode >= 80837300;
            }
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.e("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.J.f(e10, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }

    @Override // x9.m2
    public void b(int i4, Throwable th2, byte[] bArr) {
        int i10;
        t0 t0Var;
        t0 t0Var2;
        j1 j1Var = this.f35389a;
        t0 t0Var3 = j1Var.f35599f;
        if (i4 != 200 && i4 != 204) {
            i10 = 304;
            if (i4 != 304) {
                i10 = i4;
            }
            j1.l(t0Var3);
            t0Var3.E.g("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th2);
        }
        i10 = i4;
        if (th2 == null) {
            a1 a1Var = j1Var.f35598e;
            j1.j(a1Var);
            a1Var.P.b(true);
            if (bArr == null || bArr.length == 0) {
                j1.l(t0Var3);
                t0Var3.I.e("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString("deeplink", "");
                if (TextUtils.isEmpty(strOptString)) {
                    j1.l(t0Var3);
                    t0Var3.I.e("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", "");
                String strOptString3 = jSONObject.optString("gbraid", "");
                String strOptString4 = jSONObject.optString("gad_source", "");
                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                e4 e4Var = j1Var.E;
                j1.j(e4Var);
                j1 j1Var2 = (j1) e4Var.f20791a;
                if (TextUtils.isEmpty(strOptString)) {
                    t0Var2 = t0Var3;
                } else {
                    Context context = j1Var2.f35593a;
                    t0Var2 = t0Var3;
                    try {
                        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                            if (!TextUtils.isEmpty(strOptString3)) {
                                bundle.putString("gbraid", strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                bundle.putString("gad_source", strOptString4);
                            }
                            bundle.putString("gclid", strOptString2);
                            bundle.putString("_cis", "ddp");
                            j1Var.I.F("auto", bundle, "_cmp");
                            if (TextUtils.isEmpty(strOptString)) {
                                return;
                            }
                            try {
                                SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                editorEdit.putString("deeplink", strOptString);
                                editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                                if (editorEdit.commit()) {
                                    Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                    Context context2 = j1Var2.f35593a;
                                    if (Build.VERSION.SDK_INT < 34) {
                                        context2.sendBroadcast(intent);
                                        return;
                                    } else {
                                        context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                        return;
                                    }
                                }
                                return;
                            } catch (RuntimeException e10) {
                                t0 t0Var4 = ((j1) e4Var.f20791a).f35599f;
                                j1.l(t0Var4);
                                t0Var4.f35750f.f(e10, "Failed to persist Deferred Deep Link. exception");
                                return;
                            }
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        t0Var = t0Var2;
                        j1.l(t0Var);
                        t0Var.f35750f.f(e, "Failed to parse the Deferred Deep Link response. exception");
                        return;
                    }
                }
                j1.l(t0Var2);
                t0Var = t0Var2;
                try {
                    t0Var.E.h("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                    return;
                } catch (JSONException e12) {
                    e = e12;
                    j1.l(t0Var);
                    t0Var.f35750f.f(e, "Failed to parse the Deferred Deep Link response. exception");
                    return;
                }
            } catch (JSONException e13) {
                e = e13;
                t0Var = t0Var3;
            }
        }
        j1.l(t0Var3);
        t0Var3.E.g("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th2);
    }

    public b1(z3 z3Var) {
        this.f35389a = z3Var.H;
    }
}
