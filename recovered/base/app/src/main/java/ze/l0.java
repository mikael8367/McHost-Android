package ze;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f37362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f37364i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f37365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f37366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f37367m;

    public /* synthetic */ l0(String str, String str2, long j, int i4, int i10, long j10, String str3) {
        this(str, str2, "STARTING", j, i4, i10, j10, -1, false, 0L, null, str3, null);
    }

    public static l0 a(l0 l0Var, long j, int i4, boolean z2, long j10, i0 i0Var, Boolean bool, int i10) {
        String server = l0Var.f37356a;
        String run = l0Var.f37357b;
        String state = (i10 & 4) != 0 ? l0Var.f37358c : "RUNNING";
        long j11 = l0Var.f37359d;
        int i11 = l0Var.f37360e;
        int i12 = l0Var.f37361f;
        long j12 = (i10 & 64) != 0 ? l0Var.f37362g : j;
        int i13 = (i10 & 128) != 0 ? l0Var.f37363h : i4;
        boolean z8 = (i10 & 256) != 0 ? l0Var.f37364i : z2;
        long j13 = (i10 & 512) != 0 ? l0Var.j : j10;
        i0 i0Var2 = (i10 & 1024) != 0 ? l0Var.f37365k : i0Var;
        int i14 = i13;
        String type = l0Var.f37366l;
        Boolean bool2 = (i10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? l0Var.f37367m : bool;
        l0Var.getClass();
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(run, "run");
        kotlin.jvm.internal.m.f(state, "state");
        kotlin.jvm.internal.m.f(type, "type");
        return new l0(server, run, state, j11, i11, i12, j12, i14, z8, j13, i0Var2, type, bool2);
    }

    public final String b() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("server", this.f37356a).put("run", this.f37357b).put("state", this.f37358c).put("startedAt", this.f37359d).put("boot", this.f37360e).put("app", this.f37361f).put("aliveAt", this.f37362g).put("battery", this.f37363h).put("charging", this.f37364i).put("runningAt", this.j).put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, this.f37366l);
        i0 i0Var = this.f37365k;
        if (i0Var != null) {
            jSONObjectPut.put("planned", i0Var.name());
        }
        Boolean bool = this.f37367m;
        if (bool != null) {
            jSONObjectPut.put("premium", bool.booleanValue());
        }
        String string = jSONObjectPut.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final l0 c(long j) {
        long j10 = this.j;
        return a(this, j, 0, false, j10 > 0 ? j10 : j, null, null, 7611);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.m.a(this.f37356a, l0Var.f37356a) && kotlin.jvm.internal.m.a(this.f37357b, l0Var.f37357b) && kotlin.jvm.internal.m.a(this.f37358c, l0Var.f37358c) && this.f37359d == l0Var.f37359d && this.f37360e == l0Var.f37360e && this.f37361f == l0Var.f37361f && this.f37362g == l0Var.f37362g && this.f37363h == l0Var.f37363h && this.f37364i == l0Var.f37364i && this.j == l0Var.j && this.f37365k == l0Var.f37365k && kotlin.jvm.internal.m.a(this.f37366l, l0Var.f37366l) && kotlin.jvm.internal.m.a(this.f37367m, l0Var.f37367m);
    }

    public final int hashCode() {
        int iG = s.f0.g(s.f0.f(com.google.android.recaptcha.internal.a.u(this.f37363h, s.f0.g(com.google.android.recaptcha.internal.a.u(this.f37361f, com.google.android.recaptcha.internal.a.u(this.f37360e, s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f37356a.hashCode() * 31, 31, this.f37357b), 31, this.f37358c), this.f37359d, 31), 31), 31), this.f37362g, 31), 31), 31, this.f37364i), this.j, 31);
        i0 i0Var = this.f37365k;
        int iD = com.google.android.recaptcha.internal.a.d((iG + (i0Var == null ? 0 : i0Var.hashCode())) * 31, 31, this.f37366l);
        Boolean bool = this.f37367m;
        return iD + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Marker(server=" + this.f37356a + ", run=" + this.f37357b + ", state=" + this.f37358c + ", startedAt=" + this.f37359d + ", boot=" + this.f37360e + ", app=" + this.f37361f + ", aliveAt=" + this.f37362g + ", battery=" + this.f37363h + ", charging=" + this.f37364i + ", runningAt=" + this.j + ", planned=" + this.f37365k + ", type=" + this.f37366l + ", premium=" + this.f37367m + ')';
    }

    public l0(String server, String run, String str, long j, int i4, int i10, long j10, int i11, boolean z2, long j11, i0 i0Var, String type, Boolean bool) {
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(run, "run");
        kotlin.jvm.internal.m.f(type, "type");
        this.f37356a = server;
        this.f37357b = run;
        this.f37358c = str;
        this.f37359d = j;
        this.f37360e = i4;
        this.f37361f = i10;
        this.f37362g = j10;
        this.f37363h = i11;
        this.f37364i = z2;
        this.j = j11;
        this.f37365k = i0Var;
        this.f37366l = type;
        this.f37367m = bool;
    }
}
