package mi;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface u {
    default y a(int i4) {
        Object obj = get(i4);
        if (obj instanceof y) {
            return (y) obj;
        }
        StringBuilder sbD = x8.b.d("key at index ", i4, " is a ");
        sbD.append(a0.a(obj));
        throw new v(sbD.toString());
    }

    Object get(int i4);

    int size();

    List toList();
}
