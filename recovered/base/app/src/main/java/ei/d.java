package ei;

import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.util.function.IntUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final OpenOption[] f21235i = fi.a.f21783a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Charset f21236f = Charset.defaultCharset();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Charset f21237g = Charset.defaultCharset();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OpenOption[] f21238h = f21235i;

    public d() {
        new IntUnaryOperator() { // from class: ei.c
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i4) {
                this.f21234a.getClass();
                if (i4 <= Integer.MAX_VALUE) {
                    return i4;
                }
                throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i4), Integer.MAX_VALUE));
            }
        };
    }
}
