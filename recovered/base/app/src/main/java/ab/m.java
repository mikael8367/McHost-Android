package ab;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.p000firebaseauthapi.c5;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f362a = new j0("JSONParser", new String[0]);

    public static ArrayList a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            Object objC = jSONArray.get(i4);
            if (objC instanceof JSONArray) {
                objC = a((JSONArray) objC);
            } else if (objC instanceof JSONObject) {
                objC = c((JSONObject) objC);
            }
            arrayList.add(objC);
        }
        return arrayList;
    }

    public static Map b(String str) {
        w8.z.e(str);
        c5 c5Var = new c5('.');
        i7 i7Var = new i7(16, false);
        i7Var.f16515b = c5Var;
        List listT = new j0(i7Var).t(str);
        if (listT.size() < 2) {
            f362a.i("Invalid idToken ".concat(str), new Object[0]);
            return new HashMap();
        }
        String str2 = (String) listT.get(1);
        q.e eVarD = d(new String(str2 == null ? null : Base64.decode(str2, 11), StandardCharsets.UTF_8));
        return eVarD == null ? new HashMap() : eVarD;
    }

    public static q.e c(JSONObject jSONObject) throws JSONException {
        q.e eVar = new q.e(0);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objC = jSONObject.get(next);
            if (objC instanceof JSONArray) {
                objC = a((JSONArray) objC);
            } else if (objC instanceof JSONObject) {
                objC = c((JSONObject) objC);
            }
            eVar.put(next, objC);
        }
        return eVar;
    }

    public static q.e d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject != JSONObject.NULL) {
                return c(jSONObject);
            }
            return null;
        } catch (Exception e10) {
            Log.d("JSONParser", "Failed to parse JSONObject into Map.");
            throw new com.google.android.gms.internal.p000firebaseauthapi.e(e10);
        }
    }
}
