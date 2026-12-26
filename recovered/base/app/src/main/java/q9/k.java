package q9;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e implements Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f30415c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient i f30416b;

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k) && (this instanceof u) && (((k) obj) instanceof u) && ((u) this).f30443e != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return size() == set.size() && containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public i g() {
        i iVar = this.f30416b;
        if (iVar != null) {
            return iVar;
        }
        i iVarH = h();
        this.f30416b = iVarH;
        return iVarH;
    }

    public i h() {
        Object[] array = toArray(e.f30394a);
        f fVar = i.f30407b;
        return i.i(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return a.b(this);
    }
}
