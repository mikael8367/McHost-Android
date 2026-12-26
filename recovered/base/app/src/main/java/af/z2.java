package af;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f961b;

    public z2(JSONObject jSONObject, ArrayList arrayList) {
        this.f960a = jSONObject;
        this.f961b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        return this.f960a.equals(z2Var.f960a) && this.f961b.equals(z2Var.f961b);
    }

    public final int hashCode() {
        return this.f961b.hashCode() + (this.f960a.hashCode() * 31);
    }

    public final String toString() {
        return "MapFrame(metadata=" + this.f960a + ", tiles=" + this.f961b + ')';
    }
}
