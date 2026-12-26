package ef;

import cf.th;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f20983a = th.F("gift_week", "gift_month");

    public static boolean a(Map prices) {
        kotlin.jvm.internal.m.f(prices, "prices");
        List list = f20983a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (prices.containsKey((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
