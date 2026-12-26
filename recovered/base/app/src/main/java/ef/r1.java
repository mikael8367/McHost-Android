package ef;

import cf.l3;
import com.fatfrog.mchost.R;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 {
    public static String a(LocalDate localDate) {
        Locale locale = Locale.getDefault(Locale.Category.FORMAT);
        kotlin.jvm.internal.m.e(locale, "getDefault(...)");
        String str = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(locale).format(localDate);
        kotlin.jvm.internal.m.e(str, "format(...)");
        return c(str);
    }

    public static String b(long j) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        kotlin.jvm.internal.m.e(zoneIdSystemDefault, "systemDefault(...)");
        Locale locale = Locale.getDefault(Locale.Category.FORMAT);
        kotlin.jvm.internal.m.e(locale, "getDefault(...)");
        String str = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT).withLocale(locale).format(Instant.ofEpochMilli(j).atZone(zoneIdSystemDefault));
        kotlin.jvm.internal.m.e(str, "format(...)");
        return c(str);
    }

    public static String c(String str) {
        return sg.r.U(sg.r.U(str, ' ', (char) 160), (char) 8201, (char) 8239);
    }

    public static List d(JSONObject json) {
        kotlin.jvm.internal.m.f(json, "json");
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("gifts");
        if (jSONArrayOptJSONArray == null) {
            return wf.t.f35060a;
        }
        pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.nextInt());
            h hVar = null;
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("code");
                kotlin.jvm.internal.m.c(strOptString);
                String str = !sg.k.s0(strOptString) ? strOptString : null;
                if (str != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                    int iOptInt = jSONObjectOptJSONObject.optInt("days");
                    long jOptLong = jSONObjectOptJSONObject.optLong("expiresAt");
                    String strOptString3 = jSONObjectOptJSONObject.optString("state", "unused");
                    kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                    hVar = new h(iOptInt, jOptLong, str, strOptString2, strOptString3);
                }
            }
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    public static String e(int i4, Locale locale) {
        String str = NumberFormat.getPercentInstance(locale).format(((double) i4) / 100.0d);
        kotlin.jvm.internal.m.e(str, "format(...)");
        return c(qf.c.b(new Object[]{c(str)}, R.string.c109u_save, "save %1$s"));
    }
}
