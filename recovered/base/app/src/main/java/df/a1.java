package df;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Set f19733g = wf.l.W(new String[]{"simple-voice-chat", "plasmo-voice", "geyser", "geyser-webrtc"});

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final sg.i f19734h = new sg.i("(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19740f;

    public a1(String service, int i4, int i10, String hostname, String str, String playerHost) {
        kotlin.jvm.internal.m.f(service, "service");
        kotlin.jvm.internal.m.f(hostname, "hostname");
        kotlin.jvm.internal.m.f(playerHost, "playerHost");
        this.f19735a = service;
        this.f19736b = i4;
        this.f19737c = i10;
        this.f19738d = hostname;
        this.f19739e = str;
        this.f19740f = playerHost;
        if (!f19733g.contains(service)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1024 > i4 || i4 >= 65536 || 1024 > i10 || i10 >= 65536) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!x8.b.f("[a-z0-9-]{1,63}\\.mchostapp\\.com", "compile(...)", hostname)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (str != null && !f19734h.e(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!playerHost.equals(hostname) && !kotlin.jvm.internal.m.a(e1.a(playerHost), playerHost)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final String a() {
        return this.f19740f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return kotlin.jvm.internal.m.a(this.f19735a, a1Var.f19735a) && this.f19736b == a1Var.f19736b && this.f19737c == a1Var.f19737c && kotlin.jvm.internal.m.a(this.f19738d, a1Var.f19738d) && kotlin.jvm.internal.m.a(this.f19739e, a1Var.f19739e) && kotlin.jvm.internal.m.a(this.f19740f, a1Var.f19740f);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f19737c, com.google.android.recaptcha.internal.a.u(this.f19736b, this.f19735a.hashCode() * 31, 31), 31), 31, this.f19738d);
        String str = this.f19739e;
        return this.f19740f.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginUdpChannel(service=");
        sb2.append(this.f19735a);
        sb2.append(", localPort=");
        sb2.append(this.f19736b);
        sb2.append(", remotePort=");
        sb2.append(this.f19737c);
        sb2.append(", hostname=");
        sb2.append(this.f19738d);
        sb2.append(", publicIp=");
        sb2.append(this.f19739e);
        sb2.append(", playerHost=");
        return l.c.m(sb2, this.f19740f, ')');
    }
}
