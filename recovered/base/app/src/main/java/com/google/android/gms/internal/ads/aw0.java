package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class aw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f6348a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WindowManager f6349b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Point f6350c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static zv0 f6351d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f6352e = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f6353f = Resources.getSystem().getDisplayMetrics().density;

    public static JSONObject a(int i4, int i10, int i11, int i12) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i4 / f6353f);
            jSONObject.put("y", i10 / f6353f);
            jSONObject.put("width", i11 / f6353f);
            jSONObject.put("height", i12 / f6353f);
            return jSONObject;
        } catch (JSONException e10) {
            bp1.r("Error with creating viewStateObject", e10);
            return jSONObject;
        }
    }

    public static void b(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e10) {
            StringBuilder sb2 = new StringBuilder(str.length() + 47);
            sb2.append("JSONException during JSONObject.put for name [");
            sb2.append(str);
            sb2.append("]");
            bp1.r(sb2.toString(), e10);
        }
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public static void d(JSONObject jSONObject) {
        float f10;
        WindowManager windowManager = f6349b;
        float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (windowManager == null) {
            f10 = 0.0f;
        } else {
            Point point = f6350c;
            if (point == null) {
                if (f6349b != null) {
                    point = new Point(0, 0);
                    f6349b.getDefaultDisplay().getRealSize(point);
                } else {
                    point = null;
                }
                f6350c = point;
            }
            if (point != null) {
                float f12 = point.x;
                float f13 = f6353f;
                f11 = f12 / f13;
                f10 = point.y / f13;
            } else {
                f10 = 0.0f;
            }
        }
        try {
            jSONObject.put("width", f11);
            jSONObject.put("height", f10);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7 A[LOOP:1: B:49:0x00c3->B:53:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc A[SYNTHETIC] */
    public static boolean e(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int i4;
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject != null && jSONObject2 != null) {
            String[] strArr = f6352e;
            int length = strArr.length;
            for (int i10 = 0; i10 < 4; i10++) {
                String str = strArr[i10];
                if (jSONObject.optDouble(str) == jSONObject2.optDouble(str)) {
                }
            }
            if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("isFriendlyObstructionFor");
                JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                if (jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                    if (jSONArrayOptJSONArray != null) {
                    }
                    if (jSONArrayOptJSONArray != null) {
                        for (i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                            if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                            }
                        }
                        return true;
                    }
                    while (i4 < jSONArrayOptJSONArray.length()) {
                        if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                        }
                    }
                    return true;
                }
                if ((jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) || (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray3.length() == jSONArrayOptJSONArray4.length())) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray3.length(); i11++) {
                        if (jSONArrayOptJSONArray3.optString(i11, "").equals(jSONArrayOptJSONArray4.optString(i11, ""))) {
                        }
                    }
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 == null) {
                        return true;
                    }
                    if ((jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 == null) || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray.length() == jSONArrayOptJSONArray2.length())) {
                        while (i4 < jSONArrayOptJSONArray.length()) {
                            if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
