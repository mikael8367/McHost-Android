package qe;

import android.os.AsyncTask;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import k9.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f30483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j7 f30484b;

    public a(j7 j7Var) {
        this.f30484b = j7Var;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        e eVar = this.f30483a;
        if (eVar != null) {
            eVar.f25508d = null;
            eVar.b();
        }
    }
}
