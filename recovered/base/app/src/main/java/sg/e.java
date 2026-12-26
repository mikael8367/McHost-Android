package sg;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f32186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32190e;

    public e(CharSequence string) {
        kotlin.jvm.internal.m.f(string, "string");
        this.f32186a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        int i10;
        int i11 = this.f32187b;
        if (i11 != 0) {
            return i11 == 1;
        }
        if (this.f32190e < 0) {
            this.f32187b = 2;
            return false;
        }
        CharSequence charSequence = this.f32186a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i12 = this.f32188c; i12 < length2; i12++) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i4 = (cCharAt == '\r' && (i10 = i12 + 1) < charSequence.length() && charSequence.charAt(i10) == '\n') ? 2 : 1;
                length = i12;
                this.f32187b = 1;
                this.f32190e = i4;
                this.f32189d = length;
                return true;
            }
        }
        i4 = -1;
        this.f32187b = 1;
        this.f32190e = i4;
        this.f32189d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f32187b = 0;
        int i4 = this.f32189d;
        int i10 = this.f32188c;
        this.f32188c = this.f32190e + i4;
        return this.f32186a.subSequence(i10, i4).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
