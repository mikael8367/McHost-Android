package q6;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30354a;

    public c(Context context) {
        this.f30354a = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return m.a(this.f30354a, ((c) obj).f30354a);
        }
        return false;
    }

    @Override // q6.h
    public final Object f(e6.h hVar) {
        DisplayMetrics displayMetrics = this.f30354a.getResources().getDisplayMetrics();
        a aVar = new a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new g(aVar, aVar);
    }

    public final int hashCode() {
        return this.f30354a.hashCode();
    }
}
