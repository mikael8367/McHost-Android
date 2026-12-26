package sh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.p0 f32274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedList[] f32275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32277d;

    public o0() {
        c cVar = c.f32225g;
        this.f32276c = 0;
        this.f32274a = cVar;
        this.f32277d = (int) Math.floor(((double) 16) * 0.75d);
        this.f32275b = new LinkedList[8];
    }

    @Override // java.util.Map
    public final void clear() {
        this.f32275b = new LinkedList[16];
        this.f32276c = 0;
        this.f32277d = (int) Math.floor(((double) 16) * 0.75d);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Set entrySet() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        androidx.room.p0 p0Var = this.f32274a;
        int i4 = p0Var.i(obj);
        LinkedList[] linkedListArr = this.f32275b;
        LinkedList<uh.a> linkedList = linkedListArr[i4 & (linkedListArr.length - 1)];
        if (linkedList == null) {
            return null;
        }
        for (uh.a aVar : linkedList) {
            if (p0Var.f(aVar.f33629a, obj)) {
                return aVar.f33630b;
            }
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        uh.a aVar;
        int iP = 0;
        for (LinkedList linkedList : this.f32275b) {
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext() && (aVar = (uh.a) it.next()) != null) {
                    iP = cf.v.P(iP, this.f32274a.i(aVar.f33629a));
                }
            }
        }
        return cf.v.y(iP, this.f32276c);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f32276c == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        uh.a aVar;
        if (obj == null) {
            return null;
        }
        int i4 = this.f32276c;
        if (i4 > this.f32277d) {
            LinkedList[] linkedListArr = this.f32275b;
            int length = linkedListArr.length * 2;
            this.f32275b = new LinkedList[length];
            this.f32277d = (int) (((double) length) * 0.75d);
            for (LinkedList linkedList : linkedListArr) {
                if (linkedList != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext() && (aVar = (uh.a) it.next()) != null) {
                        put(aVar.f33629a, aVar.f33630b);
                    }
                }
            }
            this.f32276c = i4;
        }
        androidx.room.p0 p0Var = this.f32274a;
        int i10 = p0Var.i(obj);
        LinkedList[] linkedListArr2 = this.f32275b;
        int length2 = i10 & (linkedListArr2.length - 1);
        LinkedList<uh.a> linkedList2 = linkedListArr2[length2];
        if (linkedList2 == null) {
            linkedList2 = new LinkedList();
            linkedListArr2[length2] = linkedList2;
        }
        for (uh.a aVar2 : linkedList2) {
            if (p0Var.f(aVar2.f33629a, obj)) {
                Object obj3 = aVar2.f33630b;
                aVar2.f33630b = obj2;
                this.f32276c++;
                return obj3;
            }
        }
        linkedList2.add(new uh.a(obj, obj2));
        this.f32276c++;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f32276c;
    }

    public final String toString() {
        uh.a aVar;
        if (this.f32276c == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        boolean z2 = true;
        for (LinkedList linkedList : this.f32275b) {
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext() && (aVar = (uh.a) it.next()) != null) {
                    if (z2) {
                        z2 = false;
                    } else {
                        sb2.append(", ");
                    }
                    sb2.append(aVar.toString());
                }
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        ArrayList arrayList = new ArrayList(this.f32276c);
        for (LinkedList linkedList : this.f32275b) {
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((uh.a) it.next()).f33630b);
                }
            }
        }
        return arrayList;
    }
}
