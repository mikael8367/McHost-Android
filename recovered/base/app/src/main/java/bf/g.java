package bf;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2442c;

    public g(String serverName, String str, String str2) {
        kotlin.jvm.internal.m.f(serverName, "serverName");
        this.f2440a = serverName;
        this.f2441b = str;
        this.f2442c = str2;
    }

    public final String a() throws UnsupportedEncodingException {
        sg.i iVar = h.f2464a;
        String value = "mchost_remote=".concat(this.f2442c);
        kotlin.jvm.internal.m.f(value, "value");
        String strEncode = URLEncoder.encode(value, "UTF-8");
        kotlin.jvm.internal.m.e(strEncode, "encode(...)");
        return "https://play.google.com/store/apps/details?id=com.fatfrog.mchost&referrer=".concat(sg.r.V(strEncode, "+", "%20"));
    }

    public final String b() {
        return wf.m.s0(sg.k.d0(this.f2441b, 5), "-", null, null, null, 62);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f2440a, gVar.f2440a) && kotlin.jvm.internal.m.a(this.f2441b, gVar.f2441b) && kotlin.jvm.internal.m.a(this.f2442c, gVar.f2442c);
    }

    public final int hashCode() {
        return this.f2442c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f2440a.hashCode() * 31, 31, this.f2441b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlayerInvite(serverName=");
        sb2.append(this.f2440a);
        sb2.append(", code=");
        sb2.append(this.f2441b);
        sb2.append(", token=");
        return l.c.m(sb2, this.f2442c, ')');
    }
}
