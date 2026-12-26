package com.mcdroid.remote;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import bf.a2;
import bf.c2;
import bf.f2;
import bf.j1;
import bf.q0;
import cf.n5;
import com.fatfrog.mchost.R;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.mcdroid.MainActivity;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.AndroidEntryPoint;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;
import ic.u;
import java.util.UUID;
import kotlin.jvm.internal.m;
import qf.c;
import sg.k;
import t2.n;
import t2.t;
import u2.b;
import ue.d;
import ug.e0;
import vf.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@AndroidEntryPoint
public final class RemoteMessagingService extends FirebaseMessagingService implements GeneratedComponentManagerHolder {
    public volatile ServiceComponentManager D;
    public final Object E = new Object();
    public boolean F = false;
    public c2 G;

    /* JADX WARN: Code duplicated, block: B:62:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c(u uVar) {
        Object objI;
        Object objI2;
        try {
            if (m.a(uVar.e().get(HandleInvocationsFromAdViewer.KEY_AD_TYPE), "SERVER_ONLINE")) {
                String str = (String) uVar.e().get("serverId");
                if (str == null) {
                    return;
                }
                try {
                    objI2 = UUID.fromString(str);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                if (objI2 instanceof h) {
                    return;
                }
                c2 c2Var = this.G;
                if (c2Var == null) {
                    m.l("host");
                    throw null;
                }
                c2Var.f2367b.getClass();
                if (q0.d() == null) {
                    return;
                }
                String str2 = (String) uVar.e().get(MediationMetaData.KEY_NAME);
                if (str2 == null) {
                    str2 = "";
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strConcat = "last:".concat(str);
                boolean z2 = getApplicationContext().getSharedPreferences("friend_notices", 0).getBoolean("enabled", true);
                long j = getApplicationContext().getSharedPreferences("friend_notices", 0).getLong(strConcat, 0L);
                if (!z2) {
                    return;
                }
                if (j != 0 && jCurrentTimeMillis - j < 1800000) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33 && b.a(this, "android.permission.POST_NOTIFICATIONS") != 0) {
                    return;
                }
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                NotificationChannel notificationChannel = new NotificationChannel("friend_servers", c.f(R.string.hr_channel, "Friends' servers"), 3);
                notificationChannel.setDescription(c.f(R.string.hr_channel_info, "When a server you were invited to is switched on"));
                notificationManager.createNotificationChannel(notificationChannel);
                Intent intentAddFlags = new Intent(this, (Class<?>) MainActivity.class).putExtra("friendServer", str).addFlags(603979776);
                m.e(intentAddFlags, "addFlags(...)");
                PendingIntent activity = PendingIntent.getActivity(this, str.hashCode(), intentAddFlags, 201326592);
                String strT0 = k.T0(60, str2);
                if (k.s0(strT0)) {
                    strT0 = "McHost";
                }
                t tVar = new t(this);
                String strConcat2 = "friend:".concat(str);
                n nVar = new n(this, "friend_servers");
                nVar.f32790s.icon = R.drawable.ic_stat_mchost;
                nVar.f32786o = -8995290;
                nVar.f32777e = n.b(c.b(new Object[]{strT0}, R.string.hr_notice_title, "%1$s is on"));
                nVar.f32778f = n.b(c.f(R.string.hr_notice_text, "The server is running. Tap to see the address and who is playing."));
                nVar.f32779g = activity;
                nVar.c(16, true);
                nVar.c(8, true);
                tVar.a(strConcat2, 708, nVar.a());
                getApplicationContext().getSharedPreferences("friend_notices", 0).edit().putLong(strConcat, jCurrentTimeMillis).apply();
            } else {
                String str3 = (String) uVar.e().get("commandId");
                if (str3 == null) {
                    return;
                }
                try {
                    objI = UUID.fromString(str3);
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                if (objI instanceof h) {
                    return;
                }
                c2 c2Var2 = this.G;
                if (c2Var2 == null) {
                    m.l("host");
                    throw null;
                }
                c2Var2.f2367b.getClass();
                if (q0.d() == null) {
                    return;
                }
                Bundle bundle = uVar.f23809a;
                String string = bundle.getString("google.delivered_priority");
                if (string != null) {
                    if ("high".equals(string)) {
                        try {
                            startForegroundService(new Intent(this, (Class<?>) ServerService.class).setAction("REMOTE_WAKE"));
                            return;
                        } catch (IllegalStateException | SecurityException unused) {
                        }
                    } else {
                        "normal".equals(string);
                    }
                } else if (!UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(bundle.getString("google.priority_reduced"))) {
                    string = bundle.getString("google.priority");
                    if ("high".equals(string)) {
                        startForegroundService(new Intent(this, (Class<?>) ServerService.class).setAction("REMOTE_WAKE"));
                        return;
                    }
                    "normal".equals(string);
                }
                c2 c2Var3 = this.G;
                if (c2Var3 == null) {
                    m.l("host");
                    throw null;
                }
                e0.D(c2Var3.f2372g, null, null, new j1(c2Var3, str3, (ag.c) null), 3);
                NotificationManager notificationManager2 = (NotificationManager) getSystemService(NotificationManager.class);
                notificationManager2.createNotificationChannel(new NotificationChannel("remote_requests", "Remote server requests", 3));
                Intent intentAddFlags2 = new Intent(this, (Class<?>) MainActivity.class).putExtra("remoteWake", true).addFlags(536870912);
                m.e(intentAddFlags2, "addFlags(...)");
                PendingIntent activity2 = PendingIntent.getActivity(this, 707, intentAddFlags2, 201326592);
                n nVar2 = new n(this, "remote_requests");
                nVar2.f32790s.icon = R.drawable.ic_stat_mchost;
                nVar2.f32786o = -8995290;
                nVar2.f32777e = n.b("Remote server request");
                nVar2.f32778f = n.b("Open McHost to check the request. Requests expire after two minutes.");
                nVar2.f32779g = activity2;
                nVar2.c(16, true);
                notificationManager2.notify(707, nVar2.a());
            }
        } catch (SecurityException unused2) {
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void d(String token) {
        m.f(token, "token");
        c2 c2Var = this.G;
        if (c2Var == null) {
            m.l("host");
            throw null;
        }
        c2Var.f2379o = 0L;
        c2Var.l();
        c2Var.p(true);
        e0.D(c2Var.f2372g, null, null, new a2(c2Var, null), 3);
    }

    @Override // dagger.hilt.internal.GeneratedComponentManagerHolder
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ServiceComponentManager componentManager() {
        if (this.D == null) {
            synchronized (this.E) {
                try {
                    if (this.D == null) {
                        this.D = new ServiceComponentManager(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.D;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.F) {
            this.F = true;
            f2 f2Var = (f2) generatedComponent();
            ((RemoteMessagingService) UnsafeCasts.unsafeCast(this)).G = (c2) ((d) f2Var).f33437a.f33463t.get();
        }
        super.onCreate();
    }
}
