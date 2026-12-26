package cf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Map f5360a = wf.u.f35061a;

    public static boolean a(String projectId, String str) {
        kotlin.jvm.internal.m.f(projectId, "projectId");
        String str2 = (String) f5360a.get(projectId);
        if (str2 == null) {
            str2 = str.equals("required") ? "client_mod" : null;
        }
        return kotlin.jvm.internal.m.a(str2, "client_mod");
    }
}
