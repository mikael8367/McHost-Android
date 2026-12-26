package bb;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    default Object a(Class cls) {
        return d(u.a(cls));
    }

    bc.b b(u uVar);

    default bc.b c(Class cls) {
        return g(u.a(cls));
    }

    default Object d(u uVar) {
        bc.b bVarG = g(uVar);
        if (bVarG == null) {
            return null;
        }
        return bVarG.get();
    }

    default Set e(u uVar) {
        return (Set) b(uVar).get();
    }

    bc.b g(u uVar);

    s h(u uVar);
}
