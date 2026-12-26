package hj;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends b {
    public final ArrayList j;

    public h(i iVar, boolean z2, ArrayList arrayList, bj.a aVar, xi.a aVar2) {
        super(iVar, aVar, null);
        this.j = arrayList;
        this.f23485i = z2;
    }

    @Override // hj.d
    public final e a() {
        return e.f23487b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            d dVar = (d) obj;
            if (dVar instanceof b) {
                sb2.append(System.identityHashCode(dVar));
            } else {
                sb2.append(dVar.toString());
            }
            sb2.append(",");
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return "<" + h.class.getName() + " (tag=" + this.f23477a + ", value=[" + ((Object) sb2) + "])>";
    }
}
