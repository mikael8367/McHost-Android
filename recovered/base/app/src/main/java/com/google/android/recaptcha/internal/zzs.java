package com.google.android.recaptcha.internal;

import ag.c;
import cf.n5;
import cg.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.e;
import ug.c0;
import ug.e0;
import ug.i1;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzs extends i implements e {
    int zza;
    final /* synthetic */ zzv zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzv zzvVar, String str, c cVar) {
        super(2, cVar);
        this.zzb = zzvVar;
        this.zzc = str;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        zzs zzsVar = new zzs(this.zzb, this.zzc, cVar);
        zzsVar.zzd = obj;
        return zzsVar;
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((c0) obj, (c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.zza;
        n5.y(obj);
        if (i4 == 0) {
            c0 c0Var = (c0) this.zzd;
            ArrayList arrayList = new ArrayList();
            this.zzb.zzo().put(this.zzc, arrayList);
            ArrayList arrayList2 = new ArrayList();
            List list = this.zzb.zzb;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzy) obj2).zzf()) {
                    arrayList3.add(obj2);
                }
            }
            int size = arrayList3.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj3 = arrayList3.get(i10);
                i10++;
                arrayList2.add(e0.D(c0Var, null, null, new zzr((zzy) obj3, this.zzc, arrayList, null), 3));
            }
            i1[] i1VarArr = (i1[]) arrayList2.toArray(new i1[0]);
            i1[] i1VarArr2 = (i1[]) Arrays.copyOf(i1VarArr, i1VarArr.length);
            this.zza = 1;
            if (e0.B(i1VarArr2, this) == aVar) {
                return aVar;
            }
        }
        return new vf.i(this.zzb.zzq(this.zzc));
    }
}
