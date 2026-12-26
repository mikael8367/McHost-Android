package tc;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import vc.h;
import wc.n;
import wc.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final oc.a f32886g = oc.a.d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f32887h = TimeUnit.SECONDS.toMicros(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ScheduledFuture f32892e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f32893f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f32888a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f32889b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32890c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f32891d = Os.sysconf(OsConstants._SC_CLK_TCK);

    public final synchronized void a(long j, h hVar) {
        this.f32893f = j;
        try {
            this.f32892e = this.f32889b.scheduleAtFixedRate(new a(this, hVar, 0), 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            f32886g.f("Unable to start collecting Cpu Metrics: " + e10.getMessage());
        }
    }

    public final o b(h hVar) {
        long j = this.f32891d;
        oc.a aVar = f32886g;
        if (hVar == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f32890c));
            try {
                long jB = hVar.b() + hVar.f34281a;
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                long j10 = Long.parseLong(strArrSplit[13]);
                long j11 = Long.parseLong(strArrSplit[15]);
                long j12 = Long.parseLong(strArrSplit[14]);
                long j13 = Long.parseLong(strArrSplit[16]);
                n nVarK = o.k();
                nVarK.h(jB);
                double d10 = (j12 + j13) / j;
                long j14 = f32887h;
                nVarK.i(Math.round(d10 * j14));
                nVarK.j(Math.round(((j10 + j11) / j) * j14));
                o oVar = (o) nVarK.build();
                bufferedReader.close();
                return oVar;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            aVar.f("Unable to read 'proc/[pid]/stat' file: " + e10.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e11) {
            e = e11;
            aVar.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e12) {
            e = e12;
            aVar.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e13) {
            e = e13;
            aVar.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }
}
