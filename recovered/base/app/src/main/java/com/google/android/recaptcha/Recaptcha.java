package com.google.android.recaptcha;

import ag.c;
import android.app.Application;
import bg.a;
import cf.n5;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzcq;
import com.google.android.recaptcha.internal.zzdc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class Recaptcha {
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    public static final Task<RecaptchaTasksClient> fetchTaskClient(Application application, String str) {
        return zzcq.zze(application, str);
    }

    /* JADX INFO: renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m49getClientBWLJW6A$default(Recaptcha recaptcha, Application application, String str, long j, c cVar, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            j = 10000;
        }
        return recaptcha.m50getClientBWLJW6A(application, str, j, cVar);
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str) {
        return zzcq.zzc(application, str, 10000L);
    }

    public final Object fetchClient(Application application, String str, c cVar) {
        return zzcq.zzd(application, str, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: getClient-BWLJW6A, reason: not valid java name */
    public final Object m50getClientBWLJW6A(Application application, String str, long j, c cVar) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        if (cVar instanceof Recaptcha$getClient$1) {
            recaptcha$getClient$1 = (Recaptcha$getClient$1) cVar;
            int i4 = recaptcha$getClient$1.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                recaptcha$getClient$1.zzc = i4 - Integer.MIN_VALUE;
            } else {
                recaptcha$getClient$1 = new Recaptcha$getClient$1(this, cVar);
            }
        } else {
            recaptcha$getClient$1 = new Recaptcha$getClient$1(this, cVar);
        }
        Object objZzb = recaptcha$getClient$1.zza;
        a aVar = a.f2840a;
        int i10 = recaptcha$getClient$1.zzc;
        try {
            if (i10 == 0) {
                n5.y(objZzb);
                recaptcha$getClient$1.zzc = 1;
                objZzb = zzcq.zzb(application, str, j, recaptcha$getClient$1);
                if (objZzb == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objZzb);
            }
            return (zzdc) objZzb;
        } catch (Throwable th2) {
            return n5.i(th2);
        }
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str, long j) {
        return zzcq.zzc(application, str, j);
    }
}
