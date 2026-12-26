package cf;

import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f4909a = wf.l.W(new String[]{"FAILED", "UNSUPPORTED", "INTERRUPTED", "CANCELLED"});

    public static s8 a(xe.g gVar) {
        u8 u8Var;
        Object objI;
        if (!wf.m.e0(f4909a, gVar.F)) {
            return null;
        }
        String str = gVar.E;
        if (kotlin.jvm.internal.m.a(str, "CURSEFORGE")) {
            u8Var = u8.f4991a;
        } else {
            if (!kotlin.jvm.internal.m.a(str, "MODRINTH")) {
                return null;
            }
            u8Var = u8.f4992b;
        }
        try {
            String str2 = gVar.H;
            if (str2 == null) {
                return null;
            }
            objI = new JSONObject(str2);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        JSONObject jSONObject = (JSONObject) objI;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("projectId");
        kotlin.jvm.internal.m.c(strOptString);
        if (sg.k.s0(strOptString) || strOptString.equals("null") || strOptString.length() > 64) {
            strOptString = null;
        }
        if (strOptString == null) {
            return null;
        }
        String strOptString2 = jSONObject.optString("releaseId");
        kotlin.jvm.internal.m.c(strOptString2);
        if (sg.k.s0(strOptString2) || strOptString2.equals("null") || strOptString2.length() > 64) {
            strOptString2 = null;
        }
        if (strOptString2 == null) {
            return null;
        }
        if (u8Var == u8.f4991a && (sg.r.c0(strOptString) == null || sg.r.c0(strOptString2) == null)) {
            return null;
        }
        return new s8(u8Var, strOptString, strOptString2);
    }
}
