package a2;

import cf.l3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f83a = new g(6, "", null);

    public static final ArrayList a(List list, int i4, int i10) {
        if (i4 > i10) {
            throw new IllegalArgumentException(("start (" + i4 + ") should be less than or equal to end (" + i10 + ')').toString());
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                e eVar = (e) obj;
                if (c(i4, i10, eVar.f73b, eVar.f74c)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                e eVar2 = (e) arrayList.get(i12);
                arrayList2.add(new e(eVar2.f72a, Math.max(i4, eVar2.f73b) - i4, Math.min(i10, eVar2.f74c) - i4, eVar2.f75d));
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return null;
    }

    public static final List b(g gVar, int i4, int i10) {
        List list;
        if (i4 == i10 || (list = gVar.f80b) == null) {
            return null;
        }
        if (i4 == 0 && i10 >= gVar.f79a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            e eVar = (e) obj;
            if (c(i4, i10, eVar.f73b, eVar.f74c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            e eVar2 = (e) arrayList.get(i12);
            arrayList2.add(new e(eVar2.f72a, l3.n(eVar2.f73b, i4, i10) - i4, l3.n(eVar2.f74c, i4, i10) - i4));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    public static final boolean c(int i4, int i10, int i11, int i12) {
        boolean z2;
        boolean z8;
        if (Math.max(i4, i11) >= Math.min(i10, i12)) {
            if (i4 > i11 || i12 > i10) {
                if (i11 <= i4 && i10 <= i12) {
                    if (i12 == i10) {
                        if (i4 == i10) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i11 == i12) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z2 == z8) {
                        }
                    }
                }
                return false;
            }
            if (i10 == i12) {
                if ((i11 == i12) != (i4 == i10)) {
                    if (i11 <= i4) {
                        if (i12 == i10) {
                            if (i4 == i10) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i11 == i12) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z2 == z8) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
