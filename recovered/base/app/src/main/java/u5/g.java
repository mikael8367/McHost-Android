package u5;

import android.content.Intent;
import android.os.PowerManager;
import androidx.room.a1;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import b6.l;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f33252b;

    public /* synthetic */ g(h hVar, int i4) {
        this.f33251a = i4;
        this.f33252b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:6:0x001a, B:8:0x001e, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:70:0x001a, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:6:0x001a, B:8:0x001e, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:70:0x001a, inners: #4, #5 }] */
    @Override // java.lang.Runnable
    public final void run() {
        c6.b bVar;
        g gVar;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.f33251a) {
            case 0:
                synchronized (this.f33252b.C) {
                    h hVar = this.f33252b;
                    hVar.D = (Intent) hVar.C.get(0);
                    break;
                }
                Intent intent = this.f33252b.D;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.f33252b.D.getIntExtra("KEY_START_ID", 0);
                    v vVarE = v.e();
                    String str = h.G;
                    vVarE.a(str, "Processing command " + this.f33252b.D + ", " + intExtra);
                    PowerManager.WakeLock wakeLockA = l.a(this.f33252b.f33253a, action + " (" + intExtra + ")");
                    try {
                        v.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.acquire();
                        h hVar2 = this.f33252b;
                        hVar2.f33258f.a(hVar2.D, intExtra, hVar2);
                        v.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        h hVar3 = this.f33252b;
                        bVar = ((c6.c) hVar3.f33254b).f2974d;
                        gVar = new g(hVar3, 1);
                    } catch (Throwable th2) {
                        try {
                            v vVarE2 = v.e();
                            String str2 = h.G;
                            vVarE2.d(str2, "Unexpected error in onHandleIntent", th2);
                            v.e().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            h hVar4 = this.f33252b;
                            bVar = ((c6.c) hVar4.f33254b).f2974d;
                            gVar = new g(hVar4, 1);
                        } catch (Throwable th3) {
                            v.e().a(h.G, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            h hVar5 = this.f33252b;
                            ((c6.c) hVar5.f33254b).f2974d.execute(new g(hVar5, 1));
                            throw th3;
                        }
                    }
                    bVar.execute(gVar);
                    return;
                }
                return;
            default:
                h hVar6 = this.f33252b;
                v vVarE3 = v.e();
                String str3 = h.G;
                vVarE3.a(str3, "Checking if commands are complete.");
                h.b();
                synchronized (hVar6.C) {
                    try {
                        if (hVar6.D != null) {
                            v.e().a(str3, "Removing command " + hVar6.D);
                            if (!((Intent) hVar6.C.remove(0)).equals(hVar6.D)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            hVar6.D = null;
                        }
                        a1 a1Var = ((c6.c) hVar6.f33254b).f2971a;
                        b bVar2 = hVar6.f33258f;
                        synchronized (bVar2.f33235c) {
                            zIsEmpty = bVar2.f33234b.isEmpty();
                            break;
                        }
                        if (zIsEmpty && hVar6.C.isEmpty()) {
                            synchronized (a1Var.f1564e) {
                                zIsEmpty2 = a1Var.f1561b.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                v.e().a(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = hVar6.E;
                                if (systemAlarmService != null) {
                                    systemAlarmService.a();
                                }
                            } else if (!hVar6.C.isEmpty()) {
                                hVar6.c();
                            }
                        } else if (!hVar6.C.isEmpty()) {
                            hVar6.c();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
        }
    }
}
