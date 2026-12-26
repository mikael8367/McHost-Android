package u5;

import a6.j;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import b6.l;
import b6.s;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.ArrayList;
import m.u;
import r5.v;
import s5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements s5.a {
    public static final String G = v.g("SystemAlarmDispatcher");
    public final ArrayList C;
    public Intent D;
    public SystemAlarmService E;
    public final s1.v F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c6.a f33254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f33255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s5.c f33256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f33257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f33258f;

    public h(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f33253a = applicationContext;
        j7 j7Var = new j7(new oj.a(7, (byte) 0));
        p pVarD = p.d(systemAlarmService);
        r5.b bVar = pVarD.f32025b;
        this.f33257e = pVarD;
        this.f33258f = new b(applicationContext, bVar.f31410d, j7Var);
        this.f33255c = new s(bVar.f31413g);
        s5.c cVar = pVarD.f32029f;
        this.f33256d = cVar;
        c6.a aVar = pVarD.f32027d;
        this.f33254b = aVar;
        this.F = new s1.v(cVar, aVar);
        cVar.a(this);
        this.C = new ArrayList();
        this.D = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(Intent intent, int i4) {
        v vVarE = v.e();
        String str = G;
        vVarE.a(str, "Adding command " + intent + " (" + i4 + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            v.e().h(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.C) {
                try {
                    ArrayList arrayList = this.C;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i4);
        synchronized (this.C) {
            try {
                boolean zIsEmpty = this.C.isEmpty();
                this.C.add(intent);
                if (zIsEmpty) {
                    c();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void c() {
        b();
        PowerManager.WakeLock wakeLockA = l.a(this.f33253a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.f33257e.f32027d.a(new g(this, 0));
        } finally {
            wakeLockA.release();
        }
    }

    @Override // s5.a
    public final void d(j jVar, boolean z2) {
        c6.b bVar = ((c6.c) this.f33254b).f2974d;
        String str = b.f33232f;
        Intent intent = new Intent(this.f33253a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z2);
        b.c(intent, jVar);
        bVar.execute(new u(this, 0, 2, intent));
    }
}
