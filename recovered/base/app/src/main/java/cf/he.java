package cf;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class he {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f3899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f3900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f3901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f3903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f3906i;

    public he(String str, Set set, Set set2, Set set3, String str2, Integer num, ArrayList arrayList, List list, List list2) {
        this.f3898a = str;
        this.f3899b = set;
        this.f3900c = set2;
        this.f3901d = set3;
        this.f3902e = str2;
        this.f3903f = num;
        this.f3904g = arrayList;
        this.f3905h = list;
        this.f3906i = list2;
    }

    public final Set a() {
        return this.f3899b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he)) {
            return false;
        }
        he heVar = (he) obj;
        return this.f3898a.equals(heVar.f3898a) && this.f3899b.equals(heVar.f3899b) && this.f3900c.equals(heVar.f3900c) && this.f3901d.equals(heVar.f3901d) && kotlin.jvm.internal.m.a(this.f3902e, heVar.f3902e) && kotlin.jvm.internal.m.a(this.f3903f, heVar.f3903f) && this.f3904g.equals(heVar.f3904g) && this.f3905h.equals(heVar.f3905h) && this.f3906i.equals(heVar.f3906i);
    }

    public final int hashCode() {
        int iHashCode = (this.f3901d.hashCode() + ((this.f3900c.hashCode() + ((this.f3899b.hashCode() + (this.f3898a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.f3902e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f3903f;
        return this.f3906i.hashCode() + com.google.android.recaptcha.internal.a.e(this.f3905h, (this.f3904g.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PluginInspection(name=" + this.f3898a + ", requiredPlugins=" + this.f3899b + ", optionalPlugins=" + this.f3900c + ", provides=" + this.f3901d + ", apiVersion=" + this.f3902e + ", entryPointJava=" + this.f3903f + ", nativeFiles=" + this.f3904g + ", libraries=" + this.f3905h + ", warnings=" + this.f3906i + ')';
    }
}
