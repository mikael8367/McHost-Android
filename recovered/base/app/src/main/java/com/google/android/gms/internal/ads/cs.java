package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cs implements y41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6983c;

    public /* synthetic */ cs(int i4, Object obj, Object obj2) {
        this.f6981a = i4;
        this.f6982b = obj;
        this.f6983c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final Object apply(Object obj) {
        switch (this.f6981a) {
            case 0:
                rr rrVar = (rr) obj;
                rrVar.f((String) this.f6982b, (tp) this.f6983c);
                return rrVar;
            case 1:
                rc0 rc0Var = (rc0) this.f6982b;
                JSONObject jSONObject = (JSONObject) this.f6983c;
                List list = (List) obj;
                rc0Var.getClass();
                if (list == null || list.isEmpty()) {
                    return null;
                }
                String strOptString = jSONObject.optString("text");
                Integer numC = rc0.c("bg_color", jSONObject);
                Integer numC2 = rc0.c("text_color", jSONObject);
                int iOptInt = jSONObject.optInt("text_size", -1);
                jSONObject.optBoolean("allow_pub_rendering");
                int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
                return new tn(strOptString, list, numC, numC2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, rc0Var.f12382h.f14602e);
            default:
                h8.i iVar = (h8.i) this.f6982b;
                List<Uri> list2 = (List) this.f6983c;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                for (Uri uri : list2) {
                    if (!h8.i.m4(uri, iVar.V, iVar.W) || TextUtils.isEmpty(str)) {
                        arrayList.add(uri);
                    } else {
                        arrayList.add(h8.i.p4(uri, "nas", str));
                    }
                }
                return arrayList;
        }
    }
}
