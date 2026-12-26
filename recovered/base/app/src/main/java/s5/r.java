package s5;

import af.x2;
import android.content.Context;
import androidx.room.a1;
import androidx.room.m0;
import androidx.room.n0;
import androidx.room.q0;
import androidx.room.y0;
import androidx.work.impl.WorkDatabase;
import cf.hj;
import cf.j5;
import cf.n5;
import cf.nh;
import com.fatfrog.mchost.R;
import com.google.android.gms.tasks.Task;
import d0.j0;
import d1.o0;
import j0.e0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.RejectedExecutionException;
import l0.i1;
import l0.t0;
import t1.n1;
import ug.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f32034a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f32035b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f32036c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f32037d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f32038e = 9;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32039f = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f32040g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f32041h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f32042i = 15;
    public static final int j = 48;

    public static final void a(s4.l lVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(294589392);
        if ((((oVar.g(lVar) ? 4 : 2) | i4) & 11) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            u0.g gVarO = x2.o(oVar);
            t0 t0VarY = l0.p.y(lVar.b().f31354e, oVar);
            List list = (List) t0VarY.getValue();
            oVar.W(467378629);
            boolean zBooleanValue = ((Boolean) oVar.l(n1.f32622a)).booleanValue();
            oVar.W(1157296644);
            boolean zG = oVar.g(list);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            Object obj2 = objM;
            if (zG || objM == obj) {
                v0.r rVar = new v0.r();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    r4.k kVar = (r4.k) obj3;
                    if (zBooleanValue || kVar.D.f1519d.compareTo(androidx.lifecycle.o.f1481d) >= 0) {
                        arrayList.add(obj3);
                    }
                }
                rVar.addAll(arrayList);
                oVar.i0(rVar);
                obj2 = rVar;
            }
            oVar.s(false);
            v0.r rVar2 = (v0.r) obj2;
            oVar.s(false);
            b(rVar2, (List) t0VarY.getValue(), oVar, 64);
            t0 t0VarY2 = l0.p.y(lVar.b().f31355f, oVar);
            oVar.W(-492369756);
            Object objM2 = oVar.M();
            if (objM2 == obj) {
                objM2 = new v0.r();
                oVar.i0(objM2);
            }
            oVar.s(false);
            v0.r rVar3 = (v0.r) objM2;
            oVar.W(875188318);
            ListIterator listIterator = rVar2.listIterator();
            while (true) {
                s1.q qVar = (s1.q) listIterator;
                if (!qVar.hasNext()) {
                    break;
                }
                r4.k kVar2 = (r4.k) qVar.next();
                r4.v vVar = kVar2.f31339b;
                kotlin.jvm.internal.m.d(vVar, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                s4.k kVar3 = (s4.k) vVar;
                u0.g gVar = gVarO;
                gVarO = gVar;
                j5.a(new a0.g(19, lVar, kVar2), kVar3.E, t0.f.b(oVar, 1129586364, new e0(kVar2, gVar, rVar3, lVar, kVar3)), oVar, 384);
            }
            oVar.s(false);
            Set set = (Set) t0VarY2.getValue();
            oVar.W(1618982084);
            boolean zG2 = oVar.g(t0VarY2) | oVar.g(lVar) | oVar.g(rVar3);
            Object objM3 = oVar.M();
            if (zG2 || objM3 == obj) {
                Object sVar = new af.s(t0VarY2, lVar, rVar3, null, 21);
                oVar.i0(sVar);
                objM3 = sVar;
            }
            oVar.s(false);
            l0.p.g(set, rVar3, (kg.e) objM3, oVar);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW == null) {
            return;
        }
        i1VarW.f26296d = new d0.s(lVar, i4, 12);
    }

    public static final void b(List list, Collection collection, l0.o oVar, int i4) throws Throwable {
        oVar.X(1537894851);
        boolean zBooleanValue = ((Boolean) oVar.l(n1.f32622a)).booleanValue();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r4.k kVar = (r4.k) it.next();
            l0.p.e(kVar.D, new j0(list, kVar, zBooleanValue), oVar);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW == null) {
            return;
        }
        i1VarW.f26296d = new f0.a0(list, i4, 11, collection);
    }

    public static r2.k c(i0 i0Var) {
        return nh.i(new l(i0Var));
    }

    public static final Object d(Task task, ag.c cVar) throws Exception {
        if (!task.isComplete()) {
            ug.m mVar = new ug.m(1, hj.l(cVar));
            mVar.s();
            task.addOnCompleteListener(eh.a.f21231a, new xc.c(mVar, 8));
            Object objR = mVar.r();
            bg.a aVar = bg.a.f2840a;
            return objR;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final Object f(ag.c cVar, m0 m0Var, kg.c cVar2) {
        if (m0Var.inCompatibilityMode() && m0Var.isOpenInternal$room_runtime() && m0Var.inTransaction()) {
            return cVar2.invoke(cVar);
        }
        return cVar.getContext().get(q0.f1728a) == null ? cVar2.invoke(cVar) : r(cVar, m0Var, cVar2);
    }

    public static final long g(InputStream inputStream, OutputStream outputStream, int i4) throws IOException {
        kotlin.jvm.internal.m.f(inputStream, "<this>");
        byte[] bArr = new byte[i4];
        int i10 = inputStream.read(bArr);
        long j10 = 0;
        while (i10 >= 0) {
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
            i10 = inputStream.read(bArr);
        }
        return j10;
    }

    public static final p h(Context context, r5.b bVar) {
        kotlin.jvm.internal.m.f(context, "context");
        c6.c cVar = new c6.c(bVar.f31409c);
        m mVar = WorkDatabase.Companion;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.m.e(applicationContext, "context.applicationContext");
        a1 a1Var = cVar.f2971a;
        kotlin.jvm.internal.m.e(a1Var, "workTaskExecutor.serialTaskExecutor");
        r5.w wVar = bVar.f31410d;
        boolean z2 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        mVar.getClass();
        WorkDatabase workDatabaseA = m.a(applicationContext, a1Var, wVar, z2);
        Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.m.e(applicationContext2, "context.applicationContext");
        y5.j jVar = new y5.j(applicationContext2, cVar);
        c cVar2 = new c(context.getApplicationContext(), bVar, cVar, workDatabaseA);
        return new p(context.getApplicationContext(), bVar, cVar, workDatabaseA, (List) q.f32033a.invoke(context, bVar, cVar, workDatabaseA, jVar, cVar2), cVar2, jVar);
    }

    public static final String i() {
        Object objI;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.cf_m_damaged);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "The CurseForge pack file is damaged or unsupported.";
    }

    public static l9.m j(Context context) {
        w8.z.h(context);
        String strA = l9.f.a();
        w8.z.e(strA);
        return new l9.m(context, l9.m.H, new p8.j(strA), com.google.android.gms.common.api.h.f5951c);
    }

    public static final h1.f k() {
        h1.f fVar = f32035b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        o0 o0Var = new o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(12.0f, 8.0f));
        arrayList.add(new h1.v(-6.0f, 6.0f));
        arrayList.add(new h1.v(1.41f, 1.41f));
        arrayList.add(new h1.n(12.0f, 10.83f));
        arrayList.add(new h1.v(4.59f, 4.58f));
        arrayList.add(new h1.n(18.0f, 14.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f32035b = fVarF;
        return fVarF;
    }

    public static l9.c l(Context context) {
        w8.z.h(context);
        return new l9.c(context, new p8.k());
    }

    public static boolean m(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = la.q.f26581a;
            }
        } else {
            if (!(collection instanceof la.b0)) {
                return false;
            }
            objComparator = ((la.k) ((la.b0) collection)).f26573d;
        }
        return comparator.equals(objComparator);
    }

    public static final byte[] n(InputStream inputStream) throws IOException {
        kotlin.jvm.internal.m.f(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        g(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f A[RETURN] */
    public static boolean o(cf.a hash) {
        boolean zG;
        String str;
        kotlin.jvm.internal.m.f(hash, "hash");
        String str2 = hash.f3176b;
        if (hash.f3177c) {
            String str3 = hash.f3175a;
            if (kotlin.jvm.internal.m.a(str3, "SHA-512")) {
                str = "[a-fA-F0-9]{128}";
            } else {
                if (kotlin.jvm.internal.m.a(str3, "SHA-256")) {
                    str = "[a-fA-F0-9]{64}";
                } else {
                    zG = false;
                }
                if (zG) {
                    return true;
                }
            }
            zG = x8.b.g(str, "compile(...)", str2, "input", str2);
            if (zG) {
                return true;
            }
        }
        return false;
    }

    public static void p(String str, kg.a aVar) {
        t7.c cVar = new t7.c(aVar, 1);
        cVar.setName(str);
        cVar.start();
    }

    public static final void q(String str, StringBuilder sb2) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object r(ag.c cVar, m0 m0Var, kg.c cVar2) {
        int i4 = 0;
        androidx.room.o0 o0Var = new androidx.room.o0(cVar2, (ag.c) (0 == true ? 1 : 0), i4);
        y0 y0Var = (y0) cVar.getContext().get(y0.f1765b);
        ag.e eVar = y0Var != null ? y0Var.f1766a : null;
        if (eVar != null) {
            return ug.e0.P(eVar, o0Var, cVar);
        }
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        try {
            m0Var.getTransactionExecutor().execute(new n0(i4, mVar, m0Var, o0Var));
        } catch (RejectedExecutionException e10) {
            mVar.h(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }
}
