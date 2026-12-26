package cf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g9 extends cg.i implements kg.e {
    public final /* synthetic */ List C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.d f3769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h9 f3771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h9 f3774f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(h9 h9Var, List list, ag.c cVar) {
        super(2, cVar);
        this.f3774f = h9Var;
        this.C = list;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new g9(this.f3774f, this.C, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g9) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9 A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e3 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    /* JADX WARN: Code duplicated, block: B:44:0x011a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0121  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x012f A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01bd A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #0 {all -> 0x0078, blocks: (B:28:0x00b6, B:31:0x00c9, B:32:0x00df, B:34:0x00e3, B:35:0x00f2, B:37:0x00f8, B:45:0x011b, B:64:0x01aa, B:49:0x0125, B:51:0x012f, B:53:0x013b, B:56:0x0152, B:59:0x017c, B:61:0x0182, B:66:0x01b1, B:67:0x01b6, B:70:0x01bd, B:71:0x01c2, B:18:0x0057, B:19:0x0066, B:21:0x006c, B:24:0x007c), top: B:74:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0116 A[SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        h9 h9Var;
        List list;
        dh.d dVar;
        int i4;
        Object obj2;
        Object objH;
        h9 h9Var2;
        List list2;
        Object obj3;
        JSONArray jSONArray;
        LinkedHashSet linkedHashSet;
        ArrayList arrayList;
        pg.f it;
        JSONObject jSONObject;
        Iterator it2;
        boolean z2;
        Object obj4;
        ci ciVar;
        String str;
        boolean z8;
        dc dcVarA;
        Object next;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.f3773e;
        boolean z10 = true;
        boolean z11 = false;
        try {
            if (i10 == 0) {
                n5.y(obj);
                h9Var = this.f3774f;
                dh.h hVar = h9Var.f3872h;
                this.f3769a = hVar;
                list = this.C;
                this.f3770b = list;
                this.f3771c = h9Var;
                this.f3772d = 0;
                this.f3773e = 1;
                if (hVar.a(this) != aVar) {
                    dVar = hVar;
                    i4 = 0;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h9Var2 = this.f3771c;
                list2 = this.f3770b;
                obj2 = this.f3769a;
                try {
                    n5.y(obj);
                    obj3 = obj2;
                    objH = obj;
                    jSONArray = new JSONArray((String) objH);
                    if (jSONArray.length() <= list2.size()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    linkedHashSet = new LinkedHashSet();
                    pg.g gVarL = l3.L(0, jSONArray.length());
                    arrayList = new ArrayList();
                    it = gVarL.iterator();
                    while (it.f29952c) {
                        jSONObject = jSONArray.getJSONObject(it.nextInt());
                        it2 = list2.iterator();
                        z2 = z11;
                        obj4 = null;
                        while (true) {
                            if (it2.hasNext()) {
                                if (!z2) {
                                    break;
                                }
                            } else {
                                next = it2.next();
                                if (!((ci) next).f3430b.equals(jSONObject.getString("id"))) {
                                    if (z2) {
                                        z2 = z10;
                                        obj4 = next;
                                    }
                                }
                            }
                            obj4 = null;
                            break;
                        }
                        ciVar = (ci) obj4;
                        if (ciVar == null) {
                            z8 = z10;
                            dcVarA = null;
                        } else {
                            str = ciVar.f3429a;
                            if (linkedHashSet.add(ciVar.f3430b)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (kotlin.jvm.internal.m.a(jSONObject.getString("project_id"), str) || !wf.l.W(new String[]{"listed", "archived"}).contains(jSONObject.optString("status", "listed"))) {
                                z8 = z10;
                            } else {
                                qj qjVar = new qj(h9Var2.f3873i, str, ciVar.j);
                                String string = new JSONArray().put(jSONObject).toString();
                                kotlin.jvm.internal.m.e(string, "toString(...)");
                                dc dcVar = (dc) wf.m.F0(i9.b(string, qjVar));
                                if (dcVar == null) {
                                    dcVarA = null;
                                    z8 = true;
                                } else if (ciVar.b(dcVar)) {
                                    List listE = th.E(ciVar.f3433e);
                                    String lowerCase = ciVar.f3434f.name().toLowerCase(Locale.ROOT);
                                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                    z8 = true;
                                    dcVarA = dc.a(dcVar, listE, th.E(lowerCase), true, 3023);
                                } else {
                                    z8 = true;
                                }
                            }
                            dcVarA = null;
                        }
                        if (dcVarA != null) {
                            arrayList.add(dcVarA);
                        }
                        z10 = z8;
                        z11 = false;
                    }
                    ((dh.g) obj3).c();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    ((dh.g) obj2).c();
                    throw th;
                }
            }
            int i11 = this.f3772d;
            h9 h9Var3 = this.f3771c;
            list = this.f3770b;
            dh.d dVar2 = this.f3769a;
            n5.y(obj);
            i4 = i11;
            h9Var = h9Var3;
            dVar = dVar2;
            ArrayList arrayList2 = new ArrayList(wf.n.T(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((ci) it3.next()).f3430b);
            }
            HttpUrl.f28952k.getClass();
            HttpUrl.Builder builderF = HttpUrl.Companion.c("https://api.modrinth.com/v2/versions").f();
            builderF.a("ids", new JSONArray((Collection) arrayList2).toString());
            String str2 = builderF.b().f28962i;
            z6 z6Var = h9Var.f3865a;
            this.f3769a = dVar;
            this.f3770b = list;
            this.f3771c = h9Var;
            this.f3772d = i4;
            this.f3773e = 2;
            objH = z6Var.h(str2, 8388608, this);
            if (objH != aVar) {
                h9Var2 = h9Var;
                list2 = list;
                obj3 = dVar;
                jSONArray = new JSONArray((String) objH);
                if (jSONArray.length() <= list2.size()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                linkedHashSet = new LinkedHashSet();
                pg.g gVarL2 = l3.L(0, jSONArray.length());
                arrayList = new ArrayList();
                it = gVarL2.iterator();
                while (it.f29952c) {
                    jSONObject = jSONArray.getJSONObject(it.nextInt());
                    it2 = list2.iterator();
                    z2 = z11;
                    obj4 = null;
                    while (true) {
                        if (it2.hasNext()) {
                            if (!z2) {
                                break;
                            }
                        } else {
                            next = it2.next();
                            if (!((ci) next).f3430b.equals(jSONObject.getString("id"))) {
                                if (z2) {
                                    z2 = z10;
                                    obj4 = next;
                                }
                            }
                        }
                        obj4 = null;
                        break;
                    }
                    ciVar = (ci) obj4;
                    if (ciVar == null) {
                        z8 = z10;
                        dcVarA = null;
                    } else {
                        str = ciVar.f3429a;
                        if (linkedHashSet.add(ciVar.f3430b)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (kotlin.jvm.internal.m.a(jSONObject.getString("project_id"), str)) {
                            z8 = z10;
                            dcVarA = null;
                        } else {
                            z8 = z10;
                            dcVarA = null;
                        }
                    }
                    if (dcVarA != null) {
                        arrayList.add(dcVarA);
                    }
                    z10 = z8;
                    z11 = false;
                }
                ((dh.g) obj3).c();
                return arrayList;
            }
            return aVar;
        } catch (Throwable th3) {
            th = th3;
            obj2 = dVar;
            ((dh.g) obj2).c();
            throw th;
        }
    }
}
