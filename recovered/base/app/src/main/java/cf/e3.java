package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3567a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3572f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(g3 g3Var, String str, long j, ag.c cVar) {
        super(2, cVar);
        this.f3571e = g3Var;
        this.f3572f = str;
        this.f3570d = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3567a) {
            case 0:
                e3 e3Var = new e3((g3) this.f3571e, (String) this.f3572f, this.f3570d, cVar);
                e3Var.f3568b = obj;
                return e3Var;
            default:
                return new e3((l0.t0) this.f3571e, this.f3570d, (w.k) this.f3572f, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f3567a) {
            case 0:
                break;
        }
        return ((e3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objO;
        String str;
        Object objI;
        Object objI2;
        Set setS0;
        int i4;
        ArrayList arrayList;
        Object objI3;
        File[] fileArr;
        l0.t0 t0Var;
        w.m mVar;
        w.m mVar2;
        switch (this.f3567a) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f3568b;
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f3569c;
                if (i10 == 0) {
                    n5.y(obj);
                    wa waVar = ((g3) this.f3571e).f3750b;
                    String str2 = (String) this.f3572f;
                    waVar.getClass();
                    wa.s(str2);
                    wa waVar2 = ((g3) this.f3571e).f3750b;
                    String str3 = (String) this.f3572f;
                    this.f3568b = c0Var;
                    this.f3569c = 1;
                    objO = waVar2.O(str3, false, this);
                    if (objO != aVar) {
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                objO = obj;
                xe.g gVar = (xe.g) objO;
                File fileR = ((g3) this.f3571e).f3750b.r(gVar);
                String str4 = gVar.f35973u;
                kotlin.jvm.internal.m.c(str4);
                x2 x2Var = x2.f5233a;
                List listB = x2.b(fileR);
                long j = this.f3570d;
                Iterator it = listB.iterator();
                long j10 = j;
                boolean z2 = false;
                Object obj2 = null;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        j10 = j10;
                        if (((i0) next).f3946a == j10) {
                            if (!z2) {
                                obj2 = next;
                                z2 = true;
                            }
                        }
                    } else if (!z2) {
                    }
                    obj2 = null;
                }
                i0 i0Var = (i0) obj2;
                if (i0Var == null) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.cf_e_not_installed);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "This CurseForge plugin is no longer installed.";
                        }
                        break;
                    } else {
                        str = "This CurseForge plugin is no longer installed.";
                    }
                    throw new be(str, null);
                }
                yc ycVar = yc.f5358a;
                int iE = yc.e(str4, gVar.C);
                try {
                    objI2 = d.z(new File(fileR, i0Var.f3950e), str4, iE, false);
                    break;
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                he heVar = (he) objI2;
                if (heVar != null) {
                    ArrayList arrayListA0 = wf.m.A0(heVar.f3901d, th.E(heVar.f3898a));
                    ArrayList arrayList2 = new ArrayList(wf.n.T(arrayListA0, 10));
                    int size = arrayListA0.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayListA0.get(i11);
                        i11++;
                        Locale locale = Locale.ROOT;
                        arrayList2.add(x8.b.c(locale, "ROOT", (String) obj3, locale, "toLowerCase(...)"));
                    }
                    setS0 = wf.m.S0(arrayList2);
                } else {
                    setS0 = null;
                }
                if (setS0 == null) {
                    setS0 = wf.v.f35062a;
                }
                Set set = setS0;
                File[] fileArrListFiles = fileR.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList3 = new ArrayList();
                int length = fileArrListFiles.length;
                int i12 = 0;
                while (i12 < length) {
                    File file = fileArrListFiles[i12];
                    if (file.isFile()) {
                        fileArr = fileArrListFiles;
                        if (hg.l.v(file).equalsIgnoreCase("jar") && !kotlin.jvm.internal.m.a(file.getName(), i0Var.f3950e)) {
                            arrayList3.add(file);
                        }
                    } else {
                        fileArr = fileArrListFiles;
                    }
                    i12++;
                    fileArrListFiles = fileArr;
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i13 = 0;
                while (i13 < size2) {
                    int i14 = i13 + 1;
                    File file2 = (File) arrayList3.get(i13);
                    try {
                        kotlin.jvm.internal.m.c(file2);
                        arrayList = arrayList3;
                        try {
                            objI3 = d.z(file2, str4, iE, false);
                        } catch (Throwable th4) {
                            th = th4;
                            objI3 = n5.i(th);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        arrayList = arrayList3;
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    he heVar2 = (he) objI3;
                    if (heVar2 != null) {
                        arrayList4.add(heVar2);
                    }
                    i13 = i14;
                    arrayList3 = arrayList;
                    break;
                }
                int i15 = 0;
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj4 = arrayList4.get(i16);
                    i16++;
                    he heVar3 = (he) obj4;
                    wf.r.Y(wf.m.A0(heVar3.f3901d, th.E(heVar3.f3898a)), arrayList5);
                }
                ArrayList arrayList6 = new ArrayList(wf.n.T(arrayList5, 10));
                int size4 = arrayList5.size();
                int i17 = 0;
                while (i17 < size4) {
                    Object obj5 = arrayList5.get(i17);
                    i17++;
                    Locale locale2 = Locale.ROOT;
                    arrayList6.add(x8.b.c(locale2, "ROOT", (String) obj5, locale2, "toLowerCase(...)"));
                }
                Set setS1 = wf.m.S0(arrayList6);
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList4.size();
                while (i15 < size5) {
                    Object obj6 = arrayList4.get(i15);
                    i15++;
                    Set set2 = ((he) obj6).f3899b;
                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                        i4 = size5;
                    } else {
                        Iterator it2 = set2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i4 = size5;
                            }
                            String str5 = (String) it2.next();
                            i4 = size5;
                            Locale locale3 = Locale.ROOT;
                            String strC = x8.b.c(locale3, "ROOT", str5, locale3, "toLowerCase(...)");
                            if (set.contains(strC) && !setS1.contains(strC)) {
                                arrayList7.add(obj6);
                            }
                            size5 = i4;
                        }
                    }
                    size5 = i4;
                    break;
                }
                if (!arrayList7.isEmpty()) {
                    throw new be(qf.c.b(new Object[]{wf.m.s0(arrayList7, null, null, null, new r(11), 31)}, R.string.cf_e_dependents, "%1$s needs this plugin. Remove it first."), null);
                }
                ug.x1 x1Var = ug.x1.f33620a;
                af.s sVar = new af.s(fileR, listB, i0Var, null, 2);
                this.f3568b = null;
                this.f3569c = 2;
                Object objP = ug.e0.P(x1Var, sVar, this);
                if (objP != aVar) {
                    return objP;
                }
                return aVar;
            default:
                w.k kVar = (w.k) this.f3572f;
                l0.t0 t0Var2 = (l0.t0) this.f3571e;
                bg.a aVar2 = bg.a.f2840a;
                int i18 = this.f3569c;
                if (i18 != 0) {
                    if (i18 == 1) {
                        t0Var = (l0.t0) this.f3568b;
                        n5.y(obj);
                    } else {
                        if (i18 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mVar2 = (w.m) this.f3568b;
                        n5.y(obj);
                    }
                    mVar = mVar2;
                    t0Var2.setValue(mVar);
                    return vf.r.f34459a;
                }
                n5.y(obj);
                w.m mVar3 = (w.m) t0Var2.getValue();
                if (mVar3 != null) {
                    w.l lVar = new w.l(mVar3);
                    if (kVar != null) {
                        this.f3568b = t0Var2;
                        this.f3569c = 1;
                        if (kVar.a(lVar, this) == aVar2) {
                            return aVar2;
                        }
                    }
                    t0Var = t0Var2;
                } else {
                    mVar = new w.m(this.f3570d);
                    if (kVar != null) {
                        this.f3568b = mVar;
                        this.f3569c = 2;
                        if (kVar.a(mVar, this) == aVar2) {
                            return aVar2;
                        }
                        mVar2 = mVar;
                        mVar = mVar2;
                    }
                }
                t0Var2.setValue(mVar);
                return vf.r.f34459a;
                t0Var.setValue(null);
                mVar = new w.m(this.f3570d);
                if (kVar != null) {
                    this.f3568b = mVar;
                    this.f3569c = 2;
                    if (kVar.a(mVar, this) == aVar2) {
                        return aVar2;
                    }
                    mVar2 = mVar;
                    mVar = mVar2;
                }
                t0Var2.setValue(mVar);
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(l0.t0 t0Var, long j, w.k kVar, ag.c cVar) {
        super(2, cVar);
        this.f3571e = t0Var;
        this.f3570d = j;
        this.f3572f = kVar;
    }
}
