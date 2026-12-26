package androidx.work.impl.foreground;

import a0.g;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.y;
import androidx.room.a1;
import c6.c;
import cf.sj;
import java.util.UUID;
import kotlin.jvm.internal.m;
import r5.v;
import r5.w;
import s5.p;
import u8.j;
import z5.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f1794e = v.g("SystemFgService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f1796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NotificationManager f1797d;

    public final void a() {
        this.f1797d = (NotificationManager) getApplicationContext().getSystemService("notification");
        a aVar = new a(getApplicationContext());
        this.f1796c = aVar;
        if (aVar.E != null) {
            v.e().c(a.F, "A callback already exists.");
        } else {
            aVar.E = this;
        }
    }

    @Override // androidx.lifecycle.y, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.y, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f1796c.c();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i10) {
        super.onStartCommand(intent, i4, i10);
        boolean z2 = this.f1795b;
        String str = f1794e;
        if (z2) {
            v.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f1796c.c();
            a();
            this.f1795b = false;
        }
        if (intent == null) {
            return 3;
        }
        a aVar = this.f1796c;
        aVar.getClass();
        String str2 = a.F;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            v.e().f(str2, "Started foreground service " + intent);
            aVar.f36928b.a(new j(11, aVar, intent.getStringExtra("KEY_WORKSPEC_ID"), false));
            aVar.b(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            aVar.b(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            v.e().f(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = aVar.E;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f1795b = true;
            v.e().a(str, "Shutting down.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i10);
            return 3;
        }
        v.e().f(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        p pVar = aVar.f36927a;
        UUID id2 = UUID.fromString(stringExtra);
        pVar.getClass();
        m.f(id2, "id");
        w wVar = pVar.f32025b.f31418m;
        a1 a1Var = ((c) pVar.f32027d).f2971a;
        m.e(a1Var, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        sj.k(wVar, "CancelWorkById", a1Var, new g(3, pVar, id2));
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i4) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f1796c.f(i4, 2048);
    }

    public final void onTimeout(int i4, int i10) {
        this.f1796c.f(i4, i10);
    }
}
