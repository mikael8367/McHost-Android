package ab;

import com.google.android.gms.common.api.internal.j0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f361a = new j0("GetTokenResultFactory", new String[0]);

    public static za.k a(String str) {
        Map map;
        try {
            map = m.b(str);
        } catch (com.google.android.gms.internal.p000firebaseauthapi.e e10) {
            f361a.h("Error parsing token claims", e10, new Object[0]);
            map = new HashMap();
        }
        za.k kVar = new za.k();
        kVar.f37080a = str;
        kVar.f37081b = map;
        return kVar;
    }
}
