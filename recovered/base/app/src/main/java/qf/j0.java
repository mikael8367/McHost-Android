package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30738d;

    public j0(String uid, String str, String str2, String photoUrl) {
        kotlin.jvm.internal.m.f(uid, "uid");
        kotlin.jvm.internal.m.f(photoUrl, "photoUrl");
        this.f30735a = uid;
        this.f30736b = str;
        this.f30737c = str2;
        this.f30738d = photoUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.m.a(this.f30735a, j0Var.f30735a) && kotlin.jvm.internal.m.a(this.f30736b, j0Var.f30736b) && kotlin.jvm.internal.m.a(this.f30737c, j0Var.f30737c) && kotlin.jvm.internal.m.a(this.f30738d, j0Var.f30738d);
    }

    public final int hashCode() {
        return this.f30738d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f30735a.hashCode() * 31, 31, this.f30736b), 31, this.f30737c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GoogleAuthUser(uid=");
        sb2.append(this.f30735a);
        sb2.append(", displayName=");
        sb2.append(this.f30736b);
        sb2.append(", email=");
        sb2.append(this.f30737c);
        sb2.append(", photoUrl=");
        return l.c.m(sb2, this.f30738d, ')');
    }
}
