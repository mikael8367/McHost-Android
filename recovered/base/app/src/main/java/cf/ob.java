package cf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f4510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4511e;

    public ob(String str, String str2, String str3, LinkedHashMap linkedHashMap, ArrayList arrayList) {
        this.f4507a = str;
        this.f4508b = str2;
        this.f4509c = str3;
        this.f4510d = linkedHashMap;
        this.f4511e = arrayList;
    }

    public final vf.g a() {
        vf.g gVar = new vf.g("fabric-loader", q7.f4674c);
        vf.g gVar2 = new vf.g("forge", q7.f4673b);
        q7 q7Var = q7.f4672a;
        Map mapP0 = wf.z.p0(gVar, gVar2, new vf.g("neoforge", q7Var), new vf.g("quilt-loader", q7.f4675d));
        LinkedHashMap linkedHashMap = this.f4510d;
        String str = (String) linkedHashMap.get("neo-forge");
        if (str != null && kotlin.jvm.internal.m.a(b(), "1.20.1") && x8.b.f("47\\.1\\.[0-9]+", "compile(...)", str)) {
            mapP0 = wf.z.u0(mapP0, new vf.g("neo-forge", q7Var));
        }
        wf.u uVar = wf.u.f35061a;
        if (str != null && !mapP0.containsKey("neo-forge")) {
            throw new sc("UNSUPPORTED", "The legacy NeoForge dependency is not recognized for this Minecraft/loader generation.", uVar);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : mapP0.entrySet()) {
            if (linkedHashMap.containsKey((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap2.size() != 1) {
            throw new sc("UNSUPPORTED", "The pack must specify exactly one supported loader dependency.", uVar);
        }
        String str2 = (String) wf.m.D0(linkedHashMap2.keySet());
        return new vf.g(wf.z.m0(str2, linkedHashMap2), wf.z.m0(str2, linkedHashMap));
    }

    public final String b() {
        return (String) wf.z.m0("minecraft", this.f4510d);
    }

    public final ArrayList c(boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4511e;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            jb jbVar = (jb) obj;
            if (jbVar.f4061f.equals("required") || (z2 && jbVar.f4061f.equals("optional"))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob)) {
            return false;
        }
        ob obVar = (ob) obj;
        return this.f4507a.equals(obVar.f4507a) && this.f4508b.equals(obVar.f4508b) && kotlin.jvm.internal.m.a(this.f4509c, obVar.f4509c) && this.f4510d.equals(obVar.f4510d) && this.f4511e.equals(obVar.f4511e);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(this.f4507a.hashCode() * 31, 31, this.f4508b);
        String str = this.f4509c;
        return this.f4511e.hashCode() + ((this.f4510d.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "MrpackManifest(version=" + this.f4507a + ", name=" + this.f4508b + ", summary=" + this.f4509c + ", dependencies=" + this.f4510d + ", files=" + this.f4511e + ')';
    }
}
