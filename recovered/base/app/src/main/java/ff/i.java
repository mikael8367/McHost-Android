package ff;

import cf.n5;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f21770a = wf.l.W(new String[]{"PAPER", "PURPUR", "FABRIC", "FORGE", "NEOFORGE", "QUILT", "CUSTOM_JAR"});

    public static final String a(String str) {
        Object objI;
        try {
            if (str == null) {
                str = "{}";
            }
            objI = new JSONObject(str).optString("loader");
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = "";
        }
        return (String) objI;
    }
}
