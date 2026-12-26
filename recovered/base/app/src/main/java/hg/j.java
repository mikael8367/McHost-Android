package hg;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements rg.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f23449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f23450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f23451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kg.e f23452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23453e;

    public j(File file, k kVar, kg.c cVar, kg.e eVar, int i4) {
        this.f23449a = file;
        this.f23450b = kVar;
        this.f23451c = cVar;
        this.f23452d = eVar;
        this.f23453e = i4;
    }

    public final j c(int i4) {
        if (i4 > 0) {
            return new j(this.f23449a, this.f23450b, this.f23451c, this.f23452d, i4);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i4 + '.');
    }

    @Override // rg.j
    public final Iterator iterator() {
        return new h(this);
    }
}
