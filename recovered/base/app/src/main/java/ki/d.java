package ki;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends ArrayList implements c {
    @Override // ki.c
    public final int b(c cVar) {
        if (cVar != null) {
            int type = cVar.getType();
            if (type != 0) {
                int iB = 1;
                if (type != 1) {
                    if (type == 2) {
                        Iterator<E> it = iterator();
                        Iterator<E> it2 = ((d) cVar).iterator();
                        do {
                            if (it.hasNext() || it2.hasNext()) {
                                c cVar2 = it.hasNext() ? (c) it.next() : null;
                                c cVar3 = it2.hasNext() ? (c) it2.next() : null;
                                if (cVar2 == null) {
                                    iB = cVar3 == null ? 0 : cVar3.b(cVar2) * (-1);
                                } else {
                                    iB = cVar2.b(cVar3);
                                }
                            }
                        } while (iB == 0);
                    } else if (type != 3 && type != 4) {
                        throw new IllegalStateException("invalid item: " + cVar.getClass());
                    }
                }
                return iB;
            }
            return -1;
        }
        if (size() != 0) {
            int size = size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = get(i4);
                i4++;
                int iB2 = ((c) obj).b(null);
                if (iB2 != 0) {
                    return iB2;
                }
            }
        }
        return 0;
    }

    @Override // ki.c
    public final boolean d() {
        return size() == 0;
    }

    @Override // ki.c
    public final int getType() {
        return 2;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = get(i4);
            i4++;
            c cVar = (c) obj;
            if (sb2.length() > 0) {
                sb2.append(cVar instanceof d ? '-' : '.');
            }
            sb2.append(cVar);
        }
        return sb2.toString();
    }
}
