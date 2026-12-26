package j6;

import android.graphics.drawable.Drawable;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f24845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g6.f f24847c;

    public d(Drawable drawable, boolean z2, g6.f fVar) {
        this.f24845a = drawable;
        this.f24846b = z2;
        this.f24847c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.m.a(this.f24845a, dVar.f24845a) && this.f24846b == dVar.f24846b && this.f24847c == dVar.f24847c;
    }

    public final int hashCode() {
        return this.f24847c.hashCode() + f0.f(this.f24845a.hashCode() * 31, 31, this.f24846b);
    }
}
