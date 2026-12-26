package com.google.android.gms.internal.p000firebaseauthapi;

import b9.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f16586a;

    public l0(int i4, ArrayList arrayList) {
        switch (i4) {
            case 1:
                if (!arrayList.isEmpty()) {
                    this.f16586a = Collections.unmodifiableList(arrayList);
                } else {
                    this.f16586a = Collections.EMPTY_LIST;
                }
                break;
            default:
                this.f16586a = Collections.unmodifiableList(arrayList);
                break;
        }
    }

    public static l0 a(JSONArray jSONArray) throws JSONException {
        s0 s0Var;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new l0(1, new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            if (jSONObject == null) {
                s0Var = new s0();
            } else {
                String strA = c.a(jSONObject.optString("federatedId"));
                String strA2 = c.a(jSONObject.optString("displayName"));
                String strA3 = c.a(jSONObject.optString("photoUrl"));
                String strA4 = c.a(jSONObject.optString("providerId"));
                String strA5 = c.a(jSONObject.optString("phoneNumber"));
                String strA6 = c.a(jSONObject.optString("email"));
                s0 s0Var2 = new s0();
                s0Var2.f16790a = strA;
                s0Var2.f16791b = strA2;
                s0Var2.f16792c = strA3;
                s0Var2.f16793d = strA4;
                s0Var2.f16794e = null;
                s0Var2.f16795f = strA5;
                s0Var2.f16796g = strA6;
                s0Var = s0Var2;
            }
            arrayList.add(s0Var);
        }
        return new l0(1, arrayList);
    }

    public l0() {
        this.f16586a = new ArrayList();
    }
}
