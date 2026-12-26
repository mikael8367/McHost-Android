package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile o f1350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f1351b;

    static {
        o oVar = new o();
        Map map = Collections.EMPTY_MAP;
        f1351b = oVar;
    }

    public static o a() {
        o oVar;
        u0 u0Var = u0.f1397c;
        o oVar2 = f1350a;
        if (oVar2 != null) {
            return oVar2;
        }
        synchronized (o.class) {
            try {
                oVar = f1350a;
                if (oVar == null) {
                    Class cls = n.f1347a;
                    o oVar3 = null;
                    if (cls != null) {
                        try {
                            oVar3 = (o) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    oVar = oVar3 != null ? oVar3 : f1351b;
                    f1350a = oVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVar;
    }
}
