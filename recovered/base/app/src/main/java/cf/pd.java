package cf;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class pd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f4604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f4606f;

    public pd(List list, String str, Set notStable, String str2, LinkedHashSet linkedHashSet, int i4) {
        boolean z2 = (i4 & 1) == 0;
        list = (i4 & 2) != 0 ? wf.t.f35060a : list;
        str = (i4 & 4) != 0 ? null : str;
        int i10 = i4 & 8;
        wf.v vVar = wf.v.f35062a;
        notStable = i10 != 0 ? vVar : notStable;
        str2 = (i4 & 16) != 0 ? null : str2;
        Set set = (i4 & 32) != 0 ? vVar : linkedHashSet;
        kotlin.jvm.internal.m.f(notStable, "notStable");
        this.f4601a = z2;
        this.f4602b = list;
        this.f4603c = str;
        this.f4604d = notStable;
        this.f4605e = str2;
        this.f4606f = set;
    }

    public final String a() {
        return this.f4603c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd)) {
            return false;
        }
        pd pdVar = (pd) obj;
        return this.f4601a == pdVar.f4601a && kotlin.jvm.internal.m.a(this.f4602b, pdVar.f4602b) && kotlin.jvm.internal.m.a(this.f4603c, pdVar.f4603c) && kotlin.jvm.internal.m.a(this.f4604d, pdVar.f4604d) && kotlin.jvm.internal.m.a(this.f4605e, pdVar.f4605e) && kotlin.jvm.internal.m.a(this.f4606f, pdVar.f4606f);
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f4602b, Boolean.hashCode(this.f4601a) * 31, 31);
        String str = this.f4603c;
        int iHashCode = (this.f4604d.hashCode() + ((iE + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f4605e;
        return this.f4606f.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PaperVersionsState(loading=" + this.f4601a + ", versions=" + this.f4602b + ", error=" + this.f4603c + ", notStable=" + this.f4604d + ", defaultVersion=" + this.f4605e + ", pluginTested=" + this.f4606f + ')';
    }
}
