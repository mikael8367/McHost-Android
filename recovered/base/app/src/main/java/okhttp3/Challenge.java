package okhttp3;

import com.google.android.recaptcha.internal.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Challenge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f28887b;

    public Challenge(String str, Map map) {
        String strC;
        this.f28886a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 != null) {
                Locale locale = Locale.US;
                strC = b.c(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)");
            } else {
                strC = null;
            }
            linkedHashMap.put(strC, str3);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        m.e(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f28887b = mapUnmodifiableMap;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return m.a(challenge.f28886a, this.f28886a) && m.a(challenge.f28887b, this.f28887b);
    }

    public final int hashCode() {
        return this.f28887b.hashCode() + a.d(899, 31, this.f28886a);
    }

    public final String toString() {
        return this.f28886a + " authParams=" + this.f28887b;
    }
}
