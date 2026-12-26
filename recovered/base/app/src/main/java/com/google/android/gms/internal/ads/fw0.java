package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fw0 extends dw0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f8101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f8102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8104f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw0(bc0 bc0Var, HashSet hashSet, JSONObject jSONObject, long j, int i4) {
        super(bc0Var);
        this.f8104f = i4;
        this.f8101c = new HashSet(hashSet);
        this.f8102d = jSONObject;
        this.f8103e = j;
    }

    @Override // com.google.android.gms.internal.ads.dw0
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        kv0 kv0Var;
        switch (this.f8104f) {
            case 0:
                b(str);
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (kv0Var = kv0.f9925c) != null) {
                    for (uu0 uu0Var : Collections.unmodifiableCollection(kv0Var.f9926a)) {
                        if (this.f8101c.contains(uu0Var.f13692g)) {
                            uv0 uv0Var = uu0Var.f13689d;
                            if (this.f8103e >= uv0Var.f13700c) {
                                uv0Var.f13701d = 2;
                                bc1.f6539d.u(uv0Var.c(), "setNativeViewHierarchy", str, uv0Var.f13698a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    public void b(String str) {
        kv0 kv0Var = kv0.f9925c;
        if (kv0Var != null) {
            for (uu0 uu0Var : Collections.unmodifiableCollection(kv0Var.f9926a)) {
                if (this.f8101c.contains(uu0Var.f13692g)) {
                    uv0 uv0Var = uu0Var.f13689d;
                    if (this.f8103e >= uv0Var.f13700c && uv0Var.f13701d != 3) {
                        uv0Var.f13701d = 3;
                        bc1.f6539d.u(uv0Var.c(), "setNativeViewHierarchy", str, uv0Var.f13698a);
                    }
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f8104f) {
            case 0:
                return this.f8102d.toString();
            default:
                bc0 bc0Var = this.f7443b;
                JSONObject jSONObject = (JSONObject) bc0Var.f6535b;
                JSONObject jSONObject2 = this.f8102d;
                if (aw0.e(jSONObject2, jSONObject)) {
                    return null;
                }
                bc0Var.f6535b = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.dw0, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f8104f) {
            case 0:
                String str = (String) obj;
                b(str);
                super.onPostExecute(str);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
