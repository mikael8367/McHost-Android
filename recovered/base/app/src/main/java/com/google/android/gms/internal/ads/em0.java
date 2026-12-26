package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class em0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7676d;

    public /* synthetic */ em0(int i4, Object obj, Object obj2, Object obj3) {
        this.f7673a = i4;
        this.f7674b = obj;
        this.f7675c = obj2;
        this.f7676d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050 A[Catch: JSONException -> 0x004e, TryCatch #4 {JSONException -> 0x004e, blocks: (B:5:0x0007, B:7:0x0013, B:9:0x001b, B:16:0x0043, B:19:0x0050, B:21:0x0056), top: B:179:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[Catch: JSONException -> 0x004e, TRY_LEAVE, TryCatch #4 {JSONException -> 0x004e, blocks: (B:5:0x0007, B:7:0x0013, B:9:0x001b, B:16:0x0043, B:19:0x0050, B:21:0x0056), top: B:179:0x0007 }] */
    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        int i4;
        JSONObject jSONObject;
        String str;
        JSONArray jSONArrayOptJSONArray;
        String str2;
        String str3;
        String str4;
        switch (this.f7673a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (((Boolean) fn.f8044a.o()).booleanValue()) {
                    Bundle bundle2 = new Bundle();
                    z7.d0 d0Var = u7.k.C.f33309c;
                    String className = null;
                    try {
                        ActivityManager activityManager = (ActivityManager) ((Context) this.f7674b).getSystemService("activity");
                        if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && runningTaskInfo.topActivity != null) {
                            className = runningTaskInfo.topActivity.getClassName();
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    bundle2.putString("activity", className);
                    Bundle bundle3 = new Bundle();
                    v7.e3 e3Var = (v7.e3) this.f7675c;
                    bundle3.putInt("width", e3Var.f34069e);
                    bundle3.putInt("height", e3Var.f34066b);
                    bundle2.putBundle("size", bundle3);
                    ArrayList arrayList = (ArrayList) this.f7676d;
                    if (!arrayList.isEmpty()) {
                        bundle2.putParcelableArray("parents", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                    }
                    bundle.putBundle("view_hierarchy", bundle2);
                    return;
                }
                return;
            case 1:
                rq0 rq0Var = (rq0) this.f7674b;
                ArrayList<String> arrayList2 = rq0Var.f12494h;
                Bundle bundle4 = (Bundle) obj;
                if (arrayList2 == null) {
                    return;
                }
                if (arrayList2.isEmpty()) {
                    bundle4.putInt("native_version", 0);
                    return;
                }
                bundle4.putInt("native_version", 3);
                bundle4.putStringArrayList("native_templates", arrayList2);
                bundle4.putStringArrayList("native_custom_templates", rq0Var.f12495i);
                xn xnVar = rq0Var.j;
                if (xnVar != null) {
                    if (xnVar.f14598a > 3) {
                        bundle4.putBoolean("enable_native_media_orientation", true);
                        int i10 = xnVar.D;
                        if (i10 == 1) {
                            str3 = "any";
                        } else if (i10 == 2) {
                            str3 = "landscape";
                        } else if (i10 != 3) {
                            str3 = i10 != 4 ? "unknown" : "square";
                        } else {
                            str3 = "portrait";
                        }
                        if (!"unknown".equals(str3)) {
                            bundle4.putString("native_media_orientation", str3);
                        }
                    }
                    int i11 = xnVar.f14600c;
                    if (i11 == 0) {
                        str2 = "any";
                    } else if (i11 != 1) {
                        str2 = i11 != 2 ? "unknown" : "landscape";
                    } else {
                        str2 = "portrait";
                    }
                    if (!"unknown".equals(str2)) {
                        bundle4.putString("native_image_orientation", str2);
                    }
                    bundle4.putBoolean("native_multiple_images", xnVar.f14601d);
                    bundle4.putBoolean("use_custom_mute", xnVar.C);
                    int i12 = xnVar.E;
                    if (i12 != 0) {
                        bundle4.putBoolean("sccg_tap", xnVar.F);
                        bundle4.putInt("sccg_dir", i12);
                    }
                }
                PackageInfo packageInfo = (PackageInfo) this.f7675c;
                int i13 = packageInfo != null ? packageInfo.versionCode : 0;
                z7.b0 b0Var = (z7.b0) this.f7676d;
                b0Var.i();
                synchronized (b0Var.f36945a) {
                    i4 = b0Var.f36961r;
                    break;
                }
                if (i13 > i4) {
                    b0Var.i();
                    synchronized (b0Var.f36945a) {
                        try {
                            b0Var.f36963t = new JSONObject();
                            SharedPreferences.Editor editor = b0Var.f36951g;
                            if (editor != null) {
                                editor.remove("native_advanced_settings");
                                b0Var.f36951g.apply();
                            }
                            b0Var.j();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    b0Var.i();
                    synchronized (b0Var.f36945a) {
                        try {
                            if (b0Var.f36961r != i13) {
                                b0Var.f36961r = i13;
                                SharedPreferences.Editor editor2 = b0Var.f36951g;
                                if (editor2 != null) {
                                    editor2.putInt("version_code", i13);
                                    b0Var.f36951g.apply();
                                }
                                b0Var.j();
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                b0Var.i();
                synchronized (b0Var.f36945a) {
                    jSONObject = b0Var.f36963t;
                    break;
                }
                String string = null;
                if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(rq0Var.f12493g)) != null) {
                    string = jSONArrayOptJSONArray.toString();
                }
                if (!TextUtils.isEmpty(string)) {
                    bundle4.putString("native_advanced_settings", string);
                }
                int i14 = rq0Var.f12497l;
                if (i14 > 1) {
                    bundle4.putInt("max_num_ads", i14);
                }
                uq uqVar = rq0Var.f12488b;
                if (uqVar != null) {
                    String str5 = uqVar.f13659c;
                    if (TextUtils.isEmpty(str5)) {
                        if (uqVar.f13657a >= 2) {
                            int i15 = uqVar.f13660d;
                            str = (i15 == 2 || i15 != 3) ? "l" : "p";
                        } else {
                            int i16 = uqVar.f13658b;
                            if (i16 == 1) {
                                str = "l";
                            } else if (i16 != 2) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(i16).length() + 41);
                                sb2.append("Instream ad video aspect ratio ");
                                sb2.append(i16);
                                sb2.append(" is wrong.");
                                a8.m.c(sb2.toString());
                                str = "l";
                            } else {
                                str = "p";
                            }
                        }
                        bundle4.putString("ia_var", str);
                    } else {
                        bundle4.putString("ad_tag", str5);
                    }
                    bundle4.putBoolean("instr", true);
                }
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Jd)).booleanValue() || xnVar == null) {
                    return;
                }
                v7.y2 y2Var = xnVar.f14603f;
                if (y2Var != null) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putBoolean("startMuted", y2Var.f34182a);
                    bundle5.putBoolean("clickToExpandRequested", y2Var.f34184c);
                    bundle5.putBoolean("customControlsRequested", y2Var.f34183b);
                    bundle4.putBundle(MimeTypes.BASE_TYPE_VIDEO, bundle5);
                }
                bundle4.putBoolean("disable_image_loading", xnVar.f14599b);
                bundle4.putInt("preferred_ad_choices_position", xnVar.f14602e);
                return;
            default:
                try {
                    JSONObject jSONObjectW = kb.a2.w("pii", (JSONObject) obj);
                    t7.a aVar = (t7.a) this.f7674b;
                    if (aVar != null) {
                        String str6 = aVar.f32862a;
                        if (TextUtils.isEmpty(str6)) {
                            str4 = (String) this.f7675c;
                            if (str4 != null) {
                                jSONObjectW.put("pdid", str4);
                                jSONObjectW.put("pdidtype", "ssaid");
                            }
                        } else {
                            jSONObjectW.put("rdid", str6);
                            jSONObjectW.put("is_lat", aVar.f32863b);
                            jSONObjectW.put("idtype", "adid");
                            qy0 qy0Var = (qy0) this.f7676d;
                            long j = qy0Var.f12195b;
                            String str7 = qy0Var.f12194a;
                            if (str7 != null && j > 0) {
                                jSONObjectW.put("paidv1_id_android_3p", str7);
                                jSONObjectW.put("paidv1_creation_time_android_3p", j);
                            }
                        }
                    } else {
                        str4 = (String) this.f7675c;
                        if (str4 != null) {
                            jSONObjectW.put("pdid", str4);
                            jSONObjectW.put("pdidtype", "ssaid");
                        }
                    }
                    return;
                } catch (JSONException e10) {
                    z7.z.l("Failed putting Ad ID.", e10);
                    return;
                }
        }
    }
}
