package qf;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f30592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f30594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kg.c f30595d;

    public d5(WeakReference weakReference, String nonce, kg.c cVar, kg.c cVar2) {
        kotlin.jvm.internal.m.f(nonce, "nonce");
        this.f30592a = weakReference;
        this.f30593b = nonce;
        this.f30594c = cVar;
        this.f30595d = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) obj;
        return kotlin.jvm.internal.m.a(this.f30592a, d5Var.f30592a) && kotlin.jvm.internal.m.a(this.f30593b, d5Var.f30593b) && kotlin.jvm.internal.m.a(this.f30594c, d5Var.f30594c) && kotlin.jvm.internal.m.a(this.f30595d, d5Var.f30595d);
    }

    public final int hashCode() {
        return this.f30595d.hashCode() + ((this.f30594c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f30592a.hashCode() * 31, 31, this.f30593b)) * 31);
    }

    public final String toString() {
        return "PendingShow(activity=" + this.f30592a + ", nonce=" + this.f30593b + ", reward=" + this.f30594c + ", unavailable=" + this.f30595d + ')';
    }
}
