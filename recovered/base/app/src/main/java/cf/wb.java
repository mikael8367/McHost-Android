package cf;

import com.unity3d.ads.BuildConfig;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f5196e;

    public wb(List files, List list, List list2, List list3, List list4) {
        kotlin.jvm.internal.m.f(files, "files");
        this.f5192a = files;
        this.f5193b = list;
        this.f5194c = list2;
        this.f5195d = list3;
        this.f5196e = list4;
    }

    public final JSONArray a() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (cb cbVar : this.f5196e) {
            JSONObject jSONObjectPut = new JSONObject().put("path", cbVar.f3392a).put("sha512", cbVar.f3393b).put("reason", cbVar.f3396e);
            Object obj = cbVar.f3394c;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("project", obj);
            Object obj2 = cbVar.f3395d;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONArray.put(jSONObjectPut2.put(BuildConfig.BUILD_TYPE, obj2));
        }
        return jSONArray;
    }

    public final List b() {
        return this.f5195d;
    }

    public final JSONArray c() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (cb cbVar : this.f5193b) {
            JSONObject jSONObjectPut = new JSONObject().put("path", cbVar.f3392a).put("sha512", cbVar.f3393b);
            Object obj = cbVar.f3394c;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("project", obj);
            Object obj2 = cbVar.f3395d;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONArray.put(jSONObjectPut2.put(BuildConfig.BUILD_TYPE, obj2).put("reason", cbVar.f3396e));
        }
        return jSONArray;
    }

    public final JSONArray d() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (cb cbVar : this.f5194c) {
            JSONObject jSONObjectPut = new JSONObject().put("path", cbVar.f3392a).put("sha512", cbVar.f3393b).put("reason", cbVar.f3396e);
            Object obj = cbVar.f3394c;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("project", obj);
            Object obj2 = cbVar.f3395d;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONArray.put(jSONObjectPut2.put(BuildConfig.BUILD_TYPE, obj2));
        }
        return jSONArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return kotlin.jvm.internal.m.a(this.f5192a, wbVar.f5192a) && kotlin.jvm.internal.m.a(this.f5193b, wbVar.f5193b) && kotlin.jvm.internal.m.a(this.f5194c, wbVar.f5194c) && kotlin.jvm.internal.m.a(this.f5195d, wbVar.f5195d) && kotlin.jvm.internal.m.a(this.f5196e, wbVar.f5196e);
    }

    public final int hashCode() {
        return this.f5196e.hashCode() + com.google.android.recaptcha.internal.a.e(this.f5195d, com.google.android.recaptcha.internal.a.e(this.f5194c, com.google.android.recaptcha.internal.a.e(this.f5193b, this.f5192a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "MrpackServerSelection(files=" + this.f5192a + ", excludedClientFiles=" + this.f5193b + ", retainedServerLibraries=" + this.f5194c + ", deferredNeoDependencies=" + this.f5195d + ", retainedEnvironmentDisabledRoots=" + this.f5196e + ')';
    }
}
