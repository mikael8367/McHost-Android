package w8;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34791c;

    public i0(String str, boolean z2) {
        z.e(str);
        this.f34789a = str;
        z.e("com.google.android.gms");
        this.f34790b = "com.google.android.gms";
        this.f34791c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return z.l(this.f34789a, i0Var.f34789a) && z.l(this.f34790b, i0Var.f34790b) && z.l(null, null) && this.f34791c == i0Var.f34791c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34789a, this.f34790b, null, 4225, Boolean.valueOf(this.f34791c)});
    }

    public final String toString() {
        String str = this.f34789a;
        if (str != null) {
            return str;
        }
        z.h(null);
        throw null;
    }
}
