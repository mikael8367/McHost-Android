package oe;

import android.content.res.Resources;
import android.graphics.Point;
import android.util.Log;
import android.view.WindowManager;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WindowManager f28635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f28636b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f28637c = Resources.getSystem().getDisplayMetrics().density;

    public static JSONObject a(int i4, int i10, int i11, int i12) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i4 / f28637c);
            jSONObject.put("y", i10 / f28637c);
            jSONObject.put("width", i11 / f28637c);
            jSONObject.put("height", i12 / f28637c);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("OMIDLIB", "Error with creating viewStateObject", e10);
            return jSONObject;
        }
    }

    public static void b(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e10) {
            Log.e("OMIDLIB", "JSONException during JSONObject.put for name [" + str + "]", e10);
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

    public static void d(JSONObject jSONObject) {
        float f10;
        float f11;
        if (f28635a != null) {
            Point point = new Point(0, 0);
            f28635a.getDefaultDisplay().getRealSize(point);
            float f12 = point.x;
            float f13 = f28637c;
            f10 = f12 / f13;
            f11 = point.y / f13;
        } else {
            f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            f11 = 0.0f;
        }
        try {
            jSONObject.put("width", f10);
            jSONObject.put("height", f11);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df A[LOOP:1: B:55:0x00ca->B:60:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3 A[SYNTHETIC] */
    public static boolean e(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        boolean z2;
        int i4;
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject != null && jSONObject2 != null) {
            for (int i10 = 0; i10 < 4; i10++) {
                String str = f28636b[i10];
                if (jSONObject.optDouble(str) == jSONObject2.optDouble(str)) {
                }
            }
            if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("isFriendlyObstructionFor");
                JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                if (jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                    if (jSONArrayOptJSONArray == null) {
                        z2 = false;
                        if (jSONArrayOptJSONArray != null) {
                            for (i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                                if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                                }
                            }
                            z2 = true;
                        } else {
                            while (i4 < jSONArrayOptJSONArray.length()) {
                                if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                                }
                            }
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                        if (jSONArrayOptJSONArray != null) {
                            while (i4 < jSONArrayOptJSONArray.length()) {
                                if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                                }
                            }
                            z2 = true;
                        } else {
                            while (i4 < jSONArrayOptJSONArray.length()) {
                                if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                                }
                            }
                            z2 = true;
                        }
                    }
                    if (z2) {
                        return true;
                    }
                } else if ((jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) || (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray3.length() == jSONArrayOptJSONArray4.length())) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray3.length(); i11++) {
                        if (jSONArrayOptJSONArray3.optString(i11, "").equals(jSONArrayOptJSONArray4.optString(i11, ""))) {
                        }
                    }
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 != null) {
                        z2 = false;
                        if ((jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 == null) || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray.length() == jSONArrayOptJSONArray2.length())) {
                            while (i4 < jSONArrayOptJSONArray.length()) {
                                if (e(jSONArrayOptJSONArray.optJSONObject(i4), jSONArrayOptJSONArray2.optJSONObject(i4))) {
                                }
                            }
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
