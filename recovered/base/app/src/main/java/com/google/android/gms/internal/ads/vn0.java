package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13950b;

    public /* synthetic */ vn0(HashMap map, int i4) {
        this.f13949a = i4;
        this.f13950b = map;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        switch (this.f13949a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                HashMap map = this.f13950b;
                if (!map.isEmpty()) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14898a9)).booleanValue()) {
                        hb1 hb1VarA = kb1.A();
                        for (Map.Entry entry : map.entrySet()) {
                            ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
                            if (!arrayDeque.isEmpty()) {
                                cf0 cf0Var = (cf0) entry.getKey();
                                int i4 = cf0Var.f6865b;
                                int i10 = 1;
                                if (i4 != 0) {
                                    if (i4 != 1) {
                                        i10 = 3;
                                        if (i4 != 2) {
                                            i10 = i4 != 3 ? 0 : 4;
                                        }
                                    } else {
                                        i10 = 2;
                                    }
                                }
                                if (i10 != 0) {
                                    fb1 fb1VarZ = gb1.z();
                                    long j = cf0Var.f6864a;
                                    fb1VarZ.c();
                                    ((gb1) fb1VarZ.f6964b).A(j);
                                    fb1VarZ.c();
                                    ((gb1) fb1VarZ.f6964b).B(i10);
                                    gb1 gb1Var = (gb1) fb1VarZ.e();
                                    ib1 ib1VarZ = jb1.z();
                                    ib1VarZ.c();
                                    ((jb1) ib1VarZ.f6964b).A(gb1Var);
                                    ib1VarZ.c();
                                    ((jb1) ib1VarZ.f6964b).B(arrayDeque);
                                    hb1VarA.c();
                                    ((kb1) hb1VarA.f6964b).B((jb1) ib1VarZ.e());
                                }
                            }
                        }
                        kb1 kb1Var = (kb1) hb1VarA.e();
                        if (kb1Var.z() > 0) {
                            bundle.putString("ods", Base64.encodeToString(kb1Var.b(), 11));
                        }
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        for (Map.Entry entry2 : map.entrySet()) {
                            ArrayDeque arrayDeque2 = (ArrayDeque) entry2.getValue();
                            if (!arrayDeque2.isEmpty()) {
                                cf0 cf0Var2 = (cf0) entry2.getKey();
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("id", cf0Var2.f6864a);
                                    jSONObject.put("event_type", cf0Var2.f6865b);
                                    JSONArray jSONArray2 = new JSONArray();
                                    Iterator it = arrayDeque2.iterator();
                                    while (it.hasNext()) {
                                        jSONArray2.put((Long) it.next());
                                    }
                                    jSONObject.put("timestamps", jSONArray2);
                                    jSONArray.put(jSONObject);
                                } catch (JSONException e10) {
                                    z7.z.l("Failed putting the on-device storage record.", e10);
                                }
                            }
                        }
                        if (jSONArray.length() > 0) {
                            bundle.putString("on_device_storage_records", jSONArray.toString());
                        }
                    }
                    break;
                }
                break;
            default:
                try {
                    ((JSONObject) obj).put("video_decoders", v7.p.f34156g.f34157a.k(this.f13950b));
                } catch (JSONException e11) {
                    z7.z.k("Could not encode video decoder properties: ".concat(String.valueOf(e11.getMessage())));
                }
                break;
        }
    }
}
