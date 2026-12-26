package w2;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f34515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f34516b;

    public i(Resources resources, Resources.Theme theme) {
        this.f34515a = resources;
        this.f34516b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f34515a.equals(iVar.f34515a) && Objects.equals(this.f34516b, iVar.f34516b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f34515a, this.f34516b);
    }
}
