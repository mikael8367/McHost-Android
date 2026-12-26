package cf;

import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f3624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f3625e;

    public ef(String str, String str2, String str3, LinkedHashSet linkedHashSet, Map map) {
        this.f3621a = str;
        this.f3622b = str2;
        this.f3623c = str3;
        this.f3624d = linkedHashSet;
        this.f3625e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef)) {
            return false;
        }
        ef efVar = (ef) obj;
        return this.f3621a.equals(efVar.f3621a) && this.f3622b.equals(efVar.f3622b) && this.f3623c.equals(efVar.f3623c) && this.f3624d.equals(efVar.f3624d) && kotlin.jvm.internal.m.a(this.f3625e, efVar.f3625e);
    }

    public final int hashCode() {
        int iHashCode = (this.f3624d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3621a.hashCode() * 31, 31, this.f3622b), 31, this.f3623c)) * 31;
        Map map = this.f3625e;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "Proof(id=" + this.f3621a + ", version=" + this.f3622b + ", environment=" + this.f3623c + ", provided=" + this.f3624d + ", required=" + this.f3625e + ')';
    }
}
