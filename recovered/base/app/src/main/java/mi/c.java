package mi;

import java.util.Collections;
import java.util.List;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f28196a = new c();

    @Override // mi.u
    public final Object get(int i4) {
        throw new IndexOutOfBoundsException(f0.n("Index: ", i4, ", Size: 0"));
    }

    @Override // mi.u
    public final int size() {
        return 0;
    }

    @Override // mi.u
    public final List toList() {
        return Collections.EMPTY_LIST;
    }
}
