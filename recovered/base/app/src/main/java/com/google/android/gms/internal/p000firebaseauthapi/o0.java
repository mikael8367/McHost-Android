package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f16678a = new ArrayList();

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public y zza(String str) throws j {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f16678a = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("authorizedDomains");
            if (jSONArrayOptJSONArray != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    this.f16678a.add(jSONArrayOptJSONArray.getString(i4));
                }
            }
            return this;
        } catch (JSONException e10) {
            throw b8.h(e10, "o0", str);
        }
    }
}
