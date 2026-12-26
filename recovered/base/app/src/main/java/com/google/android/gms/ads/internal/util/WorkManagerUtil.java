package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.os.Parcel;
import androidx.room.a1;
import b6.f;
import c6.c;
import cf.hj;
import cf.sj;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;
import e9.a;
import e9.b;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.m;
import r5.e;
import r5.i;
import r5.w;
import r5.x;
import r5.y;
import s5.p;
import s5.r;
import z7.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class WorkManagerUtil extends uh implements t {
    public WorkManagerUtil() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            a aVarZ1 = b.z1(parcel.readStrongBinder());
            String string = parcel.readString();
            String string2 = parcel.readString();
            vh.f(parcel);
            boolean zZze = zze(aVarZ1, string, string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZze ? 1 : 0);
            return true;
        }
        if (i4 == 2) {
            a aVarZ2 = b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            zzf(aVarZ2);
            parcel2.writeNoException();
            return true;
        }
        if (i4 != 3) {
            return false;
        }
        a aVarZ3 = b.z1(parcel.readStrongBinder());
        x7.a aVar = (x7.a) vh.b(parcel, x7.a.CREATOR);
        vh.f(parcel);
        boolean zZzg = zzg(aVarZ3, aVar);
        parcel2.writeNoException();
        parcel2.writeInt(zZzg ? 1 : 0);
        return true;
    }

    @Override // z7.t
    public final boolean zze(a aVar, String str, String str2) {
        return zzg(aVar, new x7.a(str, str2, ""));
    }

    @Override // z7.t
    public final void zzf(a aVar) {
        Context context = (Context) b.G1(aVar);
        try {
            Context context2 = context.getApplicationContext();
            r5.b bVar = new r5.b(new w());
            m.f(context2, "context");
            synchronized (p.f32023m) {
                try {
                    p pVar = p.f32021k;
                    if (pVar != null && p.f32022l != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                    if (pVar == null) {
                        Context applicationContext = context2.getApplicationContext();
                        if (p.f32022l == null) {
                            p.f32022l = r.h(applicationContext, bVar);
                        }
                        p.f32021k = p.f32022l;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException unused) {
        }
        try {
            m.f(context, "context");
            p pVarD = p.d(context);
            w wVar = pVarD.f32025b.f31418m;
            String strConcat = "CancelWorkByTag_".concat("offline_ping_sender_work");
            a1 a1Var = ((c) pVarD.f32027d).f2971a;
            m.e(a1Var, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
            sj.k(wVar, strConcat, a1Var, new a2.a(pVarD, 6));
            x xVar = (x) new x(OfflinePingSender.class).e(new e(new f(null), 2, false, false, false, false, -1L, -1L, wf.m.S0(new LinkedHashSet())));
            xVar.f31460d.add("offline_ping_sender_work");
            pVarD.a((y) xVar.a());
        } catch (IllegalStateException e10) {
            a8.m.g("Failed to instantiate WorkManager.", e10);
        }
    }

    @Override // z7.t
    public final boolean zzg(a aVar, x7.a aVar2) {
        Context context = (Context) b.G1(aVar);
        try {
            Context context2 = context.getApplicationContext();
            r5.b bVar = new r5.b(new w());
            m.f(context2, "context");
            synchronized (p.f32023m) {
                try {
                    p pVar = p.f32021k;
                    if (pVar != null && p.f32022l != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                    if (pVar == null) {
                        Context applicationContext = context2.getApplicationContext();
                        if (p.f32022l == null) {
                            p.f32022l = r.h(applicationContext, bVar);
                        }
                        p.f32021k = p.f32022l;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException unused) {
        }
        e eVar = new e(new f(null), 2, false, false, false, false, -1L, -1L, wf.m.S0(new LinkedHashSet()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("uri", aVar2.f35340a);
        linkedHashMap.put("gws_query_id", aVar2.f35341b);
        linkedHashMap.put("image_url", aVar2.f35342c);
        i iVar = new i(linkedHashMap);
        hj.u(iVar);
        x xVar = (x) ((x) new x(OfflineNotificationPoster.class).e(eVar)).g(iVar);
        xVar.f31460d.add("offline_notification_work");
        y yVar = (y) xVar.a();
        try {
            m.f(context, "context");
            p.d(context).a(yVar);
            return true;
        } catch (IllegalStateException e10) {
            a8.m.g("Failed to instantiate WorkManager.", e10);
            return false;
        }
    }
}
