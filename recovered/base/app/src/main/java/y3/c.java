package y3;

import a0.g;
import af.w;
import android.content.Context;
import android.content.SharedPreferences;
import cf.j5;
import cf.n5;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m;
import vf.k;
import vf.r;
import z3.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements w3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f36474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f36475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f36476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f36478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f36479f;

    public c(Context context, String sharedPreferencesName, Set keysToMigrate, w wVar, i iVar) {
        m.f(context, "context");
        m.f(sharedPreferencesName, "sharedPreferencesName");
        m.f(keysToMigrate, "keysToMigrate");
        g gVar = new g(25, context, sharedPreferencesName);
        this.f36474a = wVar;
        this.f36475b = iVar;
        this.f36476c = context;
        this.f36477d = sharedPreferencesName;
        this.f36478e = j5.z(gVar);
        this.f36479f = keysToMigrate == d.f36480a ? null : wf.m.R0(keysToMigrate);
    }

    @Override // w3.e
    public final Object cleanUp(ag.c cVar) throws IOException {
        Context context;
        String str;
        k kVar = this.f36478e;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) kVar.getValue()).edit();
        Set set = this.f36479f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (((SharedPreferences) kVar.getValue()).getAll().isEmpty() && (context = this.f36476c) != null && (str = this.f36477d) != null) {
            a.a(context, str);
        }
        if (set != null) {
            set.clear();
        }
        return r.f34459a;
    }

    @Override // w3.e
    public final Object migrate(Object obj, ag.c cVar) {
        return this.f36475b.invoke(new e((SharedPreferences) this.f36478e.getValue(), this.f36479f), obj, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // w3.e
    public final Object shouldMigrate(Object obj, ag.c cVar) throws Exception {
        b bVar;
        c cVar2;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f36473d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f36473d = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, (cg.c) cVar);
            }
        } else {
            bVar = new b(this, (cg.c) cVar);
        }
        Object objInvoke = bVar.f36471b;
        bg.a aVar = bg.a.f2840a;
        int i10 = bVar.f36473d;
        boolean z2 = true;
        if (i10 == 0) {
            n5.y(objInvoke);
            bVar.f36470a = this;
            bVar.f36473d = 1;
            objInvoke = this.f36474a.invoke(obj, bVar);
            if (objInvoke == aVar) {
                return aVar;
            }
            cVar2 = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = bVar.f36470a;
            n5.y(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set set = cVar2.f36479f;
        k kVar = cVar2.f36478e;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) kVar.getValue()).getAll();
            m.e(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z2 = false;
            }
        } else {
            Set set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) kVar.getValue();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z2 = false;
            } else {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z2 = false;
            }
        }
        return Boolean.valueOf(z2);
    }
}
