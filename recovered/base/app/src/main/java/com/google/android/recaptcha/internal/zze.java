package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import ug.e0;
import vf.i;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class zze {
    private boolean zza;

    public zzen zza(String str) {
        throw null;
    }

    public zzen zzb() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[PHI: r0
      0x00d5: PHI (r0v15 java.lang.Object) = (r0v14 java.lang.Object), (r0v1 java.lang.Object) binds: [B:45:0x00d2, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object zzc(String str, long j, c cVar) {
        zza zzaVar;
        zzen zzenVarZza;
        Exception exc;
        long j10;
        zzen zzenVar;
        zze zzeVar;
        zze zzeVar2;
        zzbd zzbdVarZza;
        String str2;
        zze zzeVar3;
        String str3;
        long j11;
        Exception e10;
        String str4 = str;
        long j12 = j;
        if (cVar instanceof zza) {
            zzaVar = (zza) cVar;
            int i4 = zzaVar.zze;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzaVar.zze = i4 - Integer.MIN_VALUE;
            } else {
                zzaVar = new zza(this, cVar);
            }
        } else {
            zzaVar = new zza(this, cVar);
        }
        zza zzaVar2 = zzaVar;
        Object objQ = zzaVar2.zzc;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzaVar2.zze;
        if (i10 == 0) {
            n5.y(objQ);
            zzenVarZza = zza(str);
            try {
                zzb zzbVar = new zzb(this, str4, null);
                zzaVar2.zza = this;
                zzaVar2.zzf = str4;
                zzaVar2.zzg = zzenVarZza;
                zzaVar2.zzb = j12;
                zzaVar2.zze = 1;
                objQ = e0.Q(j12, zzbVar, zzaVar2);
                if (objQ != aVar) {
                    zzeVar2 = this;
                }
            } catch (Exception e11) {
                exc = e11;
                j10 = j12;
                zzenVar = zzenVarZza;
                zzeVar = this;
                zzbdVarZza = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVarZza);
                }
                zzaVar2.zza = zzeVar;
                zzaVar2.zzf = str4;
                zzaVar2.zzg = null;
                zzaVar2.zze = 2;
                str2 = str4;
                if (zzeVar.zzi(str2, j10, exc, zzaVar2) != aVar) {
                    zzeVar3 = zzeVar;
                    str3 = str2;
                    zzaVar2.zza = null;
                    zzaVar2.zzf = null;
                    zzaVar2.zze = 3;
                    objQ = zzeVar3.zzd(str3, zzaVar2);
                    if (objQ != aVar) {
                        return objQ;
                    }
                }
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                str3 = zzaVar2.zzf;
                zzeVar3 = (zze) zzaVar2.zza;
                n5.y(objQ);
                zzaVar2.zza = null;
                zzaVar2.zzf = null;
                zzaVar2.zze = 3;
                objQ = zzeVar3.zzd(str3, zzaVar2);
                if (objQ != aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objQ);
            }
            return objQ;
        }
        long j13 = zzaVar2.zzb;
        zzenVar = zzaVar2.zzg;
        String str5 = zzaVar2.zzf;
        zzeVar2 = (zze) zzaVar2.zza;
        try {
            n5.y(objQ);
            zzenVarZza = zzenVar;
            j12 = j13;
            str4 = str5;
        } catch (Exception e12) {
            e10 = e12;
            j11 = j13;
            str4 = str5;
            zzeVar = zzeVar2;
            j10 = j11;
            exc = e10;
            zzbdVarZza = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
            if (zzenVar != null) {
                zzenVar.zzb(zzbdVarZza);
            }
            zzaVar2.zza = zzeVar;
            zzaVar2.zzf = str4;
            zzaVar2.zzg = null;
            zzaVar2.zze = 2;
            str2 = str4;
            if (zzeVar.zzi(str2, j10, exc, zzaVar2) != aVar) {
                zzeVar3 = zzeVar;
                str3 = str2;
                zzaVar2.zza = null;
                zzaVar2.zzf = null;
                zzaVar2.zze = 3;
                objQ = zzeVar3.zzd(str3, zzaVar2);
                if (objQ != aVar) {
                    return objQ;
                }
            }
            return aVar;
        }
        try {
            Object obj = ((i) objQ).f34448a;
            n5.y(obj);
            zzsi zzsiVar = (zzsi) obj;
            if (zzenVarZza == null) {
                return zzsiVar;
            }
            zzenVarZza.zza();
            return zzsiVar;
        } catch (Exception e13) {
            e10 = e13;
            j11 = j12;
            zzenVar = zzenVarZza;
            zzeVar = zzeVar2;
            j10 = j11;
            exc = e10;
            zzbdVarZza = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
            if (zzenVar != null) {
                zzenVar.zzb(zzbdVarZza);
            }
            zzaVar2.zza = zzeVar;
            zzaVar2.zzf = str4;
            zzaVar2.zzg = null;
            zzaVar2.zze = 2;
            str2 = str4;
            if (zzeVar.zzi(str2, j10, exc, zzaVar2) != aVar) {
                zzeVar3 = zzeVar;
                str3 = str2;
                zzaVar2.zza = null;
                zzaVar2.zzf = null;
                zzaVar2.zze = 3;
                objQ = zzeVar3.zzd(str3, zzaVar2);
                if (objQ != aVar) {
                    return objQ;
                }
            }
            return aVar;
        }
    }

    public abstract Object zzd(String str, c cVar);

    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[PHI: r9 r10 r12
      0x0099: PHI (r9v8 com.google.android.recaptcha.internal.zzen) = (r9v5 com.google.android.recaptcha.internal.zzen), (r9v14 com.google.android.recaptcha.internal.zzen) binds: [B:36:0x0097, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r10v6 com.google.android.recaptcha.internal.zze) = (r10v3 com.google.android.recaptcha.internal.zze), (r10v10 com.google.android.recaptcha.internal.zze) binds: [B:36:0x0097, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r12v8 java.lang.Object) = (r12v5 java.lang.Object), (r12v1 java.lang.Object) binds: [B:36:0x0097, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zze(long j, zzsc zzscVar, c cVar) {
        zzc zzcVar;
        Exception e10;
        zze zzeVar;
        zzen zzenVar;
        zzbd zzbdVar;
        zzbd zzbdVar2;
        if (cVar instanceof zzc) {
            zzcVar = (zzc) cVar;
            int i4 = zzcVar.zzd;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzcVar.zzd = i4 - Integer.MIN_VALUE;
            } else {
                zzcVar = new zzc(this, cVar);
            }
        } else {
            zzcVar = new zzc(this, cVar);
        }
        Object objZzj = zzcVar.zzb;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzcVar.zzd;
        r rVar = r.f34459a;
        if (i10 == 0) {
            n5.y(objZzj);
            zzen zzenVarZzb = zzb();
            if (this.zza) {
                zzenVarZzb.zza();
                return rVar;
            }
            try {
                zzd zzdVar = new zzd(this, zzscVar, null);
                zzcVar.zza = this;
                zzcVar.zze = zzenVarZzb;
                zzcVar.zzd = 1;
                Object objQ = e0.Q(j, zzdVar, zzcVar);
                if (objQ != aVar) {
                    objZzj = objQ;
                    zzenVar = zzenVarZzb;
                    zzeVar = this;
                }
            } catch (Exception e11) {
                e10 = e11;
                zzeVar = this;
                zzenVar = zzenVarZzb;
                zzeVar.zza = false;
                zzcVar.zza = zzeVar;
                zzcVar.zze = zzenVar;
                zzcVar.zzd = 2;
                objZzj = zzeVar.zzj(e10, zzcVar);
                if (objZzj != aVar) {
                    zzbdVar = (zzbd) objZzj;
                    if (zzenVar != null) {
                        zzenVar.zzb(zzbdVar);
                    }
                    zzcVar.zza = zzbdVar;
                    zzcVar.zze = null;
                    zzcVar.zzd = 3;
                    if (zzeVar.zzg(zzbdVar, zzcVar) != aVar) {
                        zzbdVar2 = zzbdVar;
                        return n5.i(zzbdVar2);
                    }
                }
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                zzenVar = zzcVar.zze;
                zzeVar = (zze) zzcVar.zza;
                n5.y(objZzj);
                zzbdVar = (zzbd) objZzj;
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVar);
                }
                zzcVar.zza = zzbdVar;
                zzcVar.zze = null;
                zzcVar.zzd = 3;
                if (zzeVar.zzg(zzbdVar, zzcVar) != aVar) {
                    zzbdVar2 = zzbdVar;
                }
                return aVar;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbdVar2 = (zzbd) zzcVar.zza;
            n5.y(objZzj);
            return n5.i(zzbdVar2);
        }
        zzenVar = zzcVar.zze;
        zzeVar = (zze) zzcVar.zza;
        try {
            n5.y(objZzj);
        } catch (Exception e12) {
            e10 = e12;
            zzeVar.zza = false;
            zzcVar.zza = zzeVar;
            zzcVar.zze = zzenVar;
            zzcVar.zzd = 2;
            objZzj = zzeVar.zzj(e10, zzcVar);
            if (objZzj != aVar) {
                zzbdVar = (zzbd) objZzj;
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVar);
                }
                zzcVar.zza = zzbdVar;
                zzcVar.zze = null;
                zzcVar.zzd = 3;
                if (zzeVar.zzg(zzbdVar, zzcVar) != aVar) {
                    zzbdVar2 = zzbdVar;
                    return n5.i(zzbdVar2);
                }
            }
            return aVar;
        }
        n5.y(((i) objZzj).f34448a);
        zzeVar.zza = true;
        if (zzenVar != null) {
            zzenVar.zza();
        }
        return rVar;
    }

    public abstract Object zzf(String str, c cVar);

    public Object zzg(zzbd zzbdVar, c cVar) {
        return r.f34459a;
    }

    public abstract Object zzh(zzsc zzscVar, c cVar);

    public Object zzi(String str, long j, Exception exc, c cVar) {
        return r.f34459a;
    }

    public Object zzj(Exception exc, c cVar) {
        return zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzap, exc.getMessage()));
    }

    public final boolean zzl() {
        return this.zza;
    }

    public void zzk(zzsr zzsrVar) {
    }
}
