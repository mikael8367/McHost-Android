package cf;

import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f5328a = wf.l.W(new Character[]{'u', 't', 'b', 'n', 'r', 'f', '\n', '\'', '\"', '\\', '/'});

    public static JSONObject a(String str) throws JSONException {
        byte[] bytes = str.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        int length = bytes.length;
        if (1 > length || length >= 65537) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        int length2 = str.length();
        boolean z2 = false;
        boolean z8 = false;
        for (int i4 = 0; i4 < length2; i4++) {
            char cCharAt = str.charAt(i4);
            if (!z2) {
                sb2.append(cCharAt);
                if (cCharAt == '\"') {
                    z2 = true;
                }
            } else if (z8) {
                if (!f5328a.contains(Character.valueOf(cCharAt))) {
                    throw new JSONException("Unsupported Fabric metadata escape");
                }
                if (cCharAt == '\n') {
                    cCharAt = 'n';
                }
                sb2.append(cCharAt);
                z8 = false;
            } else if (cCharAt == '\t') {
                sb2.append("\\t");
            } else if (cCharAt == '\n') {
                sb2.append("\\n");
            } else if (cCharAt == '\r') {
                sb2.append("\\r");
            } else if (cCharAt == '\"') {
                sb2.append(cCharAt);
                z2 = false;
            } else if (cCharAt != '\\') {
                sb2.append(cCharAt);
            } else {
                sb2.append(cCharAt);
                z8 = true;
            }
        }
        return new JSONObject(sb2.toString());
    }
}
