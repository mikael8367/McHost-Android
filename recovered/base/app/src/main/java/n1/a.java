package n1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28284b;

    public a(int i4) {
        this.f28284b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f28284b == ((a) obj).f28284b;
    }

    public final int hashCode() {
        return this.f28284b;
    }

    public final String toString() {
        return com.google.android.recaptcha.internal.a.n(new StringBuilder("AndroidPointerIcon(type="), this.f28284b, ')');
    }
}
