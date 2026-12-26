package hb;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kb.d0 f23249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f23251c;

    public a(kb.d0 d0Var, String str, File file) {
        this.f23249a = d0Var;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f23250b = str;
        this.f23251c = file;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f23249a.equals(aVar.f23249a) && this.f23250b.equals(aVar.f23250b) && this.f23251c.equals(aVar.f23251c);
    }

    public final int hashCode() {
        return ((((this.f23249a.hashCode() ^ 1000003) * 1000003) ^ this.f23250b.hashCode()) * 1000003) ^ this.f23251c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f23249a + ", sessionId=" + this.f23250b + ", reportFile=" + this.f23251c + "}";
    }
}
