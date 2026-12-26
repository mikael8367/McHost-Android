package hi;

import com.google.android.gms.internal.measurement.xe;
import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class c extends xe {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23475b;

    public c(InputStream inputStream) {
        super(inputStream, 1);
    }

    @Override // com.google.android.gms.internal.measurement.xe
    public final synchronized void k(int i4) {
        if (i4 != -1) {
            this.f23475b += (long) i4;
        }
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        long jSkip;
        jSkip = ((FilterInputStream) this).in.skip(j);
        this.f23475b += jSkip;
        return jSkip;
    }
}
