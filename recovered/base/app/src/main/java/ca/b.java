package ca;

import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import i3.l;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.jvm.internal.m;
import org.json.JSONException;
import org.json.JSONObject;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f3084f;

    public b(String id2, String idToken, String str, String str2, String str3, Uri uri, String str4) {
        m.f(id2, "id");
        m.f(idToken, "idToken");
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", id2);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", idToken);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str2);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str3);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str4);
        bundle.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
        super(bundle, "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL");
        this.f3081c = id2;
        this.f3082d = idToken;
        this.f3083e = str;
        this.f3084f = uri;
        if (id2.length() <= 0) {
            throw new IllegalArgumentException("id should not be empty");
        }
        if (idToken.length() <= 0) {
            throw new IllegalArgumentException("idToken should not be empty");
        }
        List listH0 = k.H0(idToken, new String[]{"."});
        if (listH0.size() != 3) {
            throw new IllegalArgumentException("Invalid token format");
        }
        try {
            byte[] bArrDecode = Base64.decode((String) listH0.get(1), 8);
            m.c(bArrDecode);
            Charset UTF_8 = StandardCharsets.UTF_8;
            m.e(UTF_8, "UTF_8");
            JSONObject jSONObject = new JSONObject(new String(bArrDecode, UTF_8));
            jSONObject.optString("email").getClass();
            String strOptString = jSONObject.optString("sub");
            if ((strOptString.length() == 0 ? null : strOptString) != null) {
            } else {
                throw new IllegalArgumentException("ID token missing required field: sub");
            }
        } catch (JSONException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
