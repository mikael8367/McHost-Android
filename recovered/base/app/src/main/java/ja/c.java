package ja;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24909b;

    public /* synthetic */ c(int i4, String str) {
        this.f24908a = i4;
        this.f24909b = str;
    }

    public c(String str) {
        this.f24909b = str;
        this.f24908a = 0;
    }

    public c(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f24909b = null;
        this.f24908a = 1;
    }
}
