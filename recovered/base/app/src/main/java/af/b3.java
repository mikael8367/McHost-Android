package af;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q3 f440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f447h;

    public b3(q3 q3Var, List players, long j, int i4, String diagnostics, int i10, int i11, int i12) {
        q3Var = (i12 & 1) != 0 ? q3.f782e : q3Var;
        players = (i12 & 2) != 0 ? wf.t.f35060a : players;
        j = (i12 & 8) != 0 ? 0L : j;
        i4 = (i12 & 16) != 0 ? 0 : i4;
        diagnostics = (i12 & 32) != 0 ? "" : diagnostics;
        i10 = (i12 & 64) != 0 ? 0 : i10;
        i11 = (i12 & 128) != 0 ? 0 : i11;
        kotlin.jvm.internal.m.f(players, "players");
        kotlin.jvm.internal.m.f(diagnostics, "diagnostics");
        this.f440a = q3Var;
        this.f441b = players;
        this.f442c = null;
        this.f443d = j;
        this.f444e = i4;
        this.f445f = diagnostics;
        this.f446g = i10;
        this.f447h = i11;
    }

    public final int a() {
        return this.f444e;
    }

    public final int b() {
        return this.f447h;
    }

    public final boolean c() {
        int i4;
        q3 q3Var = q3.f781d;
        q3 q3Var2 = this.f440a;
        return (q3Var2 == q3Var || q3Var2 == q3.f780c) && (i4 = this.f446g) > 0 && this.f447h < i4;
    }

    public final int d() {
        return this.f446g;
    }

    public final q3 e() {
        return this.f440a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return this.f440a == b3Var.f440a && kotlin.jvm.internal.m.a(this.f441b, b3Var.f441b) && kotlin.jvm.internal.m.a(this.f442c, b3Var.f442c) && this.f443d == b3Var.f443d && this.f444e == b3Var.f444e && kotlin.jvm.internal.m.a(this.f445f, b3Var.f445f) && this.f446g == b3Var.f446g && this.f447h == b3Var.f447h;
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f441b, this.f440a.hashCode() * 31, 31);
        String str = this.f442c;
        return Integer.hashCode(this.f447h) + com.google.android.recaptcha.internal.a.u(this.f446g, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f444e, s.f0.g((iE + (str == null ? 0 : str.hashCode())) * 31, this.f443d, 31), 31), 31, this.f445f), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MapLiveState(status=");
        sb2.append(this.f440a);
        sb2.append(", players=");
        sb2.append(this.f441b);
        sb2.append(", error=");
        sb2.append(this.f442c);
        sb2.append(", receivedAt=");
        sb2.append(this.f443d);
        sb2.append(", mappedChunks=");
        sb2.append(this.f444e);
        sb2.append(", diagnostics=");
        sb2.append(this.f445f);
        sb2.append(", savedTotal=");
        sb2.append(this.f446g);
        sb2.append(", savedDone=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f447h, ')');
    }
}
