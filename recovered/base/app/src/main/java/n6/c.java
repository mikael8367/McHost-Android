package n6;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f28398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f28399b;

    public c(Bitmap bitmap, Map map) {
        this.f28398a = bitmap;
        this.f28399b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return m.a(this.f28398a, cVar.f28398a) && m.a(this.f28399b, cVar.f28399b);
    }

    public final int hashCode() {
        return this.f28399b.hashCode() + (this.f28398a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f28398a + ", extras=" + this.f28399b + ')';
    }
}
