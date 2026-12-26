package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealConnectionPool;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectionPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RealConnectionPool f28907a;

    public ConnectionPool() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        m.f(timeUnit, "timeUnit");
        this.f28907a = new RealConnectionPool(TaskRunner.f29096i);
    }
}
