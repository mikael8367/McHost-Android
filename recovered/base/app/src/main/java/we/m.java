package we;

import ab.z;
import af.p2;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonWriter;
import android.util.Log;
import androidx.room.n0;
import cf.fe;
import cf.j3;
import cf.l3;
import cf.n5;
import cf.th;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.rb1;
import com.google.android.gms.internal.ads.wx1;
import com.google.android.gms.internal.consent_sdk.a0;
import com.google.android.gms.internal.consent_sdk.c0;
import com.google.android.gms.internal.consent_sdk.g0;
import com.google.android.gms.internal.consent_sdk.h0;
import com.google.android.gms.internal.consent_sdk.n1;
import com.google.android.gms.internal.consent_sdk.p;
import com.google.android.gms.internal.consent_sdk.r0;
import com.google.android.gms.internal.consent_sdk.t3;
import com.google.android.gms.internal.p000firebaseauthapi.a4;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.e3;
import com.google.android.gms.internal.p000firebaseauthapi.f6;
import com.google.android.gms.internal.p000firebaseauthapi.g3;
import com.google.android.gms.internal.p000firebaseauthapi.g6;
import com.google.android.gms.internal.p000firebaseauthapi.h6;
import com.google.android.gms.internal.p000firebaseauthapi.i6;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.i8;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.android.gms.internal.p000firebaseauthapi.w3;
import com.google.android.gms.internal.p000firebaseauthapi.z2;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.core.fid.Constants;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.g1;
import t.n;
import t.o;
import t.x;
import vf.r;
import za.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements a8.i, g0, ea.a, g1, FragmentComponentBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f35031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f35033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f35034d;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f35031a = obj;
        this.f35032b = obj2;
        this.f35033c = obj3;
        this.f35034d = obj4;
    }

    public static final /* synthetic */ fe f(m mVar) {
        return (fe) mVar.f35034d;
    }

    public static final /* synthetic */ fe j(m mVar) {
        return (fe) mVar.f35032b;
    }

    public static final /* synthetic */ k9.e l(m mVar) {
        return (k9.e) mVar.f35033c;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0146, code lost:
    
        if (cf.th.J(r3, (com.mcdroid.data.db.AppDatabase_Impl) r12.f35031a, new we.k(r12, r0, 4), false, true) == r4) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object n(we.m r51, xe.g r52, ag.c r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: we.m.n(we.m, xe.g, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:43:0x0111  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0111 -> B:44:0x0112). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object o(we.m r17, java.lang.String r18, int r19, ag.c r20) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: we.m.o(we.m, java.lang.String, int, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0093 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c6, code lost:
    
        if (cf.th.I((com.mcdroid.data.db.AppDatabase_Impl) r10.f35031a, new we.k(r10, r9, 3), r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object p(we.m r8, xe.g r9, int r10, ag.c r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: we.m.p(we.m, xe.g, int, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static Object q(m mVar, xe.g gVar, ag.c cVar) {
        j jVar;
        xe.g gVar2;
        m mVar2 = mVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i4 = jVar.f35023e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jVar.f35023e = i4 - Integer.MIN_VALUE;
            } else {
                jVar = new j(mVar2, cVar);
            }
        } else {
            jVar = new j(mVar2, cVar);
        }
        Object objM = jVar.f35021c;
        bg.a aVar = bg.a.f2840a;
        int i10 = jVar.f35023e;
        r rVar = r.f34459a;
        if (i10 == 0) {
            n5.y(objM);
            String str = gVar.f35954a;
            jVar.f35019a = mVar2;
            jVar.f35020b = gVar;
            jVar.f35023e = 1;
            objM = mVar2.m(str, jVar);
            if (objM != aVar) {
                gVar2 = gVar;
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objM);
            return rVar;
        }
        xe.g gVar3 = jVar.f35020b;
        m mVar3 = jVar.f35019a;
        n5.y(objM);
        gVar2 = gVar3;
        mVar2 = mVar3;
        xe.g gVar4 = (xe.g) objM;
        if (gVar4 != null) {
            xe.g gVarA = xe.g.a(gVar2, null, gVar4.f35956c, gVar4.f35957d, null, 0, 0, 0, 0, null, null, null, gVar4.f35966n, gVar4.f35967o, gVar4.f35968p, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -57357, 63);
            jVar.f35019a = null;
            jVar.f35020b = null;
            jVar.f35023e = 2;
            mVar2.getClass();
            if (th.J(jVar, (AppDatabase_Impl) mVar2.f35031a, new k(mVar2, gVarA, 1), false, true) == aVar) {
                return aVar;
            }
        }
        return rVar;
    }

    @Override // ea.a
    public void C(Bundle bundle) {
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.f35034d;
        if (Log.isLoggable("HsdpShimActivity", 4)) {
            Log.i("HsdpShimActivity", "HSDP service based UI dismissed. hasBeenShown=" + hsdpShimActivity.f18186b);
        }
        boolean z2 = bundle.getBoolean("dldpRedirect", false);
        if (!hsdpShimActivity.f18186b && !z2) {
            Log.i("HsdpShimActivity", "Ignore dismiss before shown (likely temporary reuse cleanup)");
            return;
        }
        Log.i("HsdpShimActivity", "Finish the shim activity.");
        hsdpShimActivity.f18185a = null;
        hsdpShimActivity.finish();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0292  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:113:0x02af  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:225:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x025c  */
    /* JADX WARN: Code duplicated, block: B:94:0x026a  */
    /* JADX WARN: Code duplicated, block: B:96:0x026d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0270  */
    /* JADX WARN: Failed to find 'out' block for switch in B:73:0x020f. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x025c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x0270, please report this as an issue */
    @Override // com.google.android.gms.internal.consent_sdk.g0
    public boolean b(String str, JSONObject jSONObject) {
        HashMap map;
        HashMap map2;
        HashMap map3;
        boolean zBooleanValue;
        String str2;
        String str3;
        String str4;
        Integer num;
        Iterator it;
        int iIntValue;
        Object obj;
        Object obj2;
        com.google.android.gms.internal.consent_sdk.h hVar = (com.google.android.gms.internal.consent_sdk.h) this.f35032b;
        Application application = (Application) this.f35031a;
        int iHashCode = str.hashCode();
        if (iHashCode == 94746189) {
            if (!str.equals("clear")) {
                return false;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                Log.d("UserMessagingPlatform", "Action[clear]: wrong args.".concat(String.valueOf(jSONObject.toString())));
                return true;
            }
            HashSet hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i4 = 0; i4 < length; i4++) {
                String strOptString = jSONArrayOptJSONArray.optString(i4);
                if (TextUtils.isEmpty(strOptString)) {
                    Log.d("UserMessagingPlatform", "Action[clear]: empty key at index: " + i4);
                } else {
                    hashSet.add(strOptString);
                }
            }
            c0 c0Var = new c0(application);
            Iterator it2 = hashSet.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                map = c0Var.f15905c;
                if (!zHasNext) {
                    break;
                }
                String str5 = (String) it2.next();
                p pVarA = h0.a(application, str5);
                if (pVarA == null) {
                    Log.d("UserMessagingPlatform", "clearKeys: unable to process key: ".concat(String.valueOf(str5)));
                } else {
                    String str6 = (String) pVarA.f16053a;
                    if (!map.containsKey(str6)) {
                        map.put(str6, c0Var.f15904b.getSharedPreferences(str6, 0).edit());
                    }
                    ((SharedPreferences.Editor) map.get(str6)).remove((String) pVarA.f16054b);
                }
            }
            Iterator it3 = map.values().iterator();
            while (it3.hasNext()) {
                ((SharedPreferences.Editor) it3.next()).commit();
            }
            return true;
        }
        if (iHashCode != 113399775 || !str.equals("write")) {
            return false;
        }
        c0 c0Var2 = new c0(application);
        Iterator<String> itKeys = jSONObject.keys();
        while (true) {
            boolean zHasNext2 = itKeys.hasNext();
            map2 = c0Var2.f15905c;
            map3 = c0Var2.f15903a;
            if (!zHasNext2) {
                break;
            }
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            Log.d("UserMessagingPlatform", "Writing to storage: [" + next + "] " + String.valueOf(objOpt));
            Context context = c0Var2.f15904b;
            p pVarA2 = h0.a(context, next);
            if (pVarA2 != null) {
                String str7 = (String) pVarA2.f16054b;
                String str8 = (String) pVarA2.f16053a;
                if (!map2.containsKey(str8)) {
                    map2.put(str8, context.getSharedPreferences(str8, 0).edit());
                }
                SharedPreferences.Editor editor = (SharedPreferences.Editor) map2.get(str8);
                if (objOpt instanceof Integer) {
                    Integer num2 = (Integer) objOpt;
                    editor.putInt(str7, num2.intValue());
                    if (c0.f15902d.contains(str7)) {
                        map3.put(str7, num2);
                    }
                } else if (objOpt instanceof Long) {
                    editor.putLong(str7, ((Long) objOpt).longValue());
                } else if (objOpt instanceof Double) {
                    editor.putFloat(str7, ((Double) objOpt).floatValue());
                } else if (objOpt instanceof Float) {
                    editor.putFloat(str7, ((Float) objOpt).floatValue());
                } else if (objOpt instanceof Boolean) {
                    editor.putBoolean(str7, ((Boolean) objOpt).booleanValue());
                } else if (objOpt instanceof String) {
                    editor.putString(str7, (String) objOpt);
                }
                hVar.f15956c.add(next);
            }
            Log.d("UserMessagingPlatform", "Failed writing key: ".concat(String.valueOf(next)));
        }
        hVar.f15955b.edit().putStringSet("written_values", hVar.f15956c).commit();
        Iterator it4 = map2.values().iterator();
        while (it4.hasNext()) {
            ((SharedPreferences.Editor) it4.next()).commit();
        }
        if (map3.size() <= 1) {
            return true;
        }
        t3 t3Var = (t3) this.f35033c;
        com.google.android.gms.internal.consent_sdk.e eVar = t3Var.f16088a;
        AtomicReference atomicReference = eVar.f15924g;
        AtomicReference atomicReference2 = eVar.f15923f;
        AtomicReference atomicReference3 = eVar.f15922e;
        AtomicReference atomicReference4 = eVar.f15921d;
        AtomicReference atomicReference5 = eVar.f15920c;
        AtomicReference atomicReference6 = eVar.f15919b;
        if (atomicReference.get() != null) {
            zBooleanValue = ((Boolean) atomicReference.get()).booleanValue();
        } else {
            Context context2 = eVar.f15918a;
            if (context2 == null) {
                atomicReference.set(Boolean.FALSE);
            } else {
                try {
                    atomicReference6.set(FirebaseAnalytics.class.getDeclaredMethod(Constants.GET_INSTANCE, Context.class).invoke(null, context2));
                    atomicReference5.set(FirebaseAnalytics.class.getDeclaredMethod("setConsent", Map.class));
                    Method declaredMethod = ua.a.class.getDeclaredMethod("valueOf", String.class);
                    Method declaredMethod2 = ua.b.class.getDeclaredMethod("valueOf", String.class);
                    atomicReference4.set(declaredMethod);
                    atomicReference3.set(declaredMethod2);
                    atomicReference.set(Boolean.TRUE);
                    zBooleanValue = true;
                } catch (Exception e10) {
                    Log.w("UserMessagingPlatform", "No Firebase class found. ", e10);
                    atomicReference.set(Boolean.FALSE);
                    zBooleanValue = false;
                }
            }
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            Context context3 = t3Var.f16089b;
            if (atomicReference2.get() == null) {
                try {
                    atomicReference2.set(d9.b.a(context3).b(128, context3.getPackageName()).metaData);
                } catch (PackageManager.NameNotFoundException | NullPointerException e11) {
                    Log.w("UserMessagingPlatform", "Failed to get metadata. ", e11);
                }
            }
            String str9 = "IABTCF_gdprApplies";
            Integer num3 = (Integer) map3.get("IABTCF_gdprApplies");
            HashMap map4 = new HashMap();
            Iterator it5 = map3.keySet().iterator();
            while (it5.hasNext()) {
                String str10 = (String) it5.next();
                if (!str10.equals(str9)) {
                    switch (str10.hashCode()) {
                        case -1926457382:
                            if (str10.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_ad_personalization_signals";
                                str3 = "AD_PERSONALIZATION";
                                iIntValue = ((Integer) map3.get(str10)).intValue();
                                if (iIntValue != -1) {
                                    num = num3;
                                    if (iIntValue != 1) {
                                        it = it5;
                                        if (iIntValue != 2) {
                                            map4.put(str3, "DENIED");
                                        } else if (iIntValue != 4) {
                                            if (iIntValue != 5) {
                                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                                            } else {
                                                if (atomicReference2.get() != null || (obj2 = ((Bundle) atomicReference2.get()).get(str2)) == null) {
                                                    obj = null;
                                                } else if (obj2 instanceof Boolean) {
                                                    obj = (Boolean) obj2;
                                                } else if (obj2 instanceof String) {
                                                    obj = (String) obj2;
                                                } else {
                                                    obj = null;
                                                }
                                                if (obj == null) {
                                                    Log.w("UserMessagingPlatform", "No default metadata");
                                                } else if (obj instanceof Boolean) {
                                                    map4.put(str3, true != ((Boolean) obj).booleanValue() ? "DENIED" : "GRANTED");
                                                } else if ((obj instanceof String) || !obj.equals("eu_consent_policy") || (!(str3.equals("AD_PERSONALIZATION") || str3.equals("AD_USER_DATA")) || num == null)) {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                } else {
                                                    map4.put(str3, num.intValue() == 1 ? "DENIED" : "GRANTED");
                                                }
                                            }
                                        }
                                        str9 = str9;
                                        num3 = num;
                                        it5 = it;
                                    } else {
                                        map4.put(str3, "GRANTED");
                                        str9 = str9;
                                        num3 = num;
                                    }
                                } else {
                                    num = num3;
                                    it = it5;
                                    str9 = str9;
                                    num3 = num;
                                    it5 = it;
                                }
                            } else {
                                str9 = str9;
                                num = num3;
                                it = it5;
                                str9 = str9;
                                num3 = num;
                                it5 = it;
                            }
                            break;
                        case -142866440:
                            if (str10.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_analytics_storage";
                                str4 = "ANALYTICS_STORAGE";
                                str3 = str4;
                                iIntValue = ((Integer) map3.get(str10)).intValue();
                                if (iIntValue != -1) {
                                    num = num3;
                                    if (iIntValue != 1) {
                                        it = it5;
                                        if (iIntValue != 2) {
                                            map4.put(str3, "DENIED");
                                        } else if (iIntValue != 4) {
                                            if (iIntValue != 5) {
                                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                                            } else {
                                                if (atomicReference2.get() != null) {
                                                    obj = null;
                                                } else if (obj2 instanceof Boolean) {
                                                    obj = (Boolean) obj2;
                                                } else if (obj2 instanceof String) {
                                                    obj = (String) obj2;
                                                } else {
                                                    obj = null;
                                                }
                                                if (obj == null) {
                                                    Log.w("UserMessagingPlatform", "No default metadata");
                                                } else if (obj instanceof Boolean) {
                                                    map4.put(str3, true != ((Boolean) obj).booleanValue() ? "DENIED" : "GRANTED");
                                                } else if (obj instanceof String) {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                } else {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                }
                                            }
                                        }
                                        str9 = str9;
                                        num3 = num;
                                        it5 = it;
                                    } else {
                                        map4.put(str3, "GRANTED");
                                        str9 = str9;
                                        num3 = num;
                                    }
                                } else {
                                    num = num3;
                                    it = it5;
                                    str9 = str9;
                                    num3 = num;
                                    it5 = it;
                                }
                            } else {
                                str9 = str9;
                                num = num3;
                                it = it5;
                                str9 = str9;
                                num3 = num;
                                it5 = it;
                            }
                            break;
                        case 1068702385:
                            if (str10.equals("UMP_CoMoAdStoragePurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_ad_storage";
                                str4 = "AD_STORAGE";
                                str3 = str4;
                                iIntValue = ((Integer) map3.get(str10)).intValue();
                                if (iIntValue != -1) {
                                    num = num3;
                                    if (iIntValue != 1) {
                                        it = it5;
                                        if (iIntValue != 2) {
                                            map4.put(str3, "DENIED");
                                        } else if (iIntValue != 4) {
                                            if (iIntValue != 5) {
                                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                                            } else {
                                                if (atomicReference2.get() != null) {
                                                    obj = null;
                                                } else if (obj2 instanceof Boolean) {
                                                    obj = (Boolean) obj2;
                                                } else if (obj2 instanceof String) {
                                                    obj = (String) obj2;
                                                } else {
                                                    obj = null;
                                                }
                                                if (obj == null) {
                                                    Log.w("UserMessagingPlatform", "No default metadata");
                                                } else if (obj instanceof Boolean) {
                                                    map4.put(str3, true != ((Boolean) obj).booleanValue() ? "DENIED" : "GRANTED");
                                                } else if (obj instanceof String) {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                } else {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                }
                                            }
                                        }
                                        str9 = str9;
                                        num3 = num;
                                        it5 = it;
                                    } else {
                                        map4.put(str3, "GRANTED");
                                        str9 = str9;
                                        num3 = num;
                                    }
                                } else {
                                    num = num3;
                                    it = it5;
                                    str9 = str9;
                                    num3 = num;
                                    it5 = it;
                                }
                            } else {
                                str9 = str9;
                                num = num3;
                                it = it5;
                                str9 = str9;
                                num3 = num;
                                it5 = it;
                            }
                            break;
                        case 1479307131:
                            if (str10.equals("UMP_CoMoAdUserDataPurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_ad_user_data";
                                str3 = "AD_USER_DATA";
                                iIntValue = ((Integer) map3.get(str10)).intValue();
                                if (iIntValue != -1) {
                                    num = num3;
                                    if (iIntValue != 1) {
                                        it = it5;
                                        if (iIntValue != 2) {
                                            map4.put(str3, "DENIED");
                                        } else if (iIntValue != 4) {
                                            if (iIntValue != 5) {
                                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                                            } else {
                                                if (atomicReference2.get() != null) {
                                                    obj = null;
                                                } else if (obj2 instanceof Boolean) {
                                                    obj = (Boolean) obj2;
                                                } else if (obj2 instanceof String) {
                                                    obj = (String) obj2;
                                                } else {
                                                    obj = null;
                                                }
                                                if (obj == null) {
                                                    Log.w("UserMessagingPlatform", "No default metadata");
                                                } else if (obj instanceof Boolean) {
                                                    map4.put(str3, true != ((Boolean) obj).booleanValue() ? "DENIED" : "GRANTED");
                                                } else if (obj instanceof String) {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                } else {
                                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                                }
                                            }
                                        }
                                        str9 = str9;
                                        num3 = num;
                                        it5 = it;
                                    } else {
                                        map4.put(str3, "GRANTED");
                                        str9 = str9;
                                        num3 = num;
                                    }
                                } else {
                                    num = num3;
                                    it = it5;
                                    str9 = str9;
                                    num3 = num;
                                    it5 = it;
                                }
                            } else {
                                str9 = str9;
                                num = num3;
                                it = it5;
                                str9 = str9;
                                num3 = num;
                                it5 = it;
                            }
                            break;
                        default:
                            str9 = str9;
                            num = num3;
                            it = it5;
                            str9 = str9;
                            num3 = num;
                            it5 = it;
                            break;
                    }
                }
            }
            Log.d("UserMessagingPlatform", "Update Firebase: ".concat(map4.toString()));
            HashMap map5 = new HashMap();
            for (String str11 : map4.keySet()) {
                try {
                    try {
                        map5.put((Enum) ((Method) atomicReference3.get()).invoke(null, str11), (Enum) ((Method) atomicReference4.get()).invoke(null, map4.get(str11)));
                    } catch (Exception e12) {
                        e = e12;
                        Log.w("UserMessagingPlatform", "Failed to invoke the Firebase static method.", e);
                    }
                } catch (Exception e13) {
                    e = e13;
                }
            }
            if (atomicReference5.get() != null && !map5.isEmpty()) {
                try {
                    ((Method) atomicReference5.get()).invoke(atomicReference6.get(), map5);
                } catch (Exception e14) {
                    Log.w("UserMessagingPlatform", "Failed to invoke Firebase method. ", e14);
                }
            }
        }
        map3.clear();
        return true;
    }

    @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
    public FragmentComponent build() {
        j3.d((g4.m) this.f35034d, g4.m.class);
        return new ue.c((ue.f) this.f35031a, (ue.b) this.f35032b, (ue.a) this.f35033c);
    }

    @Override // t.e1
    public long c(n nVar, n nVar2, n nVar3) {
        pg.f it = l3.L(0, nVar.b()).iterator();
        long jMax = 0;
        while (it.f29952c) {
            int iNextInt = it.nextInt();
            jMax = Math.max(jMax, ((o) this.f35031a).get(iNextInt).c(nVar.a(iNextInt), nVar2.a(iNextInt), nVar3.a(iNextInt)));
        }
        return jMax;
    }

    @Override // t.e1
    public n d(long j, n nVar, n nVar2, n nVar3) {
        if (((n) this.f35032b) == null) {
            this.f35032b = nVar.c();
        }
        n nVar4 = (n) this.f35032b;
        if (nVar4 == null) {
            kotlin.jvm.internal.m.l("valueVector");
            throw null;
        }
        int iB = nVar4.b();
        for (int i4 = 0; i4 < iB; i4++) {
            n nVar5 = (n) this.f35032b;
            if (nVar5 == null) {
                kotlin.jvm.internal.m.l("valueVector");
                throw null;
            }
            nVar5.e(i4, ((o) this.f35031a).get(i4).e(j, nVar.a(i4), nVar2.a(i4), nVar3.a(i4)));
        }
        n nVar6 = (n) this.f35032b;
        if (nVar6 != null) {
            return nVar6;
        }
        kotlin.jvm.internal.m.l("valueVector");
        throw null;
    }

    @Override // a8.i
    public void e(JsonWriter jsonWriter) throws IOException {
        String str = (String) this.f35031a;
        String str2 = (String) this.f35032b;
        Map map = (Map) this.f35033c;
        byte[] bArr = (byte[]) this.f35034d;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value(str);
        jsonWriter.name("verb").value(str2);
        jsonWriter.endObject();
        a8.j.d(jsonWriter, map);
        if (bArr != null) {
            jsonWriter.name("body").value(Base64.encodeToString(bArr, 0));
        }
        jsonWriter.endObject();
    }

    @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
    public FragmentComponentBuilder fragment(g4.m mVar) {
        mVar.getClass();
        this.f35034d = mVar;
        return this;
    }

    @Override // t.e1
    public n g(n nVar, n nVar2, n nVar3) {
        if (((n) this.f35034d) == null) {
            this.f35034d = nVar3.c();
        }
        n nVar4 = (n) this.f35034d;
        if (nVar4 == null) {
            kotlin.jvm.internal.m.l("endVelocityVector");
            throw null;
        }
        int iB = nVar4.b();
        for (int i4 = 0; i4 < iB; i4++) {
            n nVar5 = (n) this.f35034d;
            if (nVar5 == null) {
                kotlin.jvm.internal.m.l("endVelocityVector");
                throw null;
            }
            nVar5.e(i4, ((o) this.f35031a).get(i4).d(nVar.a(i4), nVar2.a(i4), nVar3.a(i4)));
        }
        n nVar6 = (n) this.f35034d;
        if (nVar6 != null) {
            return nVar6;
        }
        kotlin.jvm.internal.m.l("endVelocityVector");
        throw null;
    }

    @Override // t.e1
    public n h(long j, n nVar, n nVar2, n nVar3) {
        if (((n) this.f35033c) == null) {
            this.f35033c = nVar3.c();
        }
        n nVar4 = (n) this.f35033c;
        if (nVar4 == null) {
            kotlin.jvm.internal.m.l("velocityVector");
            throw null;
        }
        int iB = nVar4.b();
        for (int i4 = 0; i4 < iB; i4++) {
            n nVar5 = (n) this.f35033c;
            if (nVar5 == null) {
                kotlin.jvm.internal.m.l("velocityVector");
                throw null;
            }
            nVar5.e(i4, ((o) this.f35031a).get(i4).b(j, nVar.a(i4), nVar2.a(i4), nVar3.a(i4)));
        }
        n nVar6 = (n) this.f35033c;
        if (nVar6 != null) {
            return nVar6;
        }
        kotlin.jvm.internal.m.l("velocityVector");
        throw null;
    }

    public Object m(String str, ag.c cVar) {
        return th.J(cVar, (AppDatabase_Impl) this.f35031a, new p2(str, 25, this), true, false);
    }

    @Override // ea.a
    public void r(Bundle bundle) {
        Log.e("HsdpShimActivity", "HSDP service based UI error: " + String.valueOf(bundle) + ". Finish the shim activity.");
        String str = (String) this.f35031a;
        String str2 = (String) this.f35032b;
        Map map = (Map) this.f35033c;
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.f35034d;
        hsdpShimActivity.startActivityForResult(c.n(str, str2, map), 0);
        hsdpShimActivity.f18185a = null;
        hsdpShimActivity.f18186b = false;
        hsdpShimActivity.finish();
    }

    public ab.d s(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        ab.e eVarA;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z2 = jSONObject.getBoolean("anonymous");
            String str = CommonGetHeaderBiddingToken.HB_TOKEN_VERSION;
            String string3 = jSONObject.getString("version");
            if (string3 != null) {
                str = string3;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i4 = 0; i4 < length; i4++) {
                arrayList.add(z.e(jSONArray3.getString(i4)));
            }
            ab.d dVar = new ab.d(ra.e.e(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                dVar.f332a = p0.e(string);
            }
            if (!z2) {
                dVar.D = Boolean.FALSE;
            }
            dVar.C = str;
            if (jSONObject.has("userMetadata") && (eVarA = ab.e.a(jSONObject.getJSONObject("userMetadata"))) != null) {
                dVar.E = eVarA;
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArray2.getString(i10));
                    String strOptString = jSONObject2.optString("factorIdKey");
                    arrayList2.add("phone".equals(strOptString) ? za.p.g(jSONObject2) : Objects.equals(strOptString, "totp") ? za.r.g(jSONObject2) : null);
                }
                dVar.m(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    arrayList3.add(y.f(new JSONObject(jSONArray.getString(i11))));
                }
                dVar.I = arrayList3;
            }
            return dVar;
        } catch (com.google.android.gms.internal.p000firebaseauthapi.e e10) {
            e = e10;
            Log.wtf((String) ((j0) this.f35034d).f6014c, e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e11) {
            e = e11;
            Log.wtf((String) ((j0) this.f35034d).f6014c, e);
            return null;
        } catch (IllegalArgumentException e12) {
            e = e12;
            Log.wtf((String) ((j0) this.f35034d).f6014c, e);
            return null;
        } catch (JSONException e13) {
            e = e13;
            Log.wtf((String) ((j0) this.f35034d).f6014c, e);
            return null;
        }
    }

    @Override // ea.a
    public void t(Bundle bundle) {
        Log.i("HsdpShimActivity", "HSDP service based UI shown");
        ((HsdpShimActivity) this.f35034d).f18186b = true;
    }

    public w3 u() throws GeneralSecurityException {
        i7 i7Var;
        com.google.android.gms.internal.p000firebaseauthapi.d dVarB;
        a4 a4Var = (a4) this.f35031a;
        if (a4Var == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        i7 i7Var2 = (i7) this.f35032b;
        if (i7Var2 == null || (i7Var = (i7) this.f35033c) == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (a4Var.f16194a != ((com.google.android.gms.internal.p000firebaseauthapi.d) i7Var2.f16515b).f16300a.length) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (a4Var.f16195b != ((com.google.android.gms.internal.p000firebaseauthapi.d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        if (a4Var.a() && ((Integer) this.f35034d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((a4) this.f35031a).a() && ((Integer) this.f35034d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((a4) this.f35031a).f16198e;
        if (e3Var == e3.I) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.H) {
            dVarB = i8.a(((Integer) this.f35034d).intValue());
        } else {
            if (e3Var != e3.G) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(((a4) this.f35031a).f16198e)));
            }
            dVarB = i8.b(((Integer) this.f35034d).intValue());
        }
        return new w3((a4) this.f35031a, (i7) this.f35032b, (i7) this.f35033c, dVarB, (Integer) this.f35034d);
    }

    public i6 v() throws GeneralSecurityException {
        h6 h6Var = (h6) this.f35031a;
        if (h6Var == null) {
            throw new GeneralSecurityException("HPKE KEM parameter is not set");
        }
        if (((g6) this.f35032b) == null) {
            throw new GeneralSecurityException("HPKE KDF parameter is not set");
        }
        if (((f6) this.f35033c) == null) {
            throw new GeneralSecurityException("HPKE AEAD parameter is not set");
        }
        if (((e3) this.f35034d) == null) {
            throw new GeneralSecurityException("HPKE variant is not set");
        }
        if (!h6Var.equals(h6.f16477h) || ((g6) this.f35032b).equals(g6.f16455d)) {
            return new i6((h6) this.f35031a, (g6) this.f35032b, (f6) this.f35033c, (e3) this.f35034d);
        }
        throw new GeneralSecurityException("Only SHA256 KDF is supported with X-Wing KEM");
    }

    public void w(String str, String str2) {
        String strEncodeToString;
        oa0 oa0VarY = oa0.y((Context) this.f35031a, (String) this.f35032b);
        oa0VarY.getClass();
        w8.z.h(str2);
        i7 i7Var = (i7) oa0VarY.f11259c;
        String str3 = null;
        if (i7Var == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to encrypt data");
        } else {
            try {
                synchronized (i7Var) {
                    try {
                        rb1 rb1VarG = ((i7) oa0VarY.f11259c).g();
                        b8.D();
                        strEncodeToString = Base64.encodeToString(((z2) rb1VarG.f(g3.f16445b, z2.class)).b(str2.getBytes(StandardCharsets.UTF_8), null), 2);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                str3 = strEncodeToString;
            } catch (GeneralSecurityException e10) {
                Log.e("FirebearStorageCryptoHelper", "Exception encountered while encrypting bytes:\n" + e10.getMessage());
            }
        }
        if (str3 != null) {
            ((SharedPreferences) this.f35033c).edit().putString(str, "ENCRYPTED:".concat(str3)).apply();
        }
    }

    public com.google.android.gms.internal.consent_sdk.a x(wx1 wx1Var) throws n1 {
        int i4;
        int i10;
        String str;
        com.google.android.gms.internal.consent_sdk.h hVar = (com.google.android.gms.internal.consent_sdk.h) this.f35033c;
        a0 a0Var = (a0) this.f35034d;
        int i11 = wx1Var.f14344a;
        int i12 = 0;
        hVar.f15955b.edit().putBoolean("is_pub_misconfigured", i11 == 8).commit();
        int i13 = i11 - 1;
        if (i11 == 0) {
            throw null;
        }
        int i14 = 3;
        switch (i13) {
            case 1:
            case 2:
            case 3:
                i4 = 3;
                break;
            case 4:
                i4 = 2;
                break;
            case 5:
                i4 = 1;
                break;
            case 6:
                throw new n1(1, "Invalid response from server: ".concat(String.valueOf((String) wx1Var.f14348e)));
            case 7:
                throw new n1(3, "Publisher misconfiguration: ".concat(String.valueOf((String) wx1Var.f14348e)));
            default:
                throw new n1(1, "Invalid response from server.");
        }
        int i15 = wx1Var.f14345b;
        int i16 = i15 - 1;
        if (i15 == 0) {
            throw null;
        }
        if (i16 == 1) {
            i10 = 3;
        } else {
            if (i16 != 2) {
                throw new n1(1, "Invalid response from server.");
            }
            i10 = 2;
        }
        String str2 = (String) wx1Var.f14346c;
        com.google.android.gms.internal.consent_sdk.r rVar = str2 == null ? null : new com.google.android.gms.internal.consent_sdk.r((String) wx1Var.f14347d, str2);
        a0Var.f15882a.set((String) wx1Var.f14351h);
        hVar.f15955b.edit().putStringSet("stored_info", new HashSet((List) wx1Var.f14349f)).commit();
        for (com.google.android.gms.internal.consent_sdk.y yVar : (List) wx1Var.f14350g) {
            int i17 = yVar.f16145b;
            int i18 = i17 - 1;
            if (i17 == 0) {
                throw null;
            }
            if (i18 == 0) {
                str = null;
            } else if (i18 == 1) {
                str = "write";
            } else {
                if (i18 != 2) {
                    throw new RuntimeException(null, null);
                }
                str = "clear";
            }
            if (str != null) {
                r0 r0Var = (r0) this.f35031a;
                String str3 = yVar.f16144a;
                g0[] g0VarArr = {(m) this.f35032b};
                r0Var.getClass();
                r0Var.f16076a.execute(new n0(i14, str, str3, g0VarArr));
            }
        }
        return new com.google.android.gms.internal.consent_sdk.a(rVar, i4, i10, i12);
    }

    public String y(String str) {
        String str2;
        String string = ((SharedPreferences) this.f35033c).getString(str, null);
        if (string == null) {
            return null;
        }
        if (!string.startsWith("ENCRYPTED:")) {
            return string;
        }
        oa0 oa0VarY = oa0.y((Context) this.f35031a, (String) this.f35032b);
        String strSubstring = string.substring(10);
        oa0VarY.getClass();
        w8.z.h(strSubstring);
        i7 i7Var = (i7) oa0VarY.f11259c;
        if (i7Var == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to decrypt data");
            return null;
        }
        try {
            synchronized (i7Var) {
                rb1 rb1VarG = ((i7) oa0VarY.f11259c).g();
                b8.D();
                str2 = new String(((z2) rb1VarG.f(g3.f16445b, z2.class)).a(Base64.decode(strSubstring, 2), null), StandardCharsets.UTF_8);
            }
            return str2;
        } catch (IllegalArgumentException | GeneralSecurityException e10) {
            Log.e("FirebearStorageCryptoHelper", "Exception encountered while decrypting bytes:\n" + e10.getMessage());
            return null;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.g0
    /* JADX INFO: renamed from: zza */
    public Executor mo36zza() {
        return (Executor) this.f35034d;
    }

    public m(o oVar) {
        this.f35031a = oVar;
    }

    public m(x xVar) {
        this(new oj.a(xVar, 10));
    }
}
