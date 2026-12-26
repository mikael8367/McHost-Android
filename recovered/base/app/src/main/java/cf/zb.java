package cf;

import com.google.android.gms.internal.ads.zu;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f5424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zu f5425b;

    public zb(LinkedHashMap linkedHashMap, zu zuVar) {
        this.f5424a = linkedHashMap;
        this.f5425b = zuVar;
    }

    public final zu a() {
        return this.f5425b;
    }

    public final Map b() {
        return this.f5424a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) obj;
        return this.f5424a.equals(zbVar.f5424a) && this.f5425b.equals(zbVar.f5425b);
    }

    public final int hashCode() {
        return this.f5425b.hashCode() + (this.f5424a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(proofs=" + this.f5424a + ", presence=" + this.f5425b + ')';
    }
}
