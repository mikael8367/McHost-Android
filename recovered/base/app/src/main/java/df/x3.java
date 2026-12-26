package df;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f20281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u3 f20282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f20284e;

    public x3(String serverId, File root, u3 claim, xf.b channels) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(claim, "claim");
        kotlin.jvm.internal.m.f(channels, "channels");
        this.f20280a = serverId;
        this.f20281b = root;
        this.f20282c = claim;
        this.f20283d = channels;
        this.f20284e = true;
    }

    public final List a() {
        return this.f20283d;
    }

    public final u3 b() {
        return this.f20282c;
    }

    public final String c() {
        return this.f20280a;
    }

    public final boolean d() {
        return this.f20284e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) obj;
        return kotlin.jvm.internal.m.a(this.f20280a, x3Var.f20280a) && kotlin.jvm.internal.m.a(this.f20281b, x3Var.f20281b) && kotlin.jvm.internal.m.a(this.f20282c, x3Var.f20282c) && kotlin.jvm.internal.m.a(this.f20283d, x3Var.f20283d);
    }

    public final int hashCode() {
        return this.f20283d.hashCode() + ((this.f20282c.hashCode() + ((this.f20281b.hashCode() + (this.f20280a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PreparedVoice(serverId=" + this.f20280a + ", root=" + this.f20281b + ", claim=" + this.f20282c + ", channels=" + this.f20283d + ')';
    }
}
