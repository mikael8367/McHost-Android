package rc;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.n9;
import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.r9;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import x9.b4;
import x9.j1;
import x9.m;
import x9.t0;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f31576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f31578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31579d;

    public /* synthetic */ g(x9.c cVar) {
        this.f31579d = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ff A[PHI: r8 r16 r17
      0x00ff: PHI (r8v6 android.database.Cursor) = (r8v7 android.database.Cursor), (r8v10 android.database.Cursor) binds: [B:61:0x012a, B:46:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r16v3 com.google.android.gms.internal.measurement.o9) = (r16v5 com.google.android.gms.internal.measurement.o9), (r16v10 com.google.android.gms.internal.measurement.o9) binds: [B:61:0x012a, B:46:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r17v2 long) = (r17v4 long), (r17v7 long) binds: [B:61:0x012a, B:46:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public o9 a(o9 o9Var, String str) {
        Cursor cursor;
        o9 o9Var2;
        long j;
        Cursor cursorRawQuery;
        Pair pair;
        Object obj;
        Pair pair2;
        String strY = o9Var.y();
        List listV = o9Var.v();
        x9.c cVar = (x9.c) this.f31579d;
        z3 z3Var = cVar.f35702b;
        z3 z3Var2 = cVar.f35702b;
        j1 j1Var = (j1) cVar.f20791a;
        z3Var.j0();
        r9 r9VarJ = b4.J(o9Var, "_eid");
        Long l10 = (Long) (r9VarJ == null ? null : b4.R(r9VarJ));
        if (l10 != null) {
            if (strY.equals("_ep")) {
                z3Var.j0();
                r9 r9VarJ2 = b4.J(o9Var, "_en");
                String str2 = (String) (r9VarJ2 == null ? null : b4.R(r9VarJ2));
                if (TextUtils.isEmpty(str2)) {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.C.f(l10, "Extra parameter without an event name. eventId");
                    return null;
                }
                if (((o9) this.f31577b) == null || ((Long) this.f31578c) == null || l10.longValue() != ((Long) this.f31578c).longValue()) {
                    m mVar = z3Var.f35878c;
                    z3.T(mVar);
                    j1 j1Var2 = (j1) mVar.f20791a;
                    mVar.x();
                    mVar.y();
                    try {
                        cursorRawQuery = mVar.q0().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l10.toString()});
                        try {
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    o9Var2 = null;
                                    try {
                                        try {
                                            Pair pairCreate = Pair.create((o9) ((n9) b4.k0(o9.J(), cursorRawQuery.getBlob(0))).f(), Long.valueOf(cursorRawQuery.getLong(1)));
                                            cursorRawQuery.close();
                                            pair2 = pairCreate;
                                        } catch (SQLiteException e10) {
                                            e = e10;
                                            j = 0;
                                            t0 t0Var2 = j1Var2.f35599f;
                                            j1.l(t0Var2);
                                            t0Var2.f35750f.f(e, "Error selecting main event");
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            pair = o9Var2;
                                        }
                                    } catch (IOException e11) {
                                        t0 t0Var3 = j1Var2.f35599f;
                                        j1.l(t0Var3);
                                        j = 0;
                                        try {
                                            t0Var3.f35750f.h("Failed to merge main event. appId, eventId", t0.G(str), l10, e11);
                                        } catch (SQLiteException e12) {
                                            e = e12;
                                            t0 t0Var4 = j1Var2.f35599f;
                                            j1.l(t0Var4);
                                            t0Var4.f35750f.f(e, "Error selecting main event");
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            pair = o9Var2;
                                            if (pair != 0) {
                                            }
                                            t0 t0Var5 = j1Var.f35599f;
                                            j1.l(t0Var5);
                                            t0Var5.C.g("Extra parameter without existing main event. eventName, eventId", str2, l10);
                                            return o9Var2;
                                        }
                                        cursorRawQuery.close();
                                        pair = o9Var2;
                                    }
                                } else {
                                    t0 t0Var6 = j1Var2.f35599f;
                                    j1.l(t0Var6);
                                    t0Var6.J.e("Main event not found");
                                    cursorRawQuery.close();
                                    pair2 = null;
                                    o9Var2 = null;
                                }
                                j = 0;
                                pair = pair2;
                            } catch (SQLiteException e13) {
                                e = e13;
                                o9Var2 = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e14) {
                        e = e14;
                        o9Var2 = null;
                        j = 0;
                        cursorRawQuery = null;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = null;
                    }
                    if (pair != 0 || (obj = pair.first) == null) {
                        t0 t0Var7 = j1Var.f35599f;
                        j1.l(t0Var7);
                        t0Var7.C.g("Extra parameter without existing main event. eventName, eventId", str2, l10);
                        return o9Var2;
                    }
                    this.f31577b = (o9) obj;
                    this.f31576a = ((Long) pair.second).longValue();
                    z3Var2.j0();
                    this.f31578c = (Long) b4.L((o9) this.f31577b, "_eid");
                } else {
                    j = 0;
                }
                long j10 = this.f31576a - 1;
                this.f31576a = j10;
                if (j10 <= j) {
                    m mVar2 = z3Var2.f35878c;
                    z3.T(mVar2);
                    j1 j1Var3 = (j1) mVar2.f20791a;
                    mVar2.x();
                    t0 t0Var8 = j1Var3.f35599f;
                    j1.l(t0Var8);
                    t0Var8.J.f(str, "Clearing complex main event info. appId");
                    try {
                        mVar2.q0().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e15) {
                        t0 t0Var9 = j1Var3.f35599f;
                        j1.l(t0Var9);
                        t0Var9.f35750f.f(e15, "Error clearing complex main event");
                    }
                } else {
                    m mVar3 = z3Var2.f35878c;
                    z3.T(mVar3);
                    mVar3.R(str, l10, this.f31576a, (o9) this.f31577b);
                }
                ArrayList arrayList = new ArrayList();
                for (r9 r9Var : ((o9) this.f31577b).v()) {
                    z3Var2.j0();
                    if (b4.J(o9Var, r9Var.u()) == null) {
                        arrayList.add(r9Var);
                    }
                }
                if (arrayList.isEmpty()) {
                    t0 t0Var10 = j1Var.f35599f;
                    j1.l(t0Var10);
                    t0Var10.C.f(str2, "No unique parameters in main event. eventName");
                } else {
                    arrayList.addAll(listV);
                    listV = arrayList;
                }
                strY = str2;
            } else {
                this.f31578c = l10;
                this.f31577b = o9Var;
                z3Var.j0();
                r9 r9VarJ3 = b4.J(o9Var, "_epc");
                Serializable serializableR = r9VarJ3 == null ? null : b4.R(r9VarJ3);
                long jLongValue = ((Long) (serializableR != null ? serializableR : 0L)).longValue();
                this.f31576a = jLongValue;
                if (jLongValue <= 0) {
                    t0 t0Var11 = j1Var.f35599f;
                    j1.l(t0Var11);
                    t0Var11.C.f(strY, "Complex event with zero extra param count. eventName");
                } else {
                    m mVar4 = z3Var.f35878c;
                    z3.T(mVar4);
                    mVar4.R(str, l10, this.f31576a, o9Var);
                }
            }
        }
        n9 n9Var = (n9) o9Var.k();
        n9Var.q(strY);
        n9Var.c();
        ((o9) n9Var.f17106b).N();
        n9Var.c();
        ((o9) n9Var.f17106b).M(listV);
        return (o9) n9Var.f();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        pc.f fVar = (pc.f) this.f31578c;
        Request requestQ = call.Q();
        if (requestQ != null) {
            HttpUrl httpUrl = requestQ.f29015a;
            if (httpUrl != null) {
                fVar.j(httpUrl.k().toString());
            }
            String str = requestQ.f29016b;
            if (str != null) {
                fVar.c(str);
            }
        }
        fVar.f(this.f31576a);
        l.c.x((vc.h) this.f31579d, fVar, fVar);
        ((Callback) this.f31577b).onFailure(call, iOException);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        FirebasePerfOkHttpClient.a(response, (pc.f) this.f31578c, this.f31576a, ((vc.h) this.f31579d).b());
        ((Callback) this.f31577b).onResponse(call, response);
    }

    public g(Callback callback, uc.f fVar, vc.h hVar, long j) {
        this.f31577b = callback;
        this.f31578c = new pc.f(fVar);
        this.f31576a = j;
        this.f31579d = hVar;
    }
}
