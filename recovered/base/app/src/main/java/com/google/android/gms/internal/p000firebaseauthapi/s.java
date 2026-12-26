package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import cf.ii;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.ads.r9;
import com.google.android.recaptcha.internal.a;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import l.c;
import ra.e;
import w8.z;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends AsyncTask {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j0 f16783g = new j0("FirebaseAuth", new String[]{"GetAuthDomainTask"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f16786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri.Builder f16787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f16789f;

    public s(String str, String str2, Intent intent, e eVar, u uVar) {
        z.e(str);
        this.f16784a = str;
        this.f16789f = eVar;
        z.e(str2);
        z.h(intent);
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        z.e(stringExtra);
        Uri.Builder builderBuildUpon = Uri.parse(uVar.zza(stringExtra)).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendPath("getProjectConfig").appendQueryParameter("key", stringExtra).appendQueryParameter("androidPackageName", str);
        z.h(str2);
        builderAppendQueryParameter.appendQueryParameter("sha1Cert", str2);
        this.f16785b = builderBuildUpon.build().toString();
        this.f16786c = new WeakReference(uVar);
        this.f16787d = uVar.a(intent, str, str2);
        this.f16788e = intent.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    public static String a(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection.getResponseCode() < 400) {
                return null;
            }
            InputStream errorStream = httpURLConnection.getErrorStream();
            return errorStream == null ? "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again." : b8.U(new String(d(errorStream)));
        } catch (IOException e10) {
            j0 j0Var = f16783g;
            Log.w((String) j0Var.f6014c, j0Var.k("Error parsing error message from response body in getErrorMessageFromBody. ".concat(String.valueOf(e10)), new Object[0]));
            return null;
        }
    }

    public static boolean c(String str) {
        try {
            String host = new URI("https://" + str).getHost();
            return host != null && (host.endsWith("firebaseapp.com") || host.endsWith("web.app"));
        } catch (URISyntaxException e10) {
            f16783g.i(a.l("Error parsing URL for auth domain check: ", str, ". ", e10.getMessage()), new Object[0]);
        }
    }

    public static byte[] d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int i4 = inputStream.read(bArr);
                if (i4 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i4);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(v vVar) {
        String str;
        String str2;
        Uri.Builder builder;
        u uVar = (u) this.f16786c.get();
        if (vVar != null) {
            str = vVar.f16886a;
            str2 = vVar.f16887b;
        } else {
            str = null;
            str2 = null;
        }
        if (uVar == null) {
            f16783g.i("An error has occurred: the handler reference has returned null.", new Object[0]);
        } else if (TextUtils.isEmpty(str) || (builder = this.f16787d) == null) {
            uVar.b(ii.g0(str2));
        } else {
            builder.authority(str);
            uVar.d(builder.build(), this.f16784a, FirebaseAuth.getInstance(this.f16789f).f18338p);
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        String str = this.f16788e;
        j0 j0Var = f16783g;
        try {
            URL url = new URL(this.f16785b);
            u uVar = (u) this.f16786c.get();
            HttpURLConnection httpURLConnectionC = uVar.c(url);
            httpURLConnectionC.addRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpURLConnectionC.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
            httpURLConnectionC.setReadTimeout(60000);
            new d(uVar.zza(), this.f16789f, r9.j().k()).u(httpURLConnectionC);
            int responseCode = httpURLConnectionC.getResponseCode();
            if (responseCode != 200) {
                String strA = a(httpURLConnectionC);
                j0Var.i("Error getting project config. Failed with " + strA + " " + responseCode, new Object[0]);
                v vVar = new v();
                vVar.f16887b = strA;
                return vVar;
            }
            o0 o0Var = new o0();
            o0Var.zza(new String(d(httpURLConnectionC.getInputStream())));
            if (!TextUtils.isEmpty(str)) {
                if (o0Var.f16678a.contains(str)) {
                    v vVar2 = new v();
                    vVar2.f16886a = str;
                    return vVar2;
                }
                v vVar3 = new v();
                vVar3.f16887b = "UNAUTHORIZED_DOMAIN";
                return vVar3;
            }
            ArrayList arrayList = o0Var.f16678a;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                String str2 = (String) obj;
                if (c(str2)) {
                    v vVar4 = new v();
                    vVar4.f16886a = str2;
                    return vVar4;
                }
            }
            return null;
        } catch (j e10) {
            j0Var.i(c.h("ConversionException encountered: ", e10.getMessage()), new Object[0]);
            return null;
        } catch (IOException e11) {
            j0Var.i(c.h("IOException occurred: ", e11.getMessage()), new Object[0]);
            return null;
        } catch (NullPointerException e12) {
            j0Var.i(c.h("Null pointer encountered: ", e12.getMessage()), new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onCancelled(Object obj) {
        onPostExecute(null);
    }
}
