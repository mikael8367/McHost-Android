package ng;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends d {
    @Override // ng.d
    public final int a(int i4) {
        return ((-i4) >> 31) & (f().nextInt() >>> (32 - i4));
    }

    @Override // ng.d
    public final float b() {
        return f().nextFloat();
    }

    @Override // ng.d
    public final int c() {
        return f().nextInt();
    }

    @Override // ng.d
    public final long d() {
        return f().nextLong();
    }

    public abstract Random f();
}
