package ki;

import com.unity3d.ads.BuildConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f26087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Properties f26088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f26089d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26090a;

    static {
        List listAsList = Arrays.asList("alpha", "beta", "milestone", "rc", "snapshot", "", "sp");
        f26087b = listAsList;
        Properties properties = new Properties();
        f26088c = properties;
        properties.put("ga", "");
        properties.put("final", "");
        properties.put(BuildConfig.BUILD_TYPE, "");
        properties.put("cr", "rc");
        f26089d = String.valueOf(listAsList.indexOf(""));
    }

    public f(String str, boolean z2) {
        if (z2 && str.length() == 1) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'a') {
                str = "alpha";
            } else if (cCharAt == 'b') {
                str = "beta";
            } else if (cCharAt == 'm') {
                str = "milestone";
            }
        }
        this.f26090a = f26088c.getProperty(str, str);
    }

    public static String a(String str) {
        List list = f26087b;
        int iIndexOf = list.indexOf(str);
        if (iIndexOf != -1) {
            return String.valueOf(iIndexOf);
        }
        return list.size() + "-" + str;
    }

    @Override // ki.c
    public final int b(c cVar) {
        String str = this.f26090a;
        if (cVar == null) {
            return a(str).compareTo(f26089d);
        }
        int type = cVar.getType();
        if (type == 0) {
            return -1;
        }
        if (type == 1) {
            return a(str).compareTo(a(((f) cVar).f26090a));
        }
        if (type == 2 || type == 3 || type == 4) {
            return -1;
        }
        throw new IllegalStateException("invalid item: " + cVar.getClass());
    }

    @Override // ki.c
    public final boolean d() {
        return a(this.f26090a).compareTo(f26089d) == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        return this.f26090a.equals(((f) obj).f26090a);
    }

    @Override // ki.c
    public final int getType() {
        return 1;
    }

    public final int hashCode() {
        return this.f26090a.hashCode();
    }

    public final String toString() {
        return this.f26090a;
    }
}
