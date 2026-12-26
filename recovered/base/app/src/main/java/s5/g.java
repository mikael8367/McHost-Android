package s5;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f32002a = r5.v.g("Schedulers");

    public static void a(a6.v vVar, r5.w wVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            wVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                vVar.l(jCurrentTimeMillis, ((a6.r) obj).f222a);
            }
        }
    }

    public static void b(r5.b bVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        a6.s sVarWorkSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            a6.v vVar = (a6.v) sVarWorkSpecDao;
            ArrayList arrayListF = vVar.f();
            a(vVar, bVar.f31410d, arrayListF);
            a6.v vVar2 = (a6.v) sVarWorkSpecDao;
            ArrayList arrayListE = vVar2.e(bVar.f31416k);
            a(vVar2, bVar.f31410d, arrayListE);
            arrayListE.addAll(arrayListF);
            ArrayList arrayListD = vVar2.d();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (arrayListE.size() > 0) {
                a6.r[] rVarArr = (a6.r[]) arrayListE.toArray(new a6.r[arrayListE.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (eVar.b()) {
                        eVar.a(rVarArr);
                    }
                }
            }
            if (arrayListD.size() > 0) {
                a6.r[] rVarArr2 = (a6.r[]) arrayListD.toArray(new a6.r[arrayListD.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    e eVar2 = (e) it2.next();
                    if (!eVar2.b()) {
                        eVar2.a(rVarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
