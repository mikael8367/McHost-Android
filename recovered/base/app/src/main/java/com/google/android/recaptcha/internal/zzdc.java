package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import java.util.UUID;
import kg.e;
import sg.i;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzdc implements RecaptchaClient, RecaptchaTasksClient {
    private static final i zza = new i("^[a-zA-Z0-9/_]{0,100}$");
    private final zzcn zzb;
    private final String zzc;
    private final zzek zzd;
    private final zzbi zze;

    public zzdc(zzcn zzcnVar, String str, zzbi zzbiVar, zzek zzekVar) {
        this.zzb = zzcnVar;
        this.zzc = str;
        this.zze = zzbiVar;
        this.zzd = zzekVar;
    }

    public static final /* synthetic */ void zze(zzdc zzdcVar, long j, RecaptchaAction recaptchaAction) throws zzbd {
        zzbd zzbdVar = !zza.e(recaptchaAction.getAction()) ? new zzbd(zzbb.zzg, zzba.zzh, null) : null;
        if (j < 5000) {
            zzbdVar = new zzbd(zzbb.zzb, zzba.zzI, null);
        }
        if (zzbdVar != null) {
            throw zzbdVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzf(RecaptchaAction recaptchaAction, long j, c cVar) {
        zzcy zzcyVar;
        zzbd zzbdVar;
        if (cVar instanceof zzcy) {
            zzcyVar = (zzcy) cVar;
            int i4 = zzcyVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzcyVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzcyVar = new zzcy(this, cVar);
            }
        } else {
            zzcyVar = new zzcy(this, cVar);
        }
        Object objZzg = zzcyVar.zza;
        Object obj = bg.a.f2840a;
        int i10 = zzcyVar.zzc;
        if (i10 == 0) {
            n5.y(objZzg);
            try {
                String string = UUID.randomUUID().toString();
                try {
                    e zzczVar = new zzcz(this, j, recaptchaAction, string, null);
                    zzcyVar.zzc = 1;
                    objZzg = zzg(string, zzczVar, zzcyVar);
                    if (objZzg == obj) {
                        return obj;
                    }
                } catch (zzbd e10) {
                    e = e10;
                    zzbdVar = e;
                    return n5.i(zzbdVar.zzc());
                }
            } catch (zzbd e11) {
                e = e11;
                zzbdVar = e;
                return n5.i(zzbdVar.zzc());
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                n5.y(objZzg);
            } catch (zzbd e12) {
                zzbdVar = e12;
                return n5.i(zzbdVar.zzc());
            }
        }
        return ((vf.i) objZzg).f34448a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object zzg(String str, e eVar, c cVar) throws zzbd {
        zzdb zzdbVar;
        if (cVar instanceof zzdb) {
            zzdbVar = (zzdb) cVar;
            int i4 = zzdbVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzdbVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzdbVar = new zzdb(this, cVar);
            }
        } else {
            zzdbVar = new zzdb(this, cVar);
        }
        Object objInvoke = zzdbVar.zza;
        Object obj = bg.a.f2840a;
        int i10 = zzdbVar.zzc;
        try {
            if (i10 == 0) {
                n5.y(objInvoke);
                zzek zzekVarZza = this.zzd.zza();
                zzekVarZza.zzc(str);
                zzen zzenVarZzf = zzekVarZza.zzf(9);
                zzdbVar.zzd = zzenVarZzf;
                zzdbVar.zzc = 1;
                objInvoke = eVar.invoke(zzekVarZza, zzdbVar);
                str = zzenVarZzf;
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzen zzenVar = zzdbVar.zzd;
                n5.y(objInvoke);
                str = zzenVar;
            }
            str.zza();
            return objInvoke;
        } catch (zzbd e10) {
            str.zzb(e10);
            throw e10;
        } catch (Exception e11) {
            zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzX, e11.getMessage());
            str.zzb(zzbdVar);
            throw zzbdVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-0E7RQCE */
    public final Object mo51execute0E7RQCE(RecaptchaAction recaptchaAction, long j, c cVar) {
        zzcw zzcwVar;
        if (cVar instanceof zzcw) {
            zzcwVar = (zzcw) cVar;
            int i4 = zzcwVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzcwVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzcwVar = new zzcw(this, cVar);
            }
        } else {
            zzcwVar = new zzcw(this, cVar);
        }
        Object obj = zzcwVar.zza;
        Object obj2 = bg.a.f2840a;
        int i10 = zzcwVar.zzc;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return ((vf.i) obj).f34448a;
        }
        n5.y(obj);
        zzcwVar.zzc = 1;
        Object objZzf = zzf(recaptchaAction, j, zzcwVar);
        return objZzf == obj2 ? obj2 : objZzf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-gIAlu-s */
    public final Object mo52executegIAlus(RecaptchaAction recaptchaAction, c cVar) {
        zzcx zzcxVar;
        if (cVar instanceof zzcx) {
            zzcxVar = (zzcx) cVar;
            int i4 = zzcxVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzcxVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzcxVar = new zzcx(this, cVar);
            }
        } else {
            zzcxVar = new zzcx(this, cVar);
        }
        Object obj = zzcxVar.zza;
        Object obj2 = bg.a.f2840a;
        int i10 = zzcxVar.zzc;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return ((vf.i) obj).f34448a;
        }
        n5.y(obj);
        zzcxVar.zzc = 1;
        Object objMo51execute0E7RQCE = mo51execute0E7RQCE(recaptchaAction, 10000L, zzcxVar);
        return objMo51execute0E7RQCE == obj2 ? obj2 : objMo51execute0E7RQCE;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction) {
        return zzas.zza(e0.g(this.zze.zzb(), null, new zzda(this, recaptchaAction, 10000L, null), 3));
    }

    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction, long j) {
        return zzas.zza(e0.g(this.zze.zzb(), null, new zzda(this, recaptchaAction, j, null), 3));
    }
}
