package cf;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f5153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f5154e;

    public w3(String str, String str2, String str3, Map map, LinkedHashMap linkedHashMap) {
        this.f5150a = str;
        this.f5151b = str2;
        this.f5152c = str3;
        this.f5153d = map;
        this.f5154e = linkedHashMap;
    }

    public final String a() {
        return this.f5151b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return this.f5150a.equals(w3Var.f5150a) && this.f5151b.equals(w3Var.f5151b) && this.f5152c.equals(w3Var.f5152c) && kotlin.jvm.internal.m.a(this.f5153d, w3Var.f5153d) && this.f5154e.equals(w3Var.f5154e);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5150a.hashCode() * 31, 31, this.f5151b), 31, this.f5152c);
        Map map = this.f5153d;
        return this.f5154e.hashCode() + ((iD + (map == null ? 0 : map.hashCode())) * 31);
    }

    public final String toString() {
        return "Proof(id=" + this.f5150a + ", version=" + this.f5151b + ", environment=" + this.f5152c + ", required=" + this.f5153d + ", providedVersions=" + this.f5154e + ')';
    }
}
