package pg;

import java.util.NoSuchElementException;
import wf.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29953d;

    public f(int i4, int i10, int i11) {
        this.f29950a = i11;
        this.f29951b = i10;
        boolean z2 = false;
        if (i11 <= 0 ? i4 >= i10 : i4 <= i10) {
            z2 = true;
        }
        this.f29952c = z2;
        this.f29953d = z2 ? i4 : i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29952c;
    }

    @Override // wf.x
    public final int nextInt() {
        int i4 = this.f29953d;
        if (i4 != this.f29951b) {
            this.f29953d = this.f29950a + i4;
            return i4;
        }
        if (!this.f29952c) {
            throw new NoSuchElementException();
        }
        this.f29952c = false;
        return i4;
    }
}
