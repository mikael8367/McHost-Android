package qf;

import android.content.Context;
import android.content.SharedPreferences;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f31010b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f31011a;

    public s5(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f31011a = context.getApplicationContext().getSharedPreferences("purchase_confirm", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final List a() {
        ?? I;
        try {
            JSONArray jSONArray = new JSONArray(this.f31011a.getString("answered", "[]"));
            int i4 = 0;
            pg.g gVarL = cf.l3.L(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                arrayList.add(jSONArray.optString(it.nextInt()));
            }
            I = new ArrayList();
            int size = arrayList.size();
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                String str = (String) obj;
                kotlin.jvm.internal.m.c(str);
                if (!sg.k.s0(str)) {
                    I.add(obj);
                }
            }
        } catch (Throwable th2) {
            I = cf.n5.i(th2);
        }
        boolean z2 = I instanceof vf.h;
        ?? r7 = I;
        if (z2) {
            r7 = wf.t.f35060a;
        }
        return (List) r7;
    }

    public final void b(String tokenHash) {
        kotlin.jvm.internal.m.f(tokenHash, "tokenHash");
        synchronized (f31010b) {
            try {
                List listA = a();
                if (!listA.contains(tokenHash)) {
                    JSONArray jSONArray = new JSONArray();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listA) {
                        if (!kotlin.jvm.internal.m.a((String) obj, tokenHash)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = wf.m.J0(50, wf.m.B0(arrayList, tokenHash)).iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    this.f31011a.edit().putString("answered", jSONArray.toString()).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(b1 b1Var) {
        synchronized (f31010b) {
            try {
                List listD = d();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (!kotlin.jvm.internal.m.a(((b1) obj).f30528a, b1Var.f30528a)) {
                        arrayList.add(obj);
                    }
                }
                f(wf.m.B0(arrayList, b1Var));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final List d() {
        ?? I;
        try {
            JSONArray jSONArray = new JSONArray(this.f31011a.getString("pending", "[]"));
            pg.g gVarL = cf.l3.L(0, jSONArray.length());
            I = new ArrayList();
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.nextInt());
                b1 b1Var = null;
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("t");
                    kotlin.jvm.internal.m.c(strOptString);
                    if (!sg.k.s0(strOptString)) {
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("o");
                        String strOptString2 = jSONObjectOptJSONObject.optString("p");
                        kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                        b1Var = new b1(strOptString, zOptBoolean, strOptString2, jSONObjectOptJSONObject.optLong("s"), jSONObjectOptJSONObject.optBoolean("a"), jSONObjectOptJSONObject.optBoolean(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ));
                    }
                }
                if (b1Var != null) {
                    I.add(b1Var);
                }
            }
        } catch (Throwable th2) {
            I = cf.n5.i(th2);
        }
        boolean z2 = I instanceof vf.h;
        ?? r7 = I;
        if (z2) {
            r7 = wf.t.f35060a;
        }
        return (List) r7;
    }

    public final void e(String token) {
        kotlin.jvm.internal.m.f(token, "token");
        synchronized (f31010b) {
            try {
                List listD = d();
                if (!listD.isEmpty()) {
                    Iterator it = listD.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.m.a(((b1) it.next()).f30528a, token)) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listD) {
                                if (!kotlin.jvm.internal.m.a(((b1) obj).f30528a, token)) {
                                    arrayList.add(obj);
                                }
                            }
                            f(arrayList);
                            break;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        for (b1 b1Var : wf.m.J0(50, wf.m.H0(arrayList, new v(4)))) {
            jSONArray.put(new JSONObject().put("t", b1Var.f30528a).put("o", b1Var.f30529b).put("p", b1Var.f30530c).put("s", b1Var.f30531d).put("a", b1Var.f30532e).put(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, b1Var.f30533f));
        }
        this.f31011a.edit().putString("pending", jSONArray.toString()).commit();
    }
}
