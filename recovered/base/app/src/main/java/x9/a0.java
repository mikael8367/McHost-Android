package x9;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import cf.n5;
import cf.th;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.v90;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.measurement.c5;
import com.google.android.gms.internal.measurement.p5;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.t4;
import com.google.android.gms.internal.measurement.z4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements w, yh.i0, z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a0 f35347b = new a0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a0 f35348c = new a0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a0 f35349d = new a0(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a0 f35350e = new a0(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a0 f35351f = new a0(4);
    public static final /* synthetic */ a0 C = new a0(5);
    public static final /* synthetic */ a0 D = new a0(6);
    public static final /* synthetic */ a0 E = new a0(7);
    public static final /* synthetic */ a0 F = new a0(8);
    public static final /* synthetic */ a0 G = new a0(9);
    public static final /* synthetic */ a0 H = new a0(10);
    public static final /* synthetic */ a0 I = new a0(11);
    public static final /* synthetic */ a0 J = new a0(12);
    public static final /* synthetic */ a0 K = new a0(13);
    public static final /* synthetic */ a0 L = new a0(14);
    public static final /* synthetic */ a0 M = new a0(15);
    public static final /* synthetic */ a0 N = new a0(16);
    public static final /* synthetic */ a0 O = new a0(17);
    public static final /* synthetic */ a0 P = new a0(18);
    public static final /* synthetic */ a0 Q = new a0(19);
    public static final /* synthetic */ a0 R = new a0(20);

    public /* synthetic */ a0(int i4) {
        this.f35352a = i4;
    }

    public static vf.g d(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("region");
        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
        String lowerCase = sg.k.V0(strOptString).toString().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() != 0) {
            for (int i4 = 0; i4 < lowerCase.length(); i4++) {
                char cCharAt = lowerCase.charAt(i4);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '-') {
                }
            }
            String strOptString2 = jSONObject.optString("publicHost");
            kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
            String string = sg.k.V0(strOptString2).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                int iOptInt = jSONObject.optInt("frpsPort", 0);
                Integer numValueOf = Integer.valueOf(iOptInt);
                if (1 > iOptInt || iOptInt >= 65536) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return new vf.g(h(lowerCase, jSONObject.optString(MediationMetaData.KEY_NAME), jSONObject.optString("area")), new vf.g(string, numValueOf));
                }
            }
        }
        return null;
    }

    public static xe.l e(String str, ArrayList arrayList) {
        String lowerCase;
        Object obj;
        String string;
        if (str == null || (string = sg.k.V0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (lowerCase.length() == 0) {
            return xe.l.f36005i;
        }
        int size = arrayList.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            i4++;
        } while (!kotlin.jvm.internal.m.a(((xe.l) obj).f36009d, lowerCase));
        xe.l lVar = (xe.l) obj;
        return lVar == null ? h(lowerCase, null, null) : lVar;
    }

    public static ArrayList f(List list) {
        xe.l lVar = xe.l.f36001e;
        ArrayList arrayListA0 = wf.m.A0(wf.m.f0(list), th.E(xe.l.f36001e));
        xe.l lVar2 = xe.l.f36002f;
        xe.l lVar3 = xe.l.f36001e;
        return wf.m.A0(wf.l.H(new xe.l[]{lVar2, null}), arrayListA0);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    public static ze.h g(JSONObject prior, xe.g gVar, String exit, String str) throws JSONException {
        Object objI;
        int iOptInt;
        Integer numValueOf;
        Integer num;
        String strOptString;
        String str2;
        xe.g gVar2 = gVar;
        kotlin.jvm.internal.m.f(prior, "prior");
        kotlin.jvm.internal.m.f(exit, "exit");
        try {
            String strOptString2 = prior.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
            objI = xe.k.valueOf(strOptString2);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = xe.k.f35996b;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        xe.k kVar = (xe.k) objI;
        if (gVar2 == null) {
            String string = prior.getString("server");
            kotlin.jvm.internal.m.e(string, "getString(...)");
            String strOptString3 = prior.optString("minecraft");
            iOptInt = prior.optInt("paperBuild");
            numValueOf = Integer.valueOf(iOptInt);
            if (iOptInt > 0) {
                num = numValueOf;
            } else {
                num = null;
            }
            strOptString = prior.optString("fork");
            kotlin.jvm.internal.m.c(strOptString);
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            if (strOptString == null && strOptString.equals("purpur")) {
                str2 = strOptString;
            } else {
                str2 = null;
            }
            gVar2 = new xe.g(string, "", kVar, 0, 0, 0, 0, null, null, null, false, false, false, null, strOptString3, num, null, null, null, null, str2, -68157460, 31);
        } else {
            if (!kotlin.jvm.internal.m.a(gVar2.f35954a, prior.getString("server"))) {
                gVar2 = null;
            }
            if (gVar2 == null) {
                String string2 = prior.getString("server");
                kotlin.jvm.internal.m.e(string2, "getString(...)");
                String strOptString4 = prior.optString("minecraft");
                iOptInt = prior.optInt("paperBuild");
                numValueOf = Integer.valueOf(iOptInt);
                if (iOptInt > 0) {
                    num = numValueOf;
                } else {
                    num = null;
                }
                strOptString = prior.optString("fork");
                kotlin.jvm.internal.m.c(strOptString);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString == null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                gVar2 = new xe.g(string2, "", kVar, 0, 0, 0, 0, null, null, null, false, false, false, null, strOptString4, num, null, null, null, null, str2, -68157460, 31);
            }
        }
        String string3 = prior.getString("run");
        kotlin.jvm.internal.m.e(string3, "getString(...)");
        return new ze.h(gVar2, "UNCLEAN_EXIT", "RECOVERY", string3, 0, exit, prior.optInt("java"), null, null, null, 0L, str, 1936);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public static xe.l h(String str, String str2, String str3) {
        String upperCase;
        String strT0;
        String string;
        String string2;
        String string3 = sg.k.V0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string3.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        vf.g gVar = (vf.g) xe.l.f36004h.get(lowerCase);
        if (str2 != null && (string2 = sg.k.V0(str2).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                upperCase = sg.k.T0(12, string2);
            } else if (gVar != null) {
                upperCase = (String) gVar.f34445a;
            } else {
                upperCase = lowerCase.toUpperCase(locale);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
            }
        } else if (gVar != null) {
            upperCase = (String) gVar.f34445a;
        } else {
            upperCase = lowerCase.toUpperCase(locale);
            kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        }
        if (str3 != null && (string = sg.k.V0(str3).toString()) != null) {
            String str4 = string.length() > 0 ? string : null;
            if (str4 != null) {
                strT0 = sg.k.T0(40, str4);
            } else if (gVar != null) {
                strT0 = (String) gVar.f34446b;
            } else {
                strT0 = "McHost relay";
            }
        } else if (gVar != null) {
            strT0 = (String) gVar.f34446b;
        } else {
            strT0 = "McHost relay";
        }
        return new xe.l(lowerCase, upperCase, strT0, lowerCase);
    }

    public static String i(xe.g c10, JSONObject jSONObject, JSONObject jSONObject2) {
        kotlin.jvm.internal.m.f(c10, "c");
        String strOptString = jSONObject.optString("loader", jSONObject2.optString("loader", xe.d.c(c10)));
        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.m.e(ROOT, "ROOT");
        String upperCase = strOptString.toUpperCase(ROOT);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        if (!ze.u.f37469t.contains(upperCase)) {
            upperCase = null;
        }
        return upperCase == null ? "UNKNOWN" : upperCase;
    }

    public static final void j(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z2, se0 se0Var) {
        if (adOverlayInfoParcel.G == 4 && adOverlayInfoParcel.f5900c == null) {
            v7.a aVar = adOverlayInfoParcel.f5899b;
            if (aVar != null) {
                aVar.u();
            }
            v90 v90Var = adOverlayInfoParcel.Q;
            if (v90Var != null) {
                v90Var.w();
            }
            Activity activityZzj = adOverlayInfoParcel.f5901d.zzj();
            y7.e eVar = adOverlayInfoParcel.f5898a;
            Context context2 = (eVar == null || !eVar.F || activityZzj == null) ? context : activityZzj;
            b0 b0Var = u7.k.C.f33307a;
            b0.e(context2, eVar, adOverlayInfoParcel.E, eVar != null ? eVar.E : null, se0Var, adOverlayInfoParcel.M);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.I.f277d);
        intent.putExtra("shouldCallOnOverlayOpened", z2);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15009gf)).booleanValue()) {
            z7.d0 d0Var = u7.k.C.f33309c;
            z7.d0.v(context, intent, se0Var, adOverlayInfoParcel.M);
        } else {
            z7.d0 d0Var2 = u7.k.C.f33309c;
            z7.d0.s(context, intent);
        }
    }

    @Override // yh.i0
    public String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b10 : bArr) {
            if (b10 == 0) {
                break;
            }
            sb2.append((char) (b10 & 255));
        }
        return sb2.toString();
    }

    @Override // z4.b
    public void b() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // z4.b
    public void c(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // x9.w
    public Object zza() {
        switch (this.f35352a) {
            case 0:
                List list = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (String) com.google.android.gms.internal.measurement.e3.f17140a.h("measurement.rb.attribution.event_params", 13, "value|currency").get();
            case 1:
                List list2 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_batch_size", 65536L, 75).get()).longValue());
            case 2:
                List list3 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.attribution.max_retry_delay_seconds", 16L, 54).get()).longValue());
            case 3:
                List list4 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.attribution.max_trigger_uris_queried_at_once", 0L, 25).get()).longValue());
            case 4:
                List list5 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Boolean) com.google.android.gms.internal.measurement.e3.f17140a.b("measurement.config.bundle_for_all_apps_on_backgrounded", true, 2).get();
            case 5:
                List list6 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.rb.attribution.notify_app_delay_millis", 3000L, 30).get()).longValue());
            case 6:
                List list7 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("45769094", 3600000L, 11).get();
            case 7:
                List list8 = e0.f35449a;
                return (Boolean) com.google.android.gms.internal.measurement.a4.f17040b.get();
            case 8:
                List list9 = e0.f35449a;
                return (Boolean) com.google.android.gms.internal.measurement.a4.f17041c.get();
            case 9:
                List list10 = e0.f35449a;
                return (Boolean) p5.f17540a.get();
            case 10:
                List list11 = e0.f35449a;
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.h3.f17274a.get()).longValue());
            case 11:
                List list12 = e0.f35449a;
                return (Boolean) com.google.android.gms.internal.measurement.x3.f17784b.get();
            case 12:
                List list13 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return Integer.valueOf((int) ((Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.upload.max_events_per_bundle", 1000L, 70).get()).longValue());
            case 13:
                List list14 = e0.f35449a;
                r4.f17599b.get();
                return (Boolean) t4.f17655a.b("measurement.rb.attribution.service", true, 6).get();
            case 14:
                List list15 = e0.f35449a;
                r4.f17599b.get();
                return (Boolean) t4.f17655a.b("measurement.rb.attribution.uuid_generation", true, 8).get();
            case 15:
                List list16 = e0.f35449a;
                r4.f17599b.get();
                return (Boolean) t4.f17655a.b("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true, 4).get();
            case 16:
                List list17 = e0.f35449a;
                r4.f17599b.get();
                return (Boolean) t4.f17655a.b("measurement.rb.attribution.service.trigger_uris_high_priority", true, 2).get();
            case 17:
                List list18 = e0.f35449a;
                return (Boolean) z4.f17850a.get();
            case 18:
                List list19 = e0.f35449a;
                com.google.android.gms.internal.measurement.c3.f17090b.get();
                return (Long) com.google.android.gms.internal.measurement.e3.f17140a.f("measurement.ad_id_cache_time", 10000L, 0).get();
            case 19:
                return new Boolean(((Boolean) com.google.android.gms.internal.measurement.g4.f17215b.get()).booleanValue());
            default:
                return new Boolean(((Boolean) c5.f17092a.get()).booleanValue());
        }
    }
}
