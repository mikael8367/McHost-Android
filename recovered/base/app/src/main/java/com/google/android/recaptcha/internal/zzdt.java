package com.google.android.recaptcha.internal;

import ag.c;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import cf.j5;
import cf.n5;
import com.google.android.recaptcha.RecaptchaAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import rg.j;
import rg.l;
import ug.e0;
import ug.f2;
import ug.h1;
import ug.i1;
import vf.d;
import vf.i;
import vf.r;
import wf.a0;
import wf.m;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzdt {
    private final String zza;
    private final zzek zzb;
    private final zzl zzc;
    private final d zzd;
    private final d zze;
    private final d zzf;
    private final d zzg;
    private final d zzh;
    private final zzbi zzi;

    public zzdt(String str, zzbi zzbiVar, zzek zzekVar, zzl zzlVar) {
        this.zza = str;
        this.zzi = zzbiVar;
        this.zzb = zzekVar;
        this.zzc = zzlVar;
        int i4 = zzav.zza;
        this.zzd = j5.z(zzdm.zza);
        this.zze = j5.z(zzdn.zza);
        this.zzf = j5.z(zzdo.zza);
        this.zzg = j5.z(zzdp.zza);
        this.zzh = j5.z(zzdq.zza);
    }

    public static final /* synthetic */ zzbr zzd(zzdt zzdtVar) {
        return (zzbr) zzdtVar.zze.getValue();
    }

    public static final /* synthetic */ zzff zzg(zzdt zzdtVar) {
        return (zzff) zzdtVar.zzd.getValue();
    }

    public static final /* synthetic */ zzfj zzh(zzdt zzdtVar) {
        return (zzfj) zzdtVar.zzg.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application zzr() {
        return (Application) this.zzh.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbd zzs(Exception exc, zzbd zzbdVar) {
        return !zzx() ? new zzbd(zzbb.zzc, zzba.zzao, exc.getMessage()) : zzbdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbf zzt() {
        return (zzbf) this.zzf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzek zzu(String str) {
        zzek zzekVarZza = this.zzb.zza();
        zzekVarZza.zzc(str);
        return zzekVarZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zzv(zzsc zzscVar, long j, c cVar) throws Throwable {
        zzdj zzdjVar;
        Object objZzc;
        zzdt zzdtVar;
        j children;
        if (cVar instanceof zzdj) {
            zzdjVar = (zzdj) cVar;
            int i4 = zzdjVar.zzd;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzdjVar.zzd = i4 - Integer.MIN_VALUE;
            } else {
                zzdjVar = new zzdj(this, cVar);
            }
        } else {
            zzdjVar = new zzdj(this, cVar);
        }
        zzdj zzdjVar2 = zzdjVar;
        Object obj = zzdjVar2.zzb;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzdjVar2.zzd;
        if (i10 == 0) {
            n5.y(obj);
            zzy(zzscVar.zzO());
            Iterator it = zzw().iterator();
            while (it.hasNext()) {
                this.zzc.zzf((zze) it.next());
            }
            zzl zzlVar = this.zzc;
            zzek zzekVar = this.zzb;
            zzdjVar2.zza = this;
            zzdjVar2.zzd = 1;
            objZzc = zzlVar.zzc(j, zzscVar, zzekVar, zzdjVar2);
            if (objZzc != aVar) {
                zzdtVar = this;
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable th2 = (Throwable) zzdjVar2.zza;
            n5.y(obj);
            throw th2;
        }
        zzdtVar = (zzdt) zzdjVar2.zza;
        n5.y(obj);
        objZzc = ((i) obj).f34448a;
        Throwable thB = i.b(objZzc);
        if (thB == null) {
            return r.f34459a;
        }
        i1 i1Var = (i1) zzdtVar.zzi.zzd().getCoroutineContext().get(h1.f33558a);
        if (i1Var != null && (children = i1Var.getChildren()) != null) {
            Iterator it2 = children.iterator();
            while (it2.hasNext()) {
                ((i1) it2.next()).cancel(null);
            }
        }
        List listK = l.K(e0.u(zzdtVar.zzi.zzd().getCoroutineContext()).getChildren());
        zzdjVar2.zza = thB;
        zzdjVar2.zzd = 2;
        if (e0.A(listK, zzdjVar2) != aVar) {
            throw thB;
        }
        return aVar;
    }

    private final List zzw() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzv(zzr(), this.zzb.zza(), this.zzi, null, 8, null));
        arrayList.add(new zzja(this.zzb, this.zzi));
        return m.N0(arrayList);
    }

    private final boolean zzx() {
        NetworkCapabilities networkCapabilities;
        int i4 = zzav.zza;
        try {
            Object systemService = zzr().getSystemService("connectivity");
            kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static final void zzy(String str) throws zzbd {
        try {
            zzrv zzrvVarZzj = zzrv.zzj(zzbt.zza(str));
            int i4 = zzav.zza;
            ((zzfu) j5.z(zzde.zza).getValue()).zza(zzrvVarZzj);
        } catch (Exception e10) {
            throw new zzbd(zzbb.zzl, zzba.zzan, e10.getMessage());
        }
    }

    public final zzsp zzi(RecaptchaAction recaptchaAction, zzsi zzsiVar, zzsc zzscVar) {
        zzso zzsoVarZzf = zzsp.zzf();
        zzsoVarZzf.zzs(this.zza);
        zzsoVarZzf.zze(recaptchaAction.getAction());
        zzsoVarZzf.zzf(zzscVar.zzN());
        zzsoVarZzf.zzq(zzscVar.zzM());
        zzsoVarZzf.zzr(zzsiVar);
        return (zzsp) zzsoVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(String str, long j, c cVar) throws zzbd {
        zzdd zzddVar;
        Exception e10;
        zzen zzenVar;
        f2 e11;
        zzbd e12;
        if (cVar instanceof zzdd) {
            zzddVar = (zzdd) cVar;
            int i4 = zzddVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzddVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzddVar = new zzdd(this, cVar);
            }
        } else {
            zzddVar = new zzdd(this, cVar);
        }
        Object obj = zzddVar.zza;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzddVar.zzc;
        if (i10 == 0) {
            n5.y(obj);
            zzen zzenVarZzf = zzu(str).zzf(27);
            try {
                zzl zzlVar = this.zzc;
                zzddVar.zzd = zzenVarZzf;
                zzddVar.zzc = 1;
                Object objZzb = zzlVar.zzb(str, j, zzddVar);
                if (objZzb == aVar) {
                    return aVar;
                }
                obj = objZzb;
                zzenVar = zzenVarZzf;
            } catch (zzbd e13) {
                e12 = e13;
                zzenVar = zzenVarZzf;
                zzenVar.zzb(e12);
                throw e12;
            } catch (f2 e14) {
                e11 = e14;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzb, e11.getMessage());
                zzenVar.zzb(zzbdVar);
                throw zzbdVar;
            } catch (Exception e15) {
                e10 = e15;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zzaa, e10.getMessage());
                zzenVar.zzb(zzbdVar2);
                throw zzbdVar2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzenVar = zzddVar.zzd;
            try {
                n5.y(obj);
            } catch (zzbd e16) {
                e12 = e16;
                zzenVar.zzb(e12);
                throw e12;
            } catch (f2 e17) {
                e11 = e17;
                zzbd zzbdVar3 = new zzbd(zzbb.zzb, zzba.zzb, e11.getMessage());
                zzenVar.zzb(zzbdVar3);
                throw zzbdVar3;
            } catch (Exception e18) {
                e10 = e18;
                zzbd zzbdVar4 = new zzbd(zzbb.zzb, zzba.zzaa, e10.getMessage());
                zzenVar.zzb(zzbdVar4);
                throw zzbdVar4;
            }
        }
        zzsi zzsiVar = (zzsi) obj;
        zzenVar.zza();
        return zzsiVar;
    }

    public final Object zzm(zzsp zzspVar, String str, long j, c cVar) {
        return e0.P(this.zzi.zza().getCoroutineContext(), new zzdg(this, str, j, zzspVar, null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzn(zzsc zzscVar, long j, c cVar) throws zzbd {
        zzdk zzdkVar;
        if (cVar instanceof zzdk) {
            zzdkVar = (zzdk) cVar;
            int i4 = zzdkVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzdkVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzdkVar = new zzdk(this, cVar);
            }
        } else {
            zzdkVar = new zzdk(this, cVar);
        }
        Object obj = zzdkVar.zza;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzdkVar.zzc;
        try {
            if (i10 == 0) {
                n5.y(obj);
                zzdl zzdlVar = new zzdl(this, zzscVar, j, null);
                zzdkVar.zzc = 1;
                if (e0.Q(j, zzdlVar, zzdkVar) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        } catch (zzbd e10) {
            throw e10;
        } catch (f2 e11) {
            throw new zzbd(zzbb.zzb, zzba.zzb, e11.getMessage());
        } catch (Exception e12) {
            throw new zzbd(zzbb.zzb, zzba.zzap, e12.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzo(long j, c cVar) throws zzbd {
        zzdr zzdrVar;
        Exception e10;
        zzen zzenVar;
        zzdt zzdtVar;
        f2 e11;
        zzbd e12;
        if (cVar instanceof zzdr) {
            zzdrVar = (zzdr) cVar;
            int i4 = zzdrVar.zzc;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzdrVar.zzc = i4 - Integer.MIN_VALUE;
            } else {
                zzdrVar = new zzdr(this, cVar);
            }
        } else {
            zzdrVar = new zzdr(this, cVar);
        }
        Object obj = zzdrVar.zza;
        bg.a aVar = bg.a.f2840a;
        int i10 = zzdrVar.zzc;
        if (i10 == 0) {
            n5.y(obj);
            zzen zzenVarZzf = this.zzb.zzf(22);
            try {
                zzds zzdsVar = new zzds(this, zzenVarZzf, null);
                zzdrVar.zzd = this;
                zzdrVar.zze = zzenVarZzf;
                zzdrVar.zzc = 1;
                Object objQ = e0.Q(j, zzdsVar, zzdrVar);
                if (objQ == aVar) {
                    return aVar;
                }
                obj = objQ;
                zzenVar = zzenVarZzf;
                zzdtVar = this;
            } catch (zzbd e13) {
                e12 = e13;
                zzenVar = zzenVarZzf;
                zzdtVar = this;
                if (kotlin.jvm.internal.m.a(e12.zzb(), zzbb.zzc)) {
                    e12 = zzdtVar.zzs(e12, e12);
                }
                zzenVar.zzb(e12);
                throw e12;
            } catch (f2 e14) {
                e11 = e14;
                zzenVar = zzenVarZzf;
                zzdtVar = this;
                zzbd zzbdVarZzs = zzdtVar.zzs(e11, new zzbd(zzbb.zzc, zzba.zzb, e11.getMessage()));
                zzenVar.zzb(zzbdVarZzs);
                throw zzbdVarZzs;
            } catch (Exception e15) {
                e10 = e15;
                zzenVar = zzenVarZzf;
                zzdtVar = this;
                zzbd zzbdVarZzs2 = zzdtVar.zzs(e10, new zzbd(zzbb.zzc, zzba.zzaw, e10.getMessage()));
                zzenVar.zzb(zzbdVarZzs2);
                throw zzbdVarZzs2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzenVar = zzdrVar.zze;
            zzdtVar = zzdrVar.zzd;
            try {
                n5.y(obj);
            } catch (zzbd e16) {
                e12 = e16;
                if (kotlin.jvm.internal.m.a(e12.zzb(), zzbb.zzc)) {
                    e12 = zzdtVar.zzs(e12, e12);
                }
                zzenVar.zzb(e12);
                throw e12;
            } catch (f2 e17) {
                e11 = e17;
                zzbd zzbdVarZzs3 = zzdtVar.zzs(e11, new zzbd(zzbb.zzc, zzba.zzb, e11.getMessage()));
                zzenVar.zzb(zzbdVarZzs3);
                throw zzbdVarZzs3;
            } catch (Exception e18) {
                e10 = e18;
                zzbd zzbdVarZzs4 = zzdtVar.zzs(e10, new zzbd(zzbb.zzc, zzba.zzaw, e10.getMessage()));
                zzenVar.zzb(zzbdVarZzs4);
                throw zzbdVarZzs4;
            }
        }
        return (zzsc) obj;
    }

    public final void zzq(String str, zzsr zzsrVar) {
        zzen zzenVarZzf = zzu(str).zzf(29);
        try {
            List<zzst> listZzk = zzsrVar.zzk();
            int iJ0 = a0.j0(n.T(listZzk, 10));
            if (iJ0 < 16) {
                iJ0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
            for (zzst zzstVar : listZzk) {
                linkedHashMap.put(zzstVar.zzg(), zzstVar.zzi());
            }
            zzt().zzb(linkedHashMap);
            this.zzc.zzg(zzsrVar);
            zzenVarZzf.zza();
        } catch (zzbd e10) {
            zzenVarZzf.zzb(e10);
        } catch (Exception e11) {
            zzenVarZzf.zzb(new zzbd(zzbb.zzb, zzba.zzas, e11.getMessage()));
        }
    }
}
