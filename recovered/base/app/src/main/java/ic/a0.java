package ic;

import android.content.Context;
import com.google.android.gms.internal.ads.vf0;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f23739h = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f23740i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf0 f23742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ze.f f23743c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f23745e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f23747g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q.e f23744d = new q.e(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23746f = false;

    public a0(vf0 vf0Var, y yVar, ze.f fVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f23742b = vf0Var;
        this.f23747g = yVar;
        this.f23743c = fVar;
        this.f23741a = context;
        this.f23745e = scheduledThreadPoolExecutor;
    }

    public final synchronized void a(boolean z2) {
        this.f23746f = z2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0153 */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8 A[Catch: IOException -> 0x008a, TryCatch #1 {IOException -> 0x008a, blocks: (B:15:0x002d, B:32:0x00d8, B:34:0x00e0, B:20:0x003f, B:22:0x0047, B:24:0x0077, B:27:0x008d, B:29:0x0095, B:31:0x00c5), top: B:84:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0 A[Catch: IOException -> 0x008a, TRY_LEAVE, TryCatch #1 {IOException -> 0x008a, blocks: (B:15:0x002d, B:32:0x00d8, B:34:0x00e0, B:20:0x003f, B:22:0x0047, B:24:0x0077, B:27:0x008d, B:29:0x0095, B:31:0x00c5), top: B:84:0x002d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00e0, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.a0.b():boolean");
    }

    public final void c(long j) {
        this.f23745e.schedule(new c0(this, this.f23741a, this.f23742b, Math.min(Math.max(30L, 2 * j), f23739h)), j, TimeUnit.SECONDS);
        a(true);
    }
}
