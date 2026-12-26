package mi;

import cf.oh;
import java.util.Arrays;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a0 f28215c;

    @Override // mi.m
    public final void b(Object obj, x xVar) {
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).longValue());
        }
        a0 a0Var = this.f28215c;
        Optional optionalFindAny = Arrays.stream(a0.values()).filter(new oh(obj.getClass(), 1)).findAny();
        if (!optionalFindAny.isPresent()) {
            throw new IllegalArgumentException("Unsupported type ".concat(obj.getClass().getSimpleName()));
        }
        if (this.f28215c == null) {
            this.f28215c = (a0) optionalFindAny.get();
        } else if (optionalFindAny.get() != this.f28215c) {
            StringBuilder sb2 = new StringBuilder("Cannot add a ");
            sb2.append(a0.a(obj));
            sb2.append(" to an array containing ");
            throw new v(l.c.n(sb2, this.f28215c.f28187a, "s"));
        }
        try {
            super.b(obj, xVar);
        } catch (Throwable th2) {
            this.f28215c = a0Var;
            throw th2;
        }
    }
}
