package ef;

import cf.l3;
import cf.th;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import qf.c3;
import qf.o3;
import qf.p2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f21006a = wf.l.W(new String[]{"INR", "IDR", "PHP", "VND", "PKR", "BDT"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f21007b = wf.l.W(new String[]{"plan_tapped", "purchase_ok"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f21008c = wf.l.W(new String[]{"shop_opened", "offer_keep_playing_shown", "plan_tapped", "purchase_ok", "trial_started", "premium_verified"});

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f21009d = wf.l.W(new c3[]{c3.f30566d, c3.f30567e, c3.f30568f});

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        String string = sg.k.V0(str).toString();
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.m.e(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        return f21006a.contains(upperCase);
    }

    public static l b(Map prices, boolean z2, boolean z8, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.m.f(prices, "prices");
        if (z8 || !z10) {
            return new l(null, null, 3);
        }
        if (z11 && !g(prices).isEmpty()) {
            return new l(g(prices), null, 2);
        }
        if (z12) {
            return new l(null, null, 3);
        }
        return (z2 || prices.containsKey("premium_week")) ? new l(null, th.E("premium_week"), 1) : new l(null, null, 3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    public static ArrayList c(String step, m mVar, boolean z2) {
        String str;
        kotlin.jvm.internal.m.f(step, "step");
        String str2 = null;
        if (mVar == null) {
            str = null;
        } else {
            if (!f21007b.contains(step)) {
                mVar = null;
            }
            if (mVar != null) {
                str = step + '_' + mVar.f21030a;
            } else {
                str = null;
            }
        }
        String strConcat = step.concat("_asia");
        if (z2 && f21008c.contains(step)) {
            str2 = strConcat;
        }
        return wf.l.H(new String[]{step, str, str2});
    }

    public static Set d(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("flags");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("passFirstCurrencies")) != null) {
            pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                String strOptString = jSONArrayOptJSONArray.optString(it.nextInt());
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                String string = sg.k.V0(strOptString).toString();
                Locale ROOT = Locale.ROOT;
                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                String upperCase = string.toUpperCase(ROOT);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                if (upperCase.length() != 3) {
                    upperCase = null;
                    break;
                }
                for (int i4 = 0; i4 < upperCase.length(); i4++) {
                    if (!Character.isLetter(upperCase.charAt(i4))) {
                        upperCase = null;
                        break;
                    }
                }
                if (upperCase != null) {
                    arrayList.add(upperCase);
                }
            }
            Set setS0 = wf.m.S0(arrayList);
            if (!setS0.isEmpty()) {
                return setS0;
            }
        }
        return null;
    }

    public static boolean e(o3 sub) {
        kotlin.jvm.internal.m.f(sub, "sub");
        return (f(sub) || sub.f30871a == c3.f30568f) ? false : true;
    }

    public static boolean f(o3 sub) {
        c3 c3Var;
        kotlin.jvm.internal.m.f(sub, "sub");
        if (sub.f30872b == null || (c3Var = sub.f30871a) == c3.f30567e || c3Var == c3.f30566d) {
            return false;
        }
        return c3Var == c3.f30564b || c3Var == c3.f30565c || kotlin.jvm.internal.m.a(sub.f30874d, Boolean.TRUE);
    }

    public static ArrayList g(Map map) {
        List list = p2.A;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (map.containsKey((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
