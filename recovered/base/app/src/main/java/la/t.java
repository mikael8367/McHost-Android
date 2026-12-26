package la;

import cf.th;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f26585c;

    public t(u uVar) {
        this.f26585c = uVar;
    }

    @Override // la.b
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        u uVar = this.f26585c;
        th.k(i4, uVar.f26588f);
        Object[] objArr = uVar.f26587e;
        int i10 = i4 * 2;
        Object obj = objArr[i10];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i10 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26585c.f26588f;
    }
}
