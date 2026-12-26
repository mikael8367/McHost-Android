package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.Address;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RealConnectionPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskQueue f29169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RealConnectionPool$cleanupTask$1 f29170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f29171d;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(TaskRunner taskRunner) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        m.f(taskRunner, "taskRunner");
        m.f(timeUnit, "timeUnit");
        this.f29168a = timeUnit.toNanos(5L);
        this.f29169b = taskRunner.e();
        final String strN = c.n(new StringBuilder(), Util.f29074h, " ConnectionPool");
        this.f29170c = new Task(strN) { // from class: okhttp3.internal.connection.RealConnectionPool$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                RealConnectionPool realConnectionPool = this.f29172e;
                long jNanoTime = System.nanoTime();
                int i4 = 0;
                long j = Long.MIN_VALUE;
                RealConnection realConnection = null;
                int i10 = 0;
                for (RealConnection connection : realConnectionPool.f29171d) {
                    m.e(connection, "connection");
                    synchronized (connection) {
                        if (realConnectionPool.b(connection, jNanoTime) > 0) {
                            i10++;
                        } else {
                            i4++;
                            long j10 = jNanoTime - connection.f29161q;
                            if (j10 > j) {
                                realConnection = connection;
                                j = j10;
                            }
                        }
                    }
                }
                long j11 = realConnectionPool.f29168a;
                if (j < j11 && i4 <= 5) {
                    if (i4 > 0) {
                        return j11 - j;
                    }
                    if (i10 > 0) {
                        return j11;
                    }
                    return -1L;
                }
                m.c(realConnection);
                synchronized (realConnection) {
                    if (!realConnection.f29160p.isEmpty()) {
                        return 0L;
                    }
                    if (realConnection.f29161q + j != jNanoTime) {
                        return 0L;
                    }
                    realConnection.j = true;
                    realConnectionPool.f29171d.remove(realConnection);
                    Socket socket = realConnection.f29149d;
                    m.c(socket);
                    Util.d(socket);
                    if (realConnectionPool.f29171d.isEmpty()) {
                        realConnectionPool.f29169b.a();
                    }
                    return 0L;
                }
            }
        };
        this.f29171d = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0031 A[SYNTHETIC] */
    public final boolean a(Address address, RealCall realCall, ArrayList arrayList, boolean z2) {
        Iterator it = this.f29171d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            RealConnection connection = (RealConnection) it.next();
            m.e(connection, "connection");
            synchronized (connection) {
                if (z2) {
                    try {
                        if (!(connection.f29152g != null)) {
                            continue;
                        } else if (connection.h(address, arrayList)) {
                            realCall.c(connection);
                            return true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else if (connection.h(address, arrayList)) {
                    realCall.c(connection);
                    return true;
                }
            }
        }
    }

    public final int b(RealConnection realConnection, long j) {
        byte[] bArr = Util.f29067a;
        ArrayList arrayList = realConnection.f29160p;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i4);
            if (reference.get() != null) {
                i4++;
            } else {
                String str = "A connection to " + realConnection.f29147b.f29058a.f28854h + " was leaked. Did you forget to close a response body?";
                Platform.f29412a.getClass();
                Platform.f29413b.j(((RealCall.CallReference) reference).f29145a, str);
                arrayList.remove(i4);
                realConnection.j = true;
                if (arrayList.isEmpty()) {
                    realConnection.f29161q = j - this.f29168a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
