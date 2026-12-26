package c4;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import xf.e;
import zb.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2966d;

    public c() {
        if (d.f37142b == null) {
            d.f37142b = new d(7);
        }
    }

    public int a(int i4) {
        if (i4 < this.f2965c) {
            return ((ByteBuffer) this.f2966d).getShort(this.f2964b + i4);
        }
        return 0;
    }

    public void c() {
        if (((e) this.f2966d).D != this.f2965c) {
            throw new ConcurrentModificationException();
        }
    }

    public void d() {
        while (true) {
            int i4 = this.f2963a;
            e eVar = (e) this.f2966d;
            if (i4 >= eVar.f36032f || eVar.f36029c[i4] >= 0) {
                return;
            } else {
                this.f2963a = i4 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f2963a < ((e) this.f2966d).f36032f;
    }

    public void remove() {
        e eVar = (e) this.f2966d;
        c();
        if (this.f2964b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        eVar.d();
        eVar.m(this.f2964b);
        this.f2964b = -1;
        this.f2965c = eVar.D;
    }
}
