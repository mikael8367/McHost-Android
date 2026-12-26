package uh;

import cf.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import rh.s;
import rh.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33638b;

    static {
        d dVar = new d(new int[0]);
        dVar.b(0, 1114111);
        dVar.f33638b = true;
        new d(new int[0]).f33638b = true;
    }

    public d(d dVar) {
        this(new int[0]);
        c(dVar);
    }

    public final void a(int i4) {
        if (this.f33638b) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        b(i4, i4);
    }

    public final void b(int i4, int i10) {
        c cVar;
        int i11;
        c cVarA = c.a(i4, i10);
        if (this.f33638b) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        if (cVarA.f33636b < cVarA.f33635a) {
            return;
        }
        ArrayList arrayList = this.f33637a;
        ListIterator listIterator = arrayList.listIterator();
        while (true) {
            if (!listIterator.hasNext()) {
                arrayList.add(cVarA);
                return;
            }
            cVar = (c) listIterator.next();
            if (!cVarA.equals(cVar)) {
                i11 = cVarA.f33635a;
                int i12 = cVar.f33636b;
                if (i11 == i12 + 1) {
                    break;
                }
                int i13 = cVarA.f33636b;
                int i14 = cVar.f33635a;
                if (i13 == i14 - 1 || ((i11 >= i14 || i13 >= i14) && i11 <= i12)) {
                    break;
                }
                if (i11 < i14 && i13 < i14) {
                    listIterator.previous();
                    listIterator.add(cVarA);
                    return;
                }
            } else {
                return;
            }
        }
        c cVarA2 = c.a(Math.min(i11, cVar.f33635a), Math.max(cVarA.f33636b, cVar.f33636b));
        listIterator.set(cVarA2);
        while (listIterator.hasNext()) {
            c cVar2 = (c) listIterator.next();
            int i15 = cVarA2.f33635a;
            int i16 = cVar2.f33636b;
            if (i15 != i16 + 1) {
                int i17 = cVarA2.f33636b;
                int i18 = cVar2.f33635a;
                if (i17 != i18 - 1 && ((i15 < i18 && i17 < i18) || i15 > i16)) {
                    return;
                }
            }
            listIterator.remove();
            listIterator.previous();
            listIterator.set(c.a(Math.min(cVarA2.f33635a, cVar2.f33635a), Math.max(cVarA2.f33636b, cVar2.f33636b)));
            listIterator.next();
        }
    }

    public final void c(d dVar) {
        if (dVar == null) {
            return;
        }
        ArrayList arrayList = dVar.f33637a;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            c cVar = (c) arrayList.get(i4);
            b(cVar.f33635a, cVar.f33636b);
        }
    }

    public final boolean d(int i4) {
        ArrayList arrayList = this.f33637a;
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            c cVar = (c) arrayList.get(i11);
            int i12 = cVar.f33635a;
            if (cVar.f33636b < i4) {
                i10 = i11 + 1;
            } else {
                if (i12 <= i4) {
                    return true;
                }
                size = i11 - 1;
            }
        }
        return false;
    }

    public final boolean e() {
        ArrayList arrayList = this.f33637a;
        return arrayList == null || arrayList.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        return this.f33637a.equals(((d) obj).f33637a);
    }

    public final void f() {
        if (this.f33638b) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        ArrayList arrayList = this.f33637a;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            c cVar = (c) arrayList.get(i4);
            int i10 = cVar.f33635a;
            int i11 = cVar.f33636b;
            if (-2 < i10) {
                return;
            }
            if (-2 == i10 && -2 == i11) {
                arrayList.remove(i4);
                return;
            }
            if (-2 == i10) {
                cVar.f33635a = i10 + 1;
                return;
            }
            if (-2 == i11) {
                cVar.f33636b = i11 - 1;
                return;
            }
            if (-2 > i10 && -2 < i11) {
                cVar.f33636b = -3;
                b(-1, i11);
            }
        }
    }

    public final int g() {
        ArrayList arrayList = this.f33637a;
        int size = arrayList.size();
        if (size == 1) {
            c cVar = (c) arrayList.get(0);
            return (cVar.f33636b - cVar.f33635a) + 1;
        }
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar2 = (c) arrayList.get(i10);
            i4 += (cVar2.f33636b - cVar2.f33635a) + 1;
        }
        return i4;
    }

    public final String h(s sVar) {
        String strA;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.f33637a;
        if (arrayList == null || arrayList.isEmpty()) {
            return "{}";
        }
        if (g() > 1) {
            sb2.append("{");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i4 = cVar.f33635a;
            int i10 = cVar.f33636b;
            String strA2 = "<EPSILON>";
            if (i4 == i10) {
                if (i4 == -1) {
                    strA2 = "<EOF>";
                } else if (i4 != -2) {
                    strA2 = ((t) sVar).a(i4);
                }
                sb2.append(strA2);
            } else {
                int i11 = i4;
                while (i11 <= i10) {
                    if (i11 > i4) {
                        sb2.append(", ");
                    }
                    if (i11 == -1) {
                        strA = "<EOF>";
                    } else {
                        strA = i11 == -2 ? "<EPSILON>" : ((t) sVar).a(i11);
                    }
                    sb2.append(strA);
                    i11++;
                }
            }
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        if (g() > 1) {
            sb2.append("}");
        }
        return sb2.toString();
    }

    public final int hashCode() {
        ArrayList arrayList = this.f33637a;
        int size = arrayList.size();
        int iP = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            c cVar = (c) obj;
            iP = v.P(v.P(iP, cVar.f33635a), cVar.f33636b);
        }
        return v.y(iP, arrayList.size() * 2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.f33637a;
        if (arrayList == null || arrayList.isEmpty()) {
            return "{}";
        }
        if (g() > 1) {
            sb2.append("{");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i4 = cVar.f33635a;
            int i10 = cVar.f33636b;
            if (i4 != i10) {
                sb2.append(i4);
                sb2.append("..");
                sb2.append(i10);
            } else if (i4 == -1) {
                sb2.append("<EOF>");
            } else {
                sb2.append(i4);
            }
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        if (g() > 1) {
            sb2.append("}");
        }
        return sb2.toString();
    }

    public d(int... iArr) {
        this.f33637a = new ArrayList(iArr.length);
        for (int i4 : iArr) {
            a(i4);
        }
    }
}
