package qf;

import cf.jg;
import java.net.Inet4Address;
import java.util.Comparator;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31077b;

    public /* synthetic */ w(Object obj, int i4) {
        this.f31076a = i4;
        this.f31077b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f31076a) {
            case 0:
                int iCompare = ((v) this.f31077b).compare(obj, obj2);
                return iCompare != 0 ? iCompare : jg.i(Integer.valueOf(((u) obj2).f31028a), Integer.valueOf(((u) obj).f31028a));
            case 1:
                int iCompare2 = ((v) this.f31077b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : jg.i(Boolean.valueOf(((Inet4Address) ((vf.g) obj2).f34446b).isSiteLocalAddress()), Boolean.valueOf(((Inet4Address) ((vf.g) obj).f34446b).isSiteLocalAddress()));
            case 2:
                JSONObject jSONObject = (JSONObject) this.f31077b;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject((String) obj);
                Long lValueOf = Long.valueOf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("ms") : 0L);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject((String) obj2);
                return jg.i(lValueOf, Long.valueOf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optLong("ms") : 0L));
            case 3:
                int iCompare3 = ((w) this.f31077b).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                String str = ((p5) obj).f30937a;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((p5) obj2).f30937a.toLowerCase(locale);
                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                return jg.i(lowerCase, lowerCase2);
            default:
                int iCompare4 = ((v) this.f31077b).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : jg.i(Integer.valueOf(((p5) obj2).f30939c), Integer.valueOf(((p5) obj).f30939c));
        }
    }
}
