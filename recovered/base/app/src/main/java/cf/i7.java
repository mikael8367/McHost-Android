package cf;

import com.unity3d.services.core.di.ServiceProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n6 f3971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6 f3972c;

    public i7(String serverId, n6 descriptor, c6 analysis) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(analysis, "analysis");
        this.f3970a = serverId;
        this.f3971b = descriptor;
        this.f3972c = analysis;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Iterable, java.lang.Object] */
    public final String a() throws JSONException {
        Integer numX;
        String str;
        JSONObject jSONObjectPut = new JSONObject().put("version", 1).put("serverId", this.f3970a);
        n6 n6Var = this.f3971b;
        u8 u8Var = n6Var.f4396a;
        Integer num = n6Var.f4407m;
        String str2 = n6Var.f4405k;
        q7 q7Var = n6Var.j;
        String str3 = n6Var.f4404i;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("source", u8Var.name()).put("projectId", n6Var.f4401f).put("releaseId", n6Var.f4402g).put("serverPackId", n6Var.f4403h).put("displayName", n6Var.f4397b).put("releaseName", n6Var.f4398c).put("archiveBytes", n6Var.f4399d);
        a aVar = n6Var.f4400e;
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("archiveHash", aVar.f3176b).put("hashAlgorithm", aVar.f3175a).put("publisherProvided", aVar.f3177c);
        c6 c6Var = this.f3972c;
        String str4 = c6Var.f3368b;
        String str5 = c6Var.f3370d;
        pi piVar = c6Var.f3371e;
        String str6 = c6Var.f3369c;
        q7 q7Var2 = c6Var.f3367a;
        if (str4 == null) {
            str4 = str3;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("minecraft", str4).put("loader", (q7Var == null ? q7Var2 : q7Var).name()).put("loaderVersion", str6 == null ? str2 : str6);
        if (piVar != null) {
            numX = Integer.valueOf(piVar.f4623c);
        } else {
            if (q7Var == null) {
                q7Var = q7.f4676e;
            }
            numX = jg.x(str3, q7Var);
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("javaRuntime", numX).put("adapter", str5).put("fileCount", num).put("estimatedStorageRequired", n6Var.f4408n);
        if (piVar != null) {
            str = "INSTALLABLE";
        } else {
            str = (num == null || str2 == null) ? "NEEDS_INSPECTION" : "MANIFEST_VALIDATED";
        }
        JSONObject jSONObjectPut6 = jSONObjectPut5.put("compatibilityState", str).put("steps", new JSONArray((Collection) th.F("VERIFY", "EXTRACT", "READ_MANIFEST", "DOWNLOAD_FILES", "APPLY_OVERRIDES", "INSTALL_LOADER", "INSPECT", "VALIDATE", "COMMIT", "READY")));
        JSONObject jSONObjectPut7 = new JSONObject().put("loader", q7Var2.name()).put("minecraft", c6Var.f3368b).put("loaderVersion", str6).put("adapter", str5).put("indicators", new JSONArray((Collection) c6Var.f3373g));
        List list = c6Var.f3372f;
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((xb) it.next()).f5275b.name());
        }
        JSONObject jSONObjectPut8 = jSONObjectPut7.put("nativeClasses", new JSONArray((Collection) wf.m.f0(arrayList)));
        ?? r7 = c6Var.f3374h;
        ArrayList arrayList2 = new ArrayList(wf.n.T(r7, 10));
        Iterator it2 = r7.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((u0) it2.next()).f4957a.name());
        }
        String string = jSONObjectPut8.put("reasons", new JSONArray((Collection) arrayList2)).toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        String string2 = jSONObjectPut6.put(ServiceProvider.DIAGNOSTICS_EVENT_SENDER, new JSONObject(string)).put("plannedAt", System.currentTimeMillis()).toString();
        kotlin.jvm.internal.m.e(string2, "toString(...)");
        return string2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7)) {
            return false;
        }
        i7 i7Var = (i7) obj;
        return kotlin.jvm.internal.m.a(this.f3970a, i7Var.f3970a) && kotlin.jvm.internal.m.a(this.f3971b, i7Var.f3971b) && kotlin.jvm.internal.m.a(this.f3972c, i7Var.f3972c);
    }

    public final int hashCode() {
        return this.f3972c.hashCode() + ((this.f3971b.hashCode() + (this.f3970a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ModpackInstallationPlan(serverId=" + this.f3970a + ", descriptor=" + this.f3971b + ", analysis=" + this.f3972c + ')';
    }
}
