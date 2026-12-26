package cf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f4841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f4843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f4844d;

    public sb(LinkedHashMap linkedHashMap, ArrayList arrayList, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap2) {
        this.f4841a = linkedHashMap;
        this.f4842b = arrayList;
        this.f4843c = linkedHashSet;
        this.f4844d = linkedHashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb)) {
            return false;
        }
        sb sbVar = (sb) obj;
        return this.f4841a.equals(sbVar.f4841a) && this.f4842b.equals(sbVar.f4842b) && this.f4843c.equals(sbVar.f4843c) && this.f4844d.equals(sbVar.f4844d);
    }

    public final int hashCode() {
        return this.f4844d.hashCode() + ((this.f4843c.hashCode() + ((this.f4842b.hashCode() + (this.f4841a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Plan(entries=" + this.f4841a + ", effective=" + this.f4842b + ", unsupported=" + this.f4843c + ", reviewedClientRoles=" + this.f4844d + ')';
    }
}
