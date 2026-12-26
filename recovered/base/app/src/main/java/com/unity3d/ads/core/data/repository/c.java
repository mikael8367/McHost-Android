package com.unity3d.ads.core.data.repository;

import a6.i;
import a6.r;
import a6.s;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.util.Log;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase_Impl;
import cf.th;
import com.google.android.gms.internal.ads.oa0;
import h5.f;
import ic.d0;
import ic.v;
import java.io.FileOutputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.m;
import r5.e0;
import r5.t;
import s5.a0;
import s5.b0;
import s5.u;
import s5.w;
import s5.x;
import zc.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18828c;

    public /* synthetic */ c(int i4, Object obj, Object obj2) {
        this.f18826a = i4;
        this.f18827b = obj;
        this.f18828c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        int i4;
        ComponentName componentNameStartService;
        switch (this.f18826a) {
            case 0:
                return AndroidDiagnosticEventRepository.flush$lambda$7((AndroidDiagnosticEventRepository) this.f18827b, (List) this.f18828c);
            case 1:
                Context context = (Context) this.f18827b;
                Intent intent = (Intent) this.f18828c;
                v vVarB = v.b();
                vVarB.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) vVarB.f23816e).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (vVarB) {
                    try {
                        str = (String) vVarB.f23813b;
                        if (str == null) {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str2 = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            } else {
                                if (str2.startsWith(".")) {
                                    vVarB.f23813b = context.getPackageName() + serviceInfo.name;
                                } else {
                                    vVarB.f23813b = serviceInfo.name;
                                }
                                str = (String) vVarB.f23813b;
                            }
                            str = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (vVarB.d(context)) {
                        componentNameStartService = d0.c(context, intent2);
                    } else {
                        componentNameStartService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i4 = 404;
                    } else {
                        i4 = -1;
                    }
                } catch (IllegalStateException e10) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e10);
                    i4 = 402;
                } catch (SecurityException e11) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e11);
                    i4 = 401;
                }
                return Integer.valueOf(i4);
            case 2:
                x xVar = (x) this.f18827b;
                a0 a0Var = (a0) this.f18828c;
                String str3 = a0Var.f31963c;
                s sVar = a0Var.j;
                e0 e0Var = e0.f31434a;
                boolean z2 = true;
                boolean z8 = false;
                if (xVar instanceof s5.v) {
                    t tVar = ((s5.v) xVar).f32047a;
                    a6.v vVar = (a6.v) sVar;
                    e0 e0VarI = vVar.i(str3);
                    v vVar2 = (v) a0Var.f31969i.workProgressDao();
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) vVar2.f23813b;
                    workDatabase_Impl.assertNotSuspendingTransaction();
                    i iVar = (i) vVar2.f23815d;
                    f fVarA = iVar.a();
                    fVarA.o(1, str3);
                    try {
                        workDatabase_Impl.beginTransaction();
                        try {
                            fVarA.q();
                            workDatabase_Impl.setTransactionSuccessful();
                            workDatabase_Impl.endTransaction();
                            iVar.c(fVarA);
                            if (e0VarI == null) {
                                z2 = false;
                            } else if (e0VarI == e0.f31435b) {
                                r rVar = a0Var.f31961a;
                                String str4 = a0Var.f31972m;
                                if (tVar instanceof r5.s) {
                                    String str5 = b0.f31984a;
                                    r5.v.e().f(str5, "Worker result SUCCESS for " + str4);
                                    if (rVar.c()) {
                                        a0Var.c();
                                    } else {
                                        vVar.p(e0.f31436c, str3);
                                        r5.i iVar2 = ((r5.s) tVar).f31480a;
                                        m.e(iVar2, "success.outputData");
                                        vVar.o(str3, iVar2);
                                        a0Var.f31967g.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        oa0 oa0Var = (oa0) a0Var.f31970k;
                                        ArrayList arrayListP = oa0Var.p(str3);
                                        int size = arrayListP.size();
                                        int i10 = 0;
                                        while (i10 < size) {
                                            Object obj = arrayListP.get(i10);
                                            i10++;
                                            String str6 = (String) obj;
                                            if (vVar.i(str6) == e0.f31438e) {
                                                v0 v0VarQ = v0.Q(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                                                v0VarQ.o(1, str6);
                                                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) oa0Var.f11258b;
                                                workDatabase_Impl2.assertNotSuspendingTransaction();
                                                Cursor cursorK = th.K(workDatabase_Impl2, v0VarQ, false);
                                                try {
                                                    boolean z10 = cursorK.moveToFirst() && cursorK.getInt(0) != 0;
                                                    cursorK.close();
                                                    v0VarQ.X();
                                                    if (z10) {
                                                        r5.v.e().f(b0.f31984a, "Setting status to enqueued for ".concat(str6));
                                                        vVar.p(e0Var, str6);
                                                        vVar.n(jCurrentTimeMillis, str6);
                                                    }
                                                } catch (Throwable th3) {
                                                    cursorK.close();
                                                    v0VarQ.X();
                                                    throw th3;
                                                }
                                            }
                                        }
                                    }
                                } else if (tVar instanceof r5.r) {
                                    String str7 = b0.f31984a;
                                    r5.v.e().f(str7, "Worker result RETRY for " + str4);
                                    a0Var.b(-256);
                                } else {
                                    String str8 = b0.f31984a;
                                    r5.v.e().f(str8, "Worker result FAILURE for " + str4);
                                    if (rVar.c()) {
                                        a0Var.c();
                                    } else {
                                        a0Var.d(tVar);
                                    }
                                }
                                z2 = false;
                            } else if (e0VarI.a()) {
                                z2 = false;
                            } else {
                                a0Var.b(-512);
                            }
                            z8 = z2;
                        } catch (Throwable th4) {
                            workDatabase_Impl.endTransaction();
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        iVar.c(fVarA);
                        throw th5;
                    }
                } else if (xVar instanceof u) {
                    a0Var.d(((u) xVar).f32046a);
                } else {
                    if (!(xVar instanceof w)) {
                        throw new bb.m(false);
                    }
                    int i11 = ((w) xVar).f32048a;
                    a6.v vVar3 = (a6.v) sVar;
                    e0 e0VarI2 = vVar3.i(str3);
                    if (e0VarI2 == null || e0VarI2.a()) {
                        String str9 = b0.f31984a;
                        r5.v.e().a(str9, "Status for " + str3 + " is " + e0VarI2 + " ; not doing any work");
                        z2 = false;
                    } else {
                        String str10 = b0.f31984a;
                        r5.v.e().a(str10, "Status for " + str3 + " is " + e0VarI2 + "; not doing any work and rescheduling for later execution");
                        vVar3.p(e0Var, str3);
                        vVar3.q(i11, str3);
                        vVar3.l(-1L, str3);
                    }
                    z8 = z2;
                }
                return Boolean.valueOf(z8);
            default:
                zc.b bVar = (zc.b) this.f18827b;
                zc.c cVar = (zc.c) this.f18828c;
                k kVar = bVar.f37159b;
                synchronized (kVar) {
                    FileOutputStream fileOutputStreamOpenFileOutput = kVar.f37216a.openFileOutput(kVar.f37217b, 0);
                    try {
                        fileOutputStreamOpenFileOutput.write(cVar.f37162a.toString().getBytes("UTF-8"));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th6) {
                        fileOutputStreamOpenFileOutput.close();
                        throw th6;
                    }
                }
                return null;
        }
    }
}
