package sh;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Set {
    public boolean C;
    public final boolean D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BitSet f32238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32239f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32234a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32236c = new ArrayList(7);
    public int E = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f32235b = new d(c.f32224f);

    public e(boolean z2) {
        this.D = z2;
    }

    public final void a(b bVar, androidx.room.g0 g0Var) {
        if (this.f32234a) {
            throw new IllegalStateException("This set is readonly");
        }
        if (bVar.f32217e != u0.f32297a) {
            this.f32239f = true;
        }
        if ((bVar.f32216d & (-1073741825)) > 0) {
            this.C = true;
        }
        b bVar2 = (b) this.f32235b.d(bVar);
        if (bVar2 == bVar) {
            this.E = -1;
            this.f32236c.add(bVar);
            return;
        }
        n0 n0VarG = n0.g(bVar2.f32215c, bVar.f32215c, !this.D, g0Var);
        int iMax = Math.max(bVar2.f32216d, bVar.f32216d);
        bVar2.f32216d = iMax;
        if ((bVar.f32216d & 1073741824) != 0) {
            bVar2.f32216d = iMax | 1073741824;
        }
        bVar2.f32215c = n0VarG;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        a((b) obj, null);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            a((b) it.next(), null);
        }
        return false;
    }

    public final void b(i0 i0Var) {
        if (this.f32234a) {
            throw new IllegalStateException("This set is readonly");
        }
        if (this.f32235b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            b bVar = (b) obj;
            n0 n0VarB = bVar.f32215c;
            oj.a aVar = i0Var.f32244b;
            if (aVar != null) {
                synchronized (aVar) {
                    n0VarB = n0.b(n0VarB, i0Var.f32244b, new IdentityHashMap());
                }
            }
            bVar.f32215c = n0VarB;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        if (this.f32234a) {
            throw new IllegalStateException("This set is readonly");
        }
        this.f32236c.clear();
        this.E = -1;
        this.f32235b.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        d dVar = this.f32235b;
        if (dVar != null) {
            return dVar.contains(obj);
        }
        throw new UnsupportedOperationException("This method is not implemented for readonly sets.");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        ArrayList arrayList = this.f32236c;
        return arrayList != null && arrayList.equals(eVar.f32236c) && this.D == eVar.D && this.f32237d == eVar.f32237d && this.f32238e == eVar.f32238e && this.f32239f == eVar.f32239f && this.C == eVar.C;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        boolean z2 = this.f32234a;
        ArrayList arrayList = this.f32236c;
        if (!z2) {
            return arrayList.hashCode();
        }
        if (this.E == -1) {
            this.E = arrayList.hashCode();
        }
        return this.E;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f32236c.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f32236c.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f32236c.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return (b[]) this.f32235b.toArray();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32236c.toString());
        if (this.f32239f) {
            sb2.append(",hasSemanticContext=");
            sb2.append(this.f32239f);
        }
        if (this.f32237d != 0) {
            sb2.append(",uniqueAlt=");
            sb2.append(this.f32237d);
        }
        if (this.f32238e != null) {
            sb2.append(",conflictingAlts=");
            sb2.append(this.f32238e);
        }
        if (this.C) {
            sb2.append(",dipsIntoOuterContext");
        }
        return sb2.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f32235b.toArray(objArr);
    }
}
