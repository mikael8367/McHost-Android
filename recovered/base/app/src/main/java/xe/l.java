package xe;

import wf.z;
import x9.a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f36001e = new l("auto", "Auto", "Lowest ping", null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f36002f = new l("local_wifi", "Local WiFi", "Same Wi-Fi only", null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f36003g = new l("port_forwarding", "Port Forwarding", "Router UPnP", null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f36004h = z.p0(new vf.g("eu", new vf.g("EU1", "Europe relay")), new vf.g("us", new vf.g("US1", "US relay")));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f36005i = a0.h("eu", null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36009d;

    public l(String str, String str2, String str3, String str4) {
        this.f36006a = str;
        this.f36007b = str2;
        this.f36008c = str3;
        this.f36009d = str4;
    }

    public final String a() {
        return this.f36009d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l) && kotlin.jvm.internal.m.a(((l) obj).f36006a, this.f36006a);
    }

    public final int hashCode() {
        return this.f36006a.hashCode();
    }

    public final String toString() {
        return this.f36007b;
    }
}
