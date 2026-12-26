package g6;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BitmapDrawable f22075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22076b;

    public g(BitmapDrawable bitmapDrawable, boolean z2) {
        this.f22075a = bitmapDrawable;
        this.f22076b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f22075a.equals(gVar.f22075a) && this.f22076b == gVar.f22076b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22076b) + (this.f22075a.hashCode() * 31);
    }
}
