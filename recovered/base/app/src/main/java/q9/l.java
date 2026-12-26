package q9;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f30418c;

    public l(m mVar) {
        this.f30418c = mVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i4) {
        m mVar = this.f30418c;
        return new AbstractMap.SimpleImmutableEntry(mVar.f30421d.f30424c.f30447f.get(i4), mVar.f30421d.f30425d.get(i4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30418c.f30421d.f30425d.size();
    }
}
