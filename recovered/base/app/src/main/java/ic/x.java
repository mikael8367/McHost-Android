package ic;

import android.util.Log;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f23821d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23824c;

    public x(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f23821d.matcher(strSubstring).matches()) {
            throw new IllegalArgumentException(s.f0.o("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f23822a = strSubstring;
        this.f23823b = str;
        this.f23824c = l.c.i(str, "!", str2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f23822a.equals(xVar.f23822a) && this.f23823b.equals(xVar.f23823b);
    }

    public final int hashCode() {
        return Objects.hash(this.f23823b, this.f23822a);
    }
}
