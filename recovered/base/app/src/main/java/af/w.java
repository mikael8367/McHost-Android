package af;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import cf.wa;
import com.google.android.gms.internal.ads.wx0;
import com.google.android.gms.internal.ads.yx0;
import com.mcdroid.MainActivity;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.io.File;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f897c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(int i4, ag.c cVar, Object obj, String str) {
        super(2, cVar);
        this.f895a = i4;
        this.f897c = str;
        this.f896b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f895a) {
            case 0:
                return new w((x) this.f896b, (String) this.f897c, cVar, 0);
            case 1:
                return new w((jf.i) this.f896b, (l0.t0) this.f897c, cVar, 1);
            case 2:
                w wVar = new w((androidx.lifecycle.q) this.f897c, cVar, 2);
                wVar.f896b = obj;
                return wVar;
            case 3:
                w wVar2 = new w((kg.e) this.f897c, cVar);
                wVar2.f896b = obj;
                return wVar2;
            case 4:
                return new w((cf.v2) this.f896b, (File) this.f897c, cVar, 4);
            case 5:
                return new w((wa) this.f896b, (String) this.f897c, cVar, 5);
            case 6:
                return new w((wa) this.f896b, (xe.g) this.f897c, cVar, 6);
            case 7:
                return new w((ParcelFileDescriptor.AutoCloseInputStream) this.f896b, (File) this.f897c, cVar, 7);
            case 8:
                w wVar3 = new w((String) this.f897c, cVar, 8);
                wVar3.f896b = obj;
                return wVar3;
            case 9:
                w wVar4 = new w((wx0) this.f897c, cVar, 9);
                wVar4.f896b = obj;
                return wVar4;
            case 10:
                return new w((ServerService) this.f896b, (ServerProcess) this.f897c, cVar, 10);
            case 11:
                w wVar5 = new w(cVar, (androidx.room.c0) this.f897c);
                wVar5.f896b = obj;
                return wVar5;
            case 12:
                return new w((ef.z1) this.f896b, (l0.h2) this.f897c, cVar, 12);
            case 13:
                return new w((gf.z) this.f896b, (kotlin.jvm.internal.c0) this.f897c, cVar, 13);
            case 14:
                return new w((gf.z) this.f896b, (xe.g) this.f897c, cVar, 14);
            case 15:
                return new w((gf.l2) this.f896b, (xe.g) this.f897c, cVar, 15);
            case 16:
                return new w((gf.l2) this.f896b, (String) this.f897c, cVar, 16);
            case 17:
                return new w(17, cVar, (l0.t0) this.f896b, (String) this.f897c);
            case 18:
                return new w((gf.z) this.f896b, (l0.t0) this.f897c, cVar, 18);
            case 19:
                w wVar6 = new w((Context) this.f897c, cVar, 19);
                wVar6.f896b = obj;
                return wVar6;
            case 20:
                return new w((gf.u) this.f896b, (xe.g) this.f897c, cVar, 20);
            case 21:
                return new w(21, cVar, (Context) this.f896b, (String) this.f897c);
            case 22:
                return new w((MainActivity) this.f896b, (l0.t0) this.f897c, cVar, 22);
            case 23:
                w wVar7 = new w((kg.a) this.f897c, cVar, 23);
                wVar7.f896b = obj;
                return wVar7;
            case 24:
                w wVar8 = new w((w3.y0) this.f897c, cVar, 24);
                wVar8.f896b = obj;
                return wVar8;
            case 25:
                w wVar9 = new w((x4.c) this.f897c, cVar, 25);
                wVar9.f896b = obj;
                return wVar9;
            default:
                w wVar10 = new w((Set) this.f897c, cVar, 26);
                wVar10.f896b = obj;
                return wVar10;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Exception {
        switch (this.f895a) {
            case 0:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                w wVar = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                wVar.invokeSuspend(rVar);
                return rVar;
            case 2:
                w wVar2 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                wVar2.invokeSuspend(rVar2);
                return rVar2;
            case 3:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                w wVar3 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                wVar3.invokeSuspend(rVar3);
                return rVar3;
            case 8:
                return ((w) create((yx0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((w) create((yx0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((w) create((b5.m) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                w wVar4 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar4 = vf.r.f34459a;
                wVar4.invokeSuspend(rVar4);
                return rVar4;
            case 13:
                w wVar5 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar5 = vf.r.f34459a;
                wVar5.invokeSuspend(rVar5);
                return rVar5;
            case 14:
                w wVar6 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar6 = vf.r.f34459a;
                wVar6.invokeSuspend(rVar6);
                return rVar6;
            case 15:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 16:
                w wVar7 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar7 = vf.r.f34459a;
                wVar7.invokeSuspend(rVar7);
                return rVar7;
            case 17:
                w wVar8 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar8 = vf.r.f34459a;
                wVar8.invokeSuspend(rVar8);
                return rVar8;
            case 18:
                w wVar9 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar9 = vf.r.f34459a;
                wVar9.invokeSuspend(rVar9);
                return rVar9;
            case 19:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 20:
                w wVar10 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar10 = vf.r.f34459a;
                wVar10.invokeSuspend(rVar10);
                return rVar10;
            case 21:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 22:
                w wVar11 = (w) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar11 = vf.r.f34459a;
                wVar11.invokeSuspend(rVar11);
                return rVar11;
            case 23:
                return ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 24:
                return ((w) create((w3.y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 25:
                ((w) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                throw null;
            default:
                return ((w) create((a4.c) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x04b9 */
    /* JADX WARN: Type inference failed for: r4v3, types: [cg.i, kg.e] */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ag.c cVar, androidx.room.c0 c0Var) {
        super(2, cVar);
        this.f895a = 11;
        this.f897c = c0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f895a = i4;
        this.f897c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f895a = i4;
        this.f896b = obj;
        this.f897c = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w(kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f895a = 3;
        this.f897c = (cg.i) eVar;
    }
}
