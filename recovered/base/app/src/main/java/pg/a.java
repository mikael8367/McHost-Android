package pg;

import java.util.Iterator;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Iterable, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f29938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f29939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29940c = 1;

    public a(char c10, char c11) {
        this.f29938a = c10;
        this.f29939b = (char) e0.i(c10, c11, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f29938a, this.f29939b, this.f29940c);
    }
}
