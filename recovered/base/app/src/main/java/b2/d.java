package b2;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements CharacterIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f1855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1857c = 0;

    public d(CharSequence charSequence, int i4) {
        this.f1855a = charSequence;
        this.f1856b = i4;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i4 = this.f1857c;
        if (i4 == this.f1856b) {
            return (char) 65535;
        }
        return this.f1855a.charAt(i4);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f1857c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f1856b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f1857c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i4 = this.f1856b;
        if (i4 == 0) {
            this.f1857c = i4;
            return (char) 65535;
        }
        int i10 = i4 - 1;
        this.f1857c = i10;
        return this.f1855a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i4 = this.f1857c + 1;
        this.f1857c = i4;
        int i10 = this.f1856b;
        if (i4 < i10) {
            return this.f1855a.charAt(i4);
        }
        this.f1857c = i10;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i4 = this.f1857c;
        if (i4 <= 0) {
            return (char) 65535;
        }
        int i10 = i4 - 1;
        this.f1857c = i10;
        return this.f1855a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i4) {
        if (i4 > this.f1856b || i4 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f1857c = i4;
        return current();
    }
}
