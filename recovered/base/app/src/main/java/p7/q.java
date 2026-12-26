package p7;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.yl;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v7.g3;
import v7.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f29758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f29759b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f29760c;

    public q(w1 w1Var) {
        this.f29758a = w1Var;
        if (w1Var != null) {
            try {
                List<g3> listZzg = w1Var.zzg();
                if (listZzg != null) {
                    for (g3 g3Var : listZzg) {
                        i iVar = g3Var != null ? new i(g3Var) : null;
                        if (iVar != null) {
                            this.f29759b.add(iVar);
                        }
                    }
                }
            } catch (RemoteException e10) {
                a8.m.d("Could not forward getAdapterResponseInfo to ResponseInfo.", e10);
            }
        }
        w1 w1Var2 = this.f29758a;
        if (w1Var2 == null) {
            return;
        }
        try {
            g3 g3VarZzh = w1Var2.zzh();
            if (g3VarZzh != null) {
                this.f29760c = new i(g3VarZzh);
            }
        } catch (RemoteException e11) {
            a8.m.d("Could not forward getLoadedAdapterResponse to ResponseInfo.", e11);
        }
    }

    public final JSONObject a() throws JSONException {
        String strZzf;
        Bundle bundleZzi;
        JSONObject jSONObject = new JSONObject();
        String strZze = null;
        w1 w1Var = this.f29758a;
        if (w1Var != null) {
            try {
                strZzf = w1Var.zzf();
            } catch (RemoteException e10) {
                a8.m.d("Could not forward getResponseId to ResponseInfo.", e10);
                strZzf = null;
            }
        } else {
            strZzf = null;
        }
        if (strZzf == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", strZzf);
        }
        if (w1Var != null) {
            try {
                strZze = w1Var.zze();
            } catch (RemoteException e11) {
                a8.m.d("Could not forward getMediationAdapterClassName to ResponseInfo.", e11);
            }
        }
        if (strZze == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", strZze);
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = this.f29759b;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            jSONArray.put(((i) obj).a());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        i iVar = this.f29760c;
        if (iVar != null) {
            jSONObject.put("Loaded Adapter Response", iVar.a());
        }
        if (w1Var != null) {
            try {
                bundleZzi = w1Var.zzi();
                if (bundleZzi != null) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15241v)).booleanValue()) {
                        bundleZzi.keySet();
                    }
                }
            } catch (BadParcelableException | RemoteException | IllegalArgumentException e12) {
                a8.m.d("Could not forward getResponseExtras to ResponseInfo.", e12);
                bundleZzi = new Bundle();
            }
        } else {
            bundleZzi = new Bundle();
        }
        if (bundleZzi != null) {
            jSONObject.put("Response Extras", v7.p.f34156g.f34157a.m(bundleZzi));
        }
        return jSONObject;
    }

    public final String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
