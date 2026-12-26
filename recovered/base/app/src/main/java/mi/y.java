package mi;

import cf.x5;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface y {
    default Boolean a(List list) {
        Object objD = d(list);
        if (objD == null) {
            return null;
        }
        if (objD instanceof Boolean) {
            return (Boolean) objD;
        }
        throw new v("Value of '" + t.a(list) + "' is a " + a0.a(objD));
    }

    default Long b() {
        List listL = x5.l("version");
        Object objD = ((q) this).f28227a.d(listL);
        if (objD == null) {
            return null;
        }
        if (objD instanceof Long) {
            return (Long) objD;
        }
        throw new v("Value of '" + t.a(listL) + "' is a " + a0.a(objD));
    }

    Set c();

    Object d(List list);

    default y e(String str) {
        List listL = x5.l(str);
        Object objD = ((q) this).f28227a.d(listL);
        if (objD == null) {
            return null;
        }
        if (objD instanceof y) {
            return (y) objD;
        }
        throw new v("Value of '" + t.a(listL) + "' is a " + a0.a(objD));
    }

    default u f(List list) {
        Object objD = d(list);
        if (objD == null) {
            return null;
        }
        if (objD instanceof u) {
            return (u) objD;
        }
        throw new v("Value of '" + t.a(list) + "' is a " + a0.a(objD));
    }

    default String g(String str) {
        List listL = x5.l(str);
        Object objD = d(listL);
        if (objD == null) {
            return null;
        }
        if (objD instanceof String) {
            return (String) objD;
        }
        throw new v("Value of '" + t.a(listL) + "' is a " + a0.a(objD));
    }

    Set keySet();
}
