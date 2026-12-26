package l1;

import android.view.KeyEvent;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f26498a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return m.a(this.f26498a, ((b) obj).f26498a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26498a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f26498a + ')';
    }
}
