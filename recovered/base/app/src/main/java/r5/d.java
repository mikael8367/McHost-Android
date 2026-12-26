package r5;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f31421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31422b;

    public d(boolean z2, Uri uri) {
        this.f31421a = uri;
        this.f31422b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        d dVar = (d) obj;
        return kotlin.jvm.internal.m.a(this.f31421a, dVar.f31421a) && this.f31422b == dVar.f31422b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31422b) + (this.f31421a.hashCode() * 31);
    }
}
