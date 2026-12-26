package hi;

import com.google.android.gms.internal.measurement.xe;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends xe {
    public static a I(BufferedInputStream bufferedInputStream) {
        return new a(bufferedInputStream, 1);
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((FilterInputStream) this).in = b.f23474a;
    }
}
