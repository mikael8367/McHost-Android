package w8;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements com.google.android.gms.common.api.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f34827b = new o(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34828a;

    public /* synthetic */ o(String str) {
        this.f34828a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            return z.l(this.f34828a, ((o) obj).f34828a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34828a});
    }
}
