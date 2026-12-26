package d6;

import a6.l;
import a6.r;
import a6.x;
import android.database.Cursor;
import androidx.room.v0;
import androidx.work.impl.WorkDatabase_Impl;
import cf.rc;
import cf.th;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.zu;
import java.util.ArrayList;
import kotlin.jvm.internal.m;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19425a;

    static {
        String strG = v.g("DiagnosticsWrkr");
        m.e(strG, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f19425a = strG;
    }

    public static final String a(l lVar, x xVar, a6.h hVar, ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            r rVar = (r) obj;
            a6.j jVarK = rc.k(rVar);
            String str = rVar.f222a;
            a6.g gVarA = hVar.a(jVarK);
            Integer numValueOf = gVarA != null ? Integer.valueOf(gVarA.f193c) : null;
            oa0 oa0Var = (oa0) lVar;
            oa0Var.getClass();
            v0 v0VarQ = v0.Q(1, "SELECT name FROM workname WHERE work_spec_id=?");
            v0VarQ.o(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) oa0Var.f11258b;
            workDatabase_Impl.assertNotSuspendingTransaction();
            Cursor cursorK = th.K(workDatabase_Impl, v0VarQ, false);
            try {
                ArrayList arrayList2 = new ArrayList(cursorK.getCount());
                while (cursorK.moveToNext()) {
                    arrayList2.add(cursorK.getString(0));
                }
                cursorK.close();
                v0VarQ.X();
                String strS0 = wf.m.s0(arrayList2, ",", null, null, null, 62);
                String strS1 = wf.m.s0(((zu) xVar).m(str), ",", null, null, null, 62);
                StringBuilder sbO = com.google.android.recaptcha.internal.a.o("\n", str, "\t ");
                sbO.append(rVar.f224c);
                sbO.append("\t ");
                sbO.append(numValueOf);
                sbO.append("\t ");
                sbO.append(rVar.f223b.name());
                sbO.append("\t ");
                sbO.append(strS0);
                sbO.append("\t ");
                sbO.append(strS1);
                sbO.append('\t');
                sb2.append(sbO.toString());
            } catch (Throwable th2) {
                cursorK.close();
                v0VarQ.X();
                throw th2;
            }
        }
        String string = sb2.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
