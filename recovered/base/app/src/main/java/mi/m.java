package mi;

import cf.oh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class m implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28217a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28218b;

    public m(boolean z2) {
        this.f28218b = z2;
    }

    public void b(Object obj, x xVar) {
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).longValue());
        }
        if (!Arrays.stream(a0.values()).filter(new oh(obj.getClass(), 1)).findAny().isPresent()) {
            throw new IllegalArgumentException("Unsupported type ".concat(obj.getClass().getSimpleName()));
        }
        this.f28217a.add(new l(obj));
    }

    @Override // mi.u
    public final Object get(int i4) {
        return ((l) this.f28217a.get(i4)).f28216a;
    }

    @Override // mi.u
    public final int size() {
        return this.f28217a.size();
    }

    @Override // mi.u
    public final List toList() {
        return (List) this.f28217a.stream().map(new hb.j(4)).collect(Collectors.toList());
    }
}
