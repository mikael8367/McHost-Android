package ze;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f37342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f37346g;

    public k0(String server, String run, i0 i0Var, long j, int i4, boolean z2, Boolean bool) {
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(run, "run");
        this.f37340a = server;
        this.f37341b = run;
        this.f37342c = i0Var;
        this.f37343d = j;
        this.f37344e = i4;
        this.f37345f = z2;
        this.f37346g = bool;
    }

    public final String a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("server", this.f37340a).put("run", this.f37341b).put("code", this.f37342c.name()).put("at", this.f37343d).put("battery", this.f37344e).put("dismissed", this.f37345f);
        Boolean bool = this.f37346g;
        if (bool != null) {
            jSONObjectPut.put("premium", bool.booleanValue());
        }
        String string = jSONObjectPut.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.m.a(this.f37340a, k0Var.f37340a) && kotlin.jvm.internal.m.a(this.f37341b, k0Var.f37341b) && this.f37342c == k0Var.f37342c && this.f37343d == k0Var.f37343d && this.f37344e == k0Var.f37344e && this.f37345f == k0Var.f37345f && kotlin.jvm.internal.m.a(this.f37346g, k0Var.f37346g);
    }

    public final int hashCode() {
        int iF = s.f0.f(com.google.android.recaptcha.internal.a.u(this.f37344e, s.f0.g((this.f37342c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f37340a.hashCode() * 31, 31, this.f37341b)) * 31, this.f37343d, 31), 31), 31, this.f37345f);
        Boolean bool = this.f37346g;
        return iF + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "Ended(server=" + this.f37340a + ", run=" + this.f37341b + ", code=" + this.f37342c + ", at=" + this.f37343d + ", battery=" + this.f37344e + ", dismissed=" + this.f37345f + ", premium=" + this.f37346g + ')';
    }
}
