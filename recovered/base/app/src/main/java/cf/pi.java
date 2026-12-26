package cf;

import com.google.protobuf.CodedOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class pi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f4627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p7 f4628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4629i;
    public final List j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f4630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q7 f4631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f4632m;

    public pi(String minecraft, String loaderVersion, int i4, String argumentFile, List list, String str, List list2, String str2, List list3, q7 loader, String str3, int i10) {
        p7 p7Var = (i10 & 128) != 0 ? p7.f4571b : p7.f4570a;
        str2 = (i10 & 256) != 0 ? null : str2;
        int i11 = i10 & 512;
        wf.t tVar = wf.t.f35060a;
        list3 = i11 != 0 ? tVar : list3;
        loader = (i10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? q7.f4672a : loader;
        str3 = (i10 & 8192) != 0 ? "prepared-neoforge-v1" : str3;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loaderVersion, "loaderVersion");
        kotlin.jvm.internal.m.f(argumentFile, "argumentFile");
        kotlin.jvm.internal.m.f(loader, "loader");
        this.f4621a = minecraft;
        this.f4622b = loaderVersion;
        this.f4623c = i4;
        this.f4624d = argumentFile;
        this.f4625e = list;
        this.f4626f = str;
        this.f4627g = list2;
        this.f4628h = p7Var;
        this.f4629i = str2;
        this.j = list3;
        this.f4630k = tVar;
        this.f4631l = loader;
        this.f4632m = str3;
    }

    public static final String a(File file, String str) throws IOException {
        if (!sg.k.s0(str) && !new File(str).isAbsolute() && !sg.k.f0(str, '\\') && !sg.k.f0(str, ':')) {
            List listG0 = sg.k.G0(str, new char[]{'/'}, 6);
            if (!listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (!kotlin.jvm.internal.m.a((String) it.next(), "..")) {
                    }
                }
            }
            File canonicalFile = new File(file, str).getCanonicalFile();
            if (!canonicalFile.toPath().startsWith(file.getCanonicalFile().toPath()) || !canonicalFile.isFile()) {
                throw new IllegalArgumentException("Missing or external launch path");
            }
            String absolutePath = canonicalFile.getAbsolutePath();
            kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final String b() {
        return this.f4624d;
    }

    public final String c() {
        return this.f4629i;
    }

    public final String d() {
        return this.f4621a;
    }

    public final String e() {
        JSONObject jSONObjectPut = new JSONObject().put("adapter", this.f4632m).put("minecraft", this.f4621a).put("loader", this.f4631l.name()).put("loaderVersion", this.f4622b).put("javaMajor", this.f4623c).put("argumentFile", this.f4624d).put("jvmArguments", new JSONArray((Collection) this.f4625e)).put("mainClass", this.f4626f).put("programArguments", new JSONArray((Collection) this.f4627g));
        p7 p7Var = p7.f4571b;
        List list = this.f4630k;
        List list2 = this.j;
        String str = this.f4629i;
        p7 p7Var2 = this.f4628h;
        if (p7Var2 != p7Var || str != null || !list2.isEmpty() || !list.isEmpty()) {
            jSONObjectPut.put("launchMode", p7Var2.name());
            jSONObjectPut.put("jarPath", str);
            jSONObjectPut.put("classPath", new JSONArray((Collection) list2));
            jSONObjectPut.put("modulePath", new JSONArray((Collection) list));
            jSONObjectPut.put("moduleName", (Object) null);
        }
        String string = jSONObjectPut.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi)) {
            return false;
        }
        pi piVar = (pi) obj;
        return kotlin.jvm.internal.m.a(this.f4621a, piVar.f4621a) && kotlin.jvm.internal.m.a(this.f4622b, piVar.f4622b) && this.f4623c == piVar.f4623c && kotlin.jvm.internal.m.a(this.f4624d, piVar.f4624d) && kotlin.jvm.internal.m.a(this.f4625e, piVar.f4625e) && kotlin.jvm.internal.m.a(this.f4626f, piVar.f4626f) && kotlin.jvm.internal.m.a(this.f4627g, piVar.f4627g) && this.f4628h == piVar.f4628h && kotlin.jvm.internal.m.a(this.f4629i, piVar.f4629i) && kotlin.jvm.internal.m.a(this.j, piVar.j) && kotlin.jvm.internal.m.a(this.f4630k, piVar.f4630k) && this.f4631l == piVar.f4631l && kotlin.jvm.internal.m.a(this.f4632m, piVar.f4632m);
    }

    public final int hashCode() {
        int iHashCode = (this.f4628h.hashCode() + com.google.android.recaptcha.internal.a.e(this.f4627g, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.e(this.f4625e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f4623c, com.google.android.recaptcha.internal.a.d(this.f4621a.hashCode() * 31, 31, this.f4622b), 31), 31, this.f4624d), 31), 31, this.f4626f), 31)) * 31;
        String str = this.f4629i;
        return this.f4632m.hashCode() + ((this.f4631l.hashCode() + com.google.android.recaptcha.internal.a.e(this.f4630k, com.google.android.recaptcha.internal.a.e(this.j, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 961)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerLaunchProfile(minecraft=");
        sb2.append(this.f4621a);
        sb2.append(", loaderVersion=");
        sb2.append(this.f4622b);
        sb2.append(", javaMajor=");
        sb2.append(this.f4623c);
        sb2.append(", argumentFile=");
        sb2.append(this.f4624d);
        sb2.append(", jvmArguments=");
        sb2.append(this.f4625e);
        sb2.append(", mainClass=");
        sb2.append(this.f4626f);
        sb2.append(", programArguments=");
        sb2.append(this.f4627g);
        sb2.append(", launchMode=");
        sb2.append(this.f4628h);
        sb2.append(", jarPath=");
        sb2.append(this.f4629i);
        sb2.append(", classPath=");
        sb2.append(this.j);
        sb2.append(", modulePath=");
        sb2.append(this.f4630k);
        sb2.append(", moduleName=null, loader=");
        sb2.append(this.f4631l);
        sb2.append(", adapterId=");
        return l.c.m(sb2, this.f4632m, ')');
    }
}
