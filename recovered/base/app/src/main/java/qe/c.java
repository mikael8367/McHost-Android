package qe;

import android.text.TextUtils;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.Collections;
import java.util.HashSet;
import je.j;
import le.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f30485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f30486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f30487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f30488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j7 j7Var, HashSet hashSet, JSONObject jSONObject, long j, int i4) {
        super(j7Var);
        this.f30488f = i4;
        this.f30485c = new HashSet(hashSet);
        this.f30486d = jSONObject;
        this.f30487e = j;
    }

    @Override // qe.a
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        le.c cVar;
        switch (this.f30488f) {
            case 0:
                le.c cVar2 = le.c.f26636c;
                if (cVar2 != null) {
                    for (j jVar : Collections.unmodifiableCollection(cVar2.f26637a)) {
                        if (this.f30485c.contains(jVar.f25010h)) {
                            ne.a aVar = jVar.f25007e;
                            if (this.f30487e >= aVar.f28457e && aVar.f28456d != 3) {
                                aVar.f28456d = 3;
                                f.f26641a.a(aVar.e(), "setNativeViewHierarchy", str, aVar.f28453a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (cVar = le.c.f26636c) != null) {
                    for (j jVar2 : Collections.unmodifiableCollection(cVar.f26637a)) {
                        if (this.f30485c.contains(jVar2.f25010h)) {
                            ne.a aVar2 = jVar2.f25007e;
                            if (this.f30487e >= aVar2.f28457e) {
                                aVar2.f28456d = 2;
                                f.f26641a.a(aVar2.e(), "setNativeViewHierarchy", str, aVar2.f28453a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f30488f) {
            case 0:
                return this.f30486d.toString();
            default:
                j7 j7Var = this.f30484b;
                JSONObject jSONObject = (JSONObject) j7Var.f16542b;
                JSONObject jSONObject2 = this.f30486d;
                if (oe.b.e(jSONObject2, jSONObject)) {
                    return null;
                }
                j7Var.f16542b = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // qe.a, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f30488f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
