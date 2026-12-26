package o8;

import com.google.android.gms.internal.p000firebaseauthapi.f;
import java.util.Arrays;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.android.gms.common.api.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f28573c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28575b;

    static {
        f fVar = new f(22, false);
        fVar.f16407c = Boolean.FALSE;
        f28573c = new b(fVar);
    }

    public b(f fVar) {
        this.f28574a = ((Boolean) fVar.f16407c).booleanValue();
        this.f28575b = (String) fVar.f16406b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return z.l(null, null) && this.f28574a == bVar.f28574a && z.l(this.f28575b, bVar.f28575b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f28574a), this.f28575b});
    }
}
