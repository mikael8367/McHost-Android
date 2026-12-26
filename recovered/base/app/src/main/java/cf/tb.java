package cf;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wb f4926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f4928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONArray f4929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4930e;

    public tb(wb selection, ArrayList arrayList, Set skipCopies, JSONArray jSONArray, String str) {
        kotlin.jvm.internal.m.f(selection, "selection");
        kotlin.jvm.internal.m.f(skipCopies, "skipCopies");
        this.f4926a = selection;
        this.f4927b = arrayList;
        this.f4928c = skipCopies;
        this.f4929d = jSONArray;
        this.f4930e = str;
    }

    public final List a() {
        return this.f4927b;
    }

    public final JSONArray b() {
        return this.f4929d;
    }

    public final Set c() {
        return this.f4928c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb)) {
            return false;
        }
        tb tbVar = (tb) obj;
        return kotlin.jvm.internal.m.a(this.f4926a, tbVar.f4926a) && this.f4927b.equals(tbVar.f4927b) && kotlin.jvm.internal.m.a(this.f4928c, tbVar.f4928c) && this.f4929d.equals(tbVar.f4929d) && kotlin.jvm.internal.m.a(this.f4930e, tbVar.f4930e);
    }

    public final int hashCode() {
        int iHashCode = (this.f4929d.hashCode() + ((this.f4928c.hashCode() + ((this.f4927b.hashCode() + (this.f4926a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.f4930e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Result(selection=");
        sb2.append(this.f4926a);
        sb2.append(", downloads=");
        sb2.append(this.f4927b);
        sb2.append(", skipCopies=");
        sb2.append(this.f4928c);
        sb2.append(", evidence=");
        sb2.append(this.f4929d);
        sb2.append(", warning=");
        return l.c.m(sb2, this.f4930e, ')');
    }
}
