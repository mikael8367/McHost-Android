package gi;

import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f22903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f22904b = 0;

    static {
        FileTime.from(Instant.EPOCH);
        f22903a = TimeUnit.SECONDS.toNanos(1L) / 100;
        TimeUnit.MILLISECONDS.toNanos(1L);
    }
}
