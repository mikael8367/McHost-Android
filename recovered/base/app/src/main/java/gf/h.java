package gf;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import cf.jg;
import cf.n5;
import com.mcdroid.MainActivity;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ boolean f22438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22439c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, ag.c cVar) {
        super(2, cVar);
        this.f22437a = 2;
        this.f22439c = context;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22437a) {
            case 0:
                return new h((i) this.f22439c, this.f22438b, cVar);
            case 1:
                return new h(this.f22438b, (l0.t0) this.f22439c, cVar, 1);
            case 2:
                h hVar = new h((Context) this.f22439c, cVar);
                hVar.f22438b = ((Boolean) obj).booleanValue();
                return hVar;
            default:
                return new h(this.f22438b, (MainActivity) this.f22439c, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22437a) {
            case 0:
                h hVar = (h) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                hVar.invokeSuspend(rVar);
                return rVar;
            case 1:
                h hVar2 = (h) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                hVar2.invokeSuspend(rVar2);
                return rVar2;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                h hVar3 = (h) create(bool, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                hVar3.invokeSuspend(rVar3);
                return rVar3;
            default:
                h hVar4 = (h) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar4 = vf.r.f34459a;
                hVar4.invokeSuspend(rVar4);
                return rVar4;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        List listK;
        int i4 = this.f22437a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f22439c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                i iVar = (i) obj2;
                File file = (File) iVar.f22466i.getValue();
                if (file != null) {
                    File file2 = iVar.b(file) ? file : null;
                    if (file2 != null) {
                        boolean z2 = this.f22438b;
                        g gVar = iVar.f22474r;
                        try {
                            objI = file2.getCanonicalPath();
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (vf.i.b(objI) != null) {
                            objI = file2.getAbsolutePath();
                        }
                        String str = (String) objI;
                        File[] fileArrListFiles = file2.listFiles();
                        int length = fileArrListFiles != null ? fileArrListFiles.length : 0;
                        long jLastModified = file2.lastModified();
                        e eVar = (e) gVar.get(str);
                        if (z2 || eVar == null || eVar.f22383a != jLastModified || eVar.f22384b != length) {
                            listK = fileArrListFiles != null ? rg.l.K(new rg.b(rg.l.G(new rg.h(wf.l.s(fileArrListFiles), false, new df.n1(16)), new df.n1(17)), jg.h(new df.n1(18), new df.n1(19)), 2)) : wf.t.f35060a;
                            gVar.put(str, new e(jLastModified, length, listK));
                        } else {
                            listK = eVar.f22385c;
                        }
                        iVar.f22472p = listK;
                        i.a(iVar);
                    }
                }
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                if (this.f22438b) {
                    l0.i2 i2Var = kf.h0.f25966a;
                    ((l0.t0) obj2).setValue(Boolean.FALSE);
                }
                break;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                b6.h.a((Context) obj2, RescheduleReceiver.class, this.f22438b);
                break;
            default:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                if (!this.f22438b) {
                    MainActivity mainActivity = (MainActivity) obj2;
                    int i10 = MainActivity.F;
                    ue.c0 c0Var = mainActivity.C;
                    if (c0Var != null) {
                        c0Var.a();
                    }
                    mainActivity.C = null;
                }
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f22437a = 0;
        this.f22439c = iVar;
        this.f22438b = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(boolean z2, Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22437a = i4;
        this.f22438b = z2;
        this.f22439c = obj;
    }
}
