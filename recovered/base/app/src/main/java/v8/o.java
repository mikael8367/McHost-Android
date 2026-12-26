package v8;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f34225c;

    public o(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f34225c = bArr;
    }

    @Override // v8.n
    public final byte[] z1() {
        return this.f34225c;
    }
}
