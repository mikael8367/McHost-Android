package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j40 implements wr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ci f9272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PowerManager f9273c;

    public j40(Context context, ci ciVar) {
        this.f9271a = context;
        this.f9272b = ciVar;
        this.f9273c = (PowerManager) context.getSystemService("power");
    }

    @Override // com.google.android.gms.internal.ads.wr
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final JSONObject zzb(m40 m40Var) throws JSONException {
        boolean z2;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        di diVar = m40Var.f10463e;
        if (diVar == null) {
            jSONObject = new JSONObject();
        } else {
            ci ciVar = this.f9272b;
            if (ciVar.f6890b == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z8 = diVar.f7276a;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject3.put("afmaVersion", ciVar.f6892d).put("activeViewJSON", ciVar.f6890b).put("timestamp", m40Var.f10461c).put("adFormat", ciVar.f6889a).put("hashCode", ciVar.f6891c).put("isMraid", false).put("isStopped", false).put("isPaused", m40Var.f10460b).put("isNative", ciVar.f6893e).put("isScreenOn", this.f9273c.isInteractive());
            u7.k kVar = u7.k.C;
            z7.a aVar = kVar.f33315i;
            synchronized (aVar) {
                z2 = aVar.f36937a;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("appMuted", z2).put("appVolume", kVar.f33315i.a());
            Context context = this.f9271a;
            jSONObjectPut2.put("deviceVolume", z7.a.b(context.getApplicationContext()));
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            JSONObject jSONObjectPut3 = jSONObject3.put("windowVisibility", diVar.f7277b).put("isAttachedToWindow", z8);
            JSONObject jSONObject4 = new JSONObject();
            Rect rect = diVar.f7278c;
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("viewBox", jSONObject4.put("top", rect.top).put("bottom", rect.bottom).put("left", rect.left).put("right", rect.right));
            JSONObject jSONObject5 = new JSONObject();
            Rect rect2 = diVar.f7279d;
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("adBox", jSONObject5.put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
            JSONObject jSONObject6 = new JSONObject();
            Rect rect3 = diVar.f7280e;
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("globalVisibleBox", jSONObject6.put("top", rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put("right", rect3.right)).put("globalVisibleBoxVisible", diVar.f7281f);
            JSONObject jSONObject7 = new JSONObject();
            Rect rect4 = diVar.f7282g;
            JSONObject jSONObjectPut7 = jSONObjectPut6.put("localVisibleBox", jSONObject7.put("top", rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put("right", rect4.right)).put("localVisibleBoxVisible", diVar.f7283h);
            JSONObject jSONObject8 = new JSONObject();
            Rect rect5 = diVar.f7284i;
            jSONObjectPut7.put("hitBox", jSONObject8.put("top", rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put("right", rect5.right)).put("screenDensity", displayMetrics.density);
            jSONObject3.put("isVisible", m40Var.f10459a);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15043j2)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = diVar.f7285k;
                if (list != null) {
                    for (Rect rect6 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put("right", rect6.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(m40Var.f10462d)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
